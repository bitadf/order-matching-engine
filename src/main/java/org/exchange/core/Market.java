package org.exchange.core;

import org.exchange.core.model.MarketResult;
import org.exchange.core.model.Order;
import org.exchange.core.model.OrderStatus;
import org.exchange.core.model.Trade;
import org.exchange.util.GeneralErrorWriter;

import java.math.BigDecimal;
import java.util.*;

public class Market {

    private  Map<Integer , OrderBook> orderBookMap = new HashMap<Integer , OrderBook>();
    private GeneralErrorWriter  errorWriter = new GeneralErrorWriter();

    private static Market instance = null;
    public static Market getInstance() {
        if (instance == null) {
            instance = new Market();
        }
        return instance;
    }

    public  void makeOrderBook(int symbol){
        orderBookMap.put(symbol, new OrderBook(symbol));
    }
    public  void deleteOrderBook(int symbol){
        orderBookMap.remove(symbol);
    }


    public MarketResult placeOrder(Order incomingOrder){
        OrderBook orderBook = orderBookMap.get(incomingOrder.getSymbol());
        if(orderBook == null){

            makeOrderBook(incomingOrder.getSymbol());
            orderBook = orderBookMap.get(incomingOrder.getSymbol());
            return orderBook.placeOrder(incomingOrder);
        }
        else {
            return orderBook.placeOrder(incomingOrder);
        }
    }

    public MarketResult cancelOrder( Order restingOrder){
        OrderBook orderBook = orderBookMap.get(restingOrder.getSymbol());
        List<Order> effectedOrders = new ArrayList<>();
        List<Trade> trades = new ArrayList<>();
        if(orderBook == null){
            restingOrder.setStatus(OrderStatus.SYMBOL_NOT_FOUND);
            return new MarketResult(new Order(-1 , -1 , -1 , null , null , BigDecimal.ZERO, BigDecimal.ZERO) ,
                    effectedOrders , trades);
        }
        else {
            return orderBook.cancelOrder(restingOrder);
        }
    }
    public MarketResult cancelAllOrders(){
        Set<Integer> symbols = orderBookMap.keySet();
        List<Order>effectedOrders = new ArrayList<>();
        List<Trade>trades = new ArrayList<>();
        for(Integer symbol : symbols){
            OrderBook orderBook = orderBookMap.get(symbol);
            if(orderBook == null){
                errorWriter.writeMarketError("Null orderBook in cancelAllOrders Market Class");
                return new MarketResult(new Order(-1 , -1 , -1 , null , null , BigDecimal.ZERO, BigDecimal.ZERO) ,
                        effectedOrders , trades);
               // throw new IllegalArgumentException("Null orderBook in placeOrder Market Class");
            }
            else {
                effectedOrders.addAll(orderBook.cancelAll().getEffectedOrder());
            }
        }
        return new MarketResult(new Order(-1 , -1 , -1 , null , null , BigDecimal.ZERO, BigDecimal.ZERO)
                , effectedOrders , trades);
    }
    public MarketResult cancelAllOrdersOnSymbol(int symbol){
        OrderBook orderBook = orderBookMap.get(symbol);
        List<Order> effectedOrders = new ArrayList<>();
        List<Trade>trades = new ArrayList<>();
        if(orderBook == null){
            errorWriter.writeMarketError("Null orderBook in cancelAllOrdersOnSymbol Market Class");
            return new MarketResult(new Order(-1 , -1 , -1 , null , null , BigDecimal.ZERO, BigDecimal.ZERO) ,
                    effectedOrders , trades);
        }
        else {
            return orderBook.cancelAll();
        }
    }
    public Map<Integer,OrderBook> getOrderBookMap() {
        return orderBookMap;
    }

}
