package org.exchange.core;

import org.exchange.core.model.*;
import org.exchange.util.OrderIdContainer;

import java.math.BigDecimal;
import java.util.*;
public class OrderBook {

    final TreeMap<BigDecimal, LinkedHashMap<Long, Order>> buyTreeMap = new TreeMap<>(Comparator.reverseOrder());
    final TreeMap<BigDecimal, LinkedHashMap<Long, Order>> sellTreeMap = new TreeMap<>();
    private final int symbol;



    public OrderBook(int symbol) {
        this.symbol = symbol;
    }

    public MarketResult placeOrder(Order incomingOrder){
        List<Trade>trades=new ArrayList<>();
        List<Order>effectedOrders=new ArrayList<>();


        OrderIdContainer orderIdContainer = OrderIdContainer.getInstance();
        BigDecimal marketPrice = BigDecimal.ZERO;
        BigDecimal remainingQty = incomingOrder.getOriginalQuantity();
        OrderType type = incomingOrder.getType();
        long orderId = incomingOrder.getOrderId();
        Side side = incomingOrder.getSide();
        TreeMap<BigDecimal, LinkedHashMap<Long, Order>> oppositeSide = (side == Side.BUY) ? sellTreeMap : buyTreeMap;
        TreeMap<BigDecimal, LinkedHashMap<Long, Order>> ownSide = (side == Side.BUY) ? buyTreeMap : sellTreeMap;

        boolean orderExists = orderIdContainer.orderExists(orderId);
        if(orderExists){
            incomingOrder.setStatus(OrderStatus.ID_DUPLICATED);
            return new MarketResult(incomingOrder , effectedOrders , trades);
        }
        if(type == OrderType.MARKET) {
            BigDecimal price = null;
            while (remainingQty.compareTo(BigDecimal.ZERO) > 0 && !oppositeSide.isEmpty()) {
                price = oppositeSide.firstKey();
                LinkedHashMap<Long, Order> priceMap = oppositeSide.get(price);
                marketPrice = price;
                if (priceMap == null || priceMap.isEmpty()) {
                    oppositeSide.remove(price);
                    continue;
                }
                Order restingOrder = priceMap.values().iterator().next();
                BigDecimal fillQty = remainingQty.min(restingOrder.getRemainingQuantity());
                //update maker
                restingOrder.fillQuantity(fillQty);
                //update taker
                incomingOrder.fillQuantity(fillQty );
                //////////note : add to order result later
                Trade trade = new Trade(price , fillQty , restingOrder.getOrderId() , incomingOrder.getUserId() ,
                        restingOrder.getUserId() , incomingOrder.getUserId());
                trades.add(trade);
                effectedOrders.add(restingOrder);

                /// //////////////////////////////////////////////
                if(restingOrder.getRemainingQuantity().compareTo(BigDecimal.ZERO) == 0) {
                    priceMap.remove(restingOrder.getOrderId());
                }
                remainingQty = remainingQty.subtract(fillQty);
                if (priceMap.isEmpty()) {
                    oppositeSide.remove(price);
                }
                if(remainingQty.compareTo(BigDecimal.ZERO) > 0){
                    if(oppositeSide.isEmpty()){
                        incomingOrder.expire();
                        break;
                    }
                }
            }
            incomingOrder.expire();
        }
        else if(type == OrderType.LIMIT){
            BigDecimal price = incomingOrder.getPrice();
            marketPrice = price;
            while (remainingQty.compareTo(BigDecimal.ZERO) > 0 && !oppositeSide.isEmpty()) {
                BigDecimal bestOppositePrice = price;
                boolean canMatch = false;
                    if (side == Side.BUY && oppositeSide.firstKey().compareTo(price) <= 0 && oppositeSide.lastKey().compareTo(price) >= 0 || side == Side.SELL && oppositeSide.firstKey().compareTo(price) >= 0 && side == Side.SELL && oppositeSide.lastKey().compareTo(price) <= 0) {
                        canMatch = true;
                        if (oppositeSide.get(price) == null){
                            canMatch = false;
                            break;
                        }
                    }
                    else if (side == Side.BUY && oppositeSide.lastKey().compareTo(price) < 0) {
                        bestOppositePrice = oppositeSide.lastKey();
                        canMatch = true;
                    }
                    else if (side == Side.SELL && oppositeSide.lastKey().compareTo(price) > 0) {
                        bestOppositePrice = oppositeSide.lastKey();
                        canMatch = true;
                    }

                if (!canMatch) {
                    break;
                }

                LinkedHashMap<Long, Order> priceMap = oppositeSide.get(bestOppositePrice);
                if (priceMap == null || priceMap.isEmpty()) {
                    oppositeSide.remove(bestOppositePrice);
                    continue;
                }
                Order restingOrder = priceMap.values().iterator().next();
                BigDecimal fillQty = remainingQty.min(restingOrder.getRemainingQuantity());
                //update maker
                restingOrder.fillQuantity(fillQty );
                //update taker
                incomingOrder.fillQuantity(fillQty );

                /// ////////////////////////////////
                Trade trade = new Trade(bestOppositePrice , fillQty , restingOrder.getOrderId() , incomingOrder.getOrderId() ,
                        restingOrder.getUserId() , incomingOrder.getOrderId());
                trades.add(trade);
                effectedOrders.add(restingOrder);
                /// /////////////////////////////////

                if(restingOrder.getRemainingQuantity().compareTo(BigDecimal.ZERO) == 0 ){
                    priceMap.remove(restingOrder.getOrderId());
                }

                remainingQty = remainingQty.subtract(fillQty);
                if (priceMap.isEmpty()) {
                    oppositeSide.remove(bestOppositePrice);
                    break;
                }
            }
            if(remainingQty.compareTo(BigDecimal.ZERO) > 0){
                LinkedHashMap<Long, Order> ownLevel = ownSide.computeIfAbsent(price, k -> new LinkedHashMap<>());
                ownLevel.put(orderId, incomingOrder);
            }

        }
        else{
            incomingOrder.setStatus(OrderStatus.INVALID_ORDER_TYPE);
            return new MarketResult(incomingOrder , effectedOrders , trades);
        }
        orderIdContainer.addOrderId(orderId);
        return new MarketResult(incomingOrder , effectedOrders , trades);
    }

    public MarketResult cancelOrder(Order queuedOrder) {
        List<Trade> trades = new ArrayList<>();
        List<Order> effectedOrders = new ArrayList<>();

        OrderIdContainer orderIdContainer = OrderIdContainer.getInstance();
        long orderId = queuedOrder.getOrderId();
        BigDecimal price = queuedOrder.getPrice();
        Side side = queuedOrder.getSide();

        if (!orderIdContainer.orderExists(orderId)) {
            queuedOrder.setStatus(OrderStatus.ID_NOT_FOUND);
            return new MarketResult(queuedOrder, effectedOrders, trades);
        }

        if (price == null) {
            queuedOrder.setStatus(OrderStatus.INVALID_ORDER_PRICE);
            return new MarketResult(queuedOrder, effectedOrders, trades);
        }

        if (side != Side.BUY && side != Side.SELL) {
            queuedOrder.setStatus(OrderStatus.INVALID_ORDER_SIDE);
            return new MarketResult(queuedOrder, effectedOrders, trades);
        }

        TreeMap<BigDecimal, LinkedHashMap<Long, Order>> book =
                (side == Side.BUY) ? buyTreeMap : sellTreeMap;

        LinkedHashMap<Long, Order> level = book.get(price);
        if (level == null) {

            queuedOrder.setStatus(OrderStatus.COULD_NOT_FIND_ORDER_IN_ORDER_BOOK);
            return new MarketResult(queuedOrder, effectedOrders, trades);
        }

        Order removed = level.remove(orderId);
        if (removed == null) {

            queuedOrder.setStatus(OrderStatus.COULD_NOT_FIND_ORDER_IN_ORDER_BOOK);
            return new MarketResult(queuedOrder, effectedOrders, trades);
        }

        if (level.isEmpty()) {
            book.remove(price);
        }

        queuedOrder.cancel();
        orderIdContainer.removeOrderId(orderId);

        return new MarketResult(queuedOrder, effectedOrders, trades);
    }


    public MarketResult cancelAll() {
        List<Trade> trades = new ArrayList<>();
        List<Order> effectedOrders = new ArrayList<>();
        OrderIdContainer orderIdContainer = OrderIdContainer.getInstance();

        List<Order> toCancel = new ArrayList<>();

        for (LinkedHashMap<Long, Order> level : buyTreeMap.values()) {
            toCancel.addAll(level.values());
        }
        for (LinkedHashMap<Long, Order> level : sellTreeMap.values()) {
            toCancel.addAll(level.values());
        }

        for (Order order : toCancel) {
            cancelOrder(order);
            effectedOrders.add(order);

            if (orderIdContainer.orderExists(order.getOrderId())) {
                orderIdContainer.removeOrderId(order.getOrderId());
            }
        }

        buyTreeMap.clear();
        sellTreeMap.clear();

        return new MarketResult(
                new Order(-1, -1, -1, null, null, BigDecimal.ZERO, BigDecimal.ZERO),
                effectedOrders,
                trades
        );
    }
    public int getBuyTreeMapSize() {
        return buyTreeMap.size();
    }
    public int getSellTreeMapSize() {
        return sellTreeMap.size();
    }

}