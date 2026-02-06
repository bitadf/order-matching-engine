package org.exchange.core.model;

import java.util.ArrayList;
import java.util.List;

public class MarketResult {
    private Order order;
    private List<Order> EffectedOrders = new ArrayList<Order>();
    private List<Trade> trades = new  ArrayList<>();

    public MarketResult(Order order,List<Order> effectedOrders ,  List<Trade> trades) {
        this.order = order;
        this.EffectedOrders = effectedOrders;
        this.trades = trades;
    }
    public Order getOrder() {
        return order;
    }
    public List<Order> getEffectedOrder() {
        return EffectedOrders;
    }
    public List<Trade> getTrade() {
        return trades;
    }
}

