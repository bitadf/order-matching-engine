package org.exchange.order_result;

import org.exchange.core.OrderBook;
import org.exchange.core.model.Order;
import org.exchange.core.model.Trade;

import java.util.ArrayList;
import java.util.List;

public class OrderResult {
    private Order order;
    private List<Order> effectedOrders = new ArrayList<Order>();
    private List<Trade> trades = new ArrayList<Trade>();

   public OrderResult(Order order , List<Order> effectedOrders, List<Trade> trades) {
        this.order = order;
        this.effectedOrders = effectedOrders;
        this.trades = trades;
    }
    public Order getOrder() {
       return order;
    }
    public void setOrder(Order order) {
        this.order = order;
    }
    public void setEffectedOrders(List<Order> effectedOrders) {
        this.effectedOrders = effectedOrders;
    }
    public void setTrades(List<Trade> trades) {
        this.trades = trades;
    }


}
