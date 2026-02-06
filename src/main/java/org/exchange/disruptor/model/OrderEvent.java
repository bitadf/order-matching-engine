package org.exchange.disruptor.model;

import org.exchange.core.model.Order;

public class OrderEvent {
    public Long sequence ;
    public Order order ;
    public EventType eventType;
    /// public event enum type ....

    public OrderEvent(Long sequence , Order order , EventType eventType) {
        this.sequence = sequence;
        this.order = order ;
        this.eventType = eventType;
    }

    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }

    public void setSequence(long sequence) {
        this.sequence = sequence;
    }
    public void setOrder(Order order) {
        this.order.setOrderId(order.getOrderId());
        this.order.setUserId(order.getUserId());
        this.order.setSymbol(order.getSymbol());
        this.order.setSide(order.getSide());
        this.order.setType(order.getType());
        this.order.setPrice(order.getPrice());
        this.order.setOriginalQuantity(order.getOriginalQuantity());
    }
    public long getSequence() {
        return sequence;
    }
    public Order getOrder() {
        return order;
    }
    public EventType getEventType() {return eventType;}
    public String makeMessage(){
        String message = this.sequence + " " +
                this.eventType.ordinal()
                + " " +
                this.order.getOrderId() + " " +
                this.order.getUserId() + " " +
                this.order.getSymbol() + " " +
                this.order.getSide().ordinal() + " " +
                this.order.getPrice() + " " +
                this.order.getOriginalQuantity()+ " " +
                this.order.getFilledAmount() + " " +
                this.order.getStatus().ordinal() + " " +
                this.order.getType().ordinal();
        return message;
    }

}
