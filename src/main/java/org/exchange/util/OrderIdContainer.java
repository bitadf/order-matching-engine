package org.exchange.util;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class OrderIdContainer {

    private static OrderIdContainer instance = null;
    private final Queue<Long> orderIds = new LinkedList<>();

    public static OrderIdContainer getInstance(){
        if(instance==null) instance = new OrderIdContainer();
        return instance;
    }

    public void addOrderId(long orderId){
        if(orderIds.size()>1000){
            orderIds.poll();
        }
        orderIds.add(orderId);

    }
    public void removeOrderId(long orderId){
        orderIds.remove(orderId);
    }
    public boolean orderExists(long orderId){
        return orderIds.contains(orderId);
    }
    public Queue<Long> getOrderIds() {
        return orderIds;
    }
}
