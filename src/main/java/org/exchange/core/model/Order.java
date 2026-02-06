package org.exchange.core.model;

import jdk.jshell.Snippet;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;

public class Order {
    private  long orderId;
    private  long userId;
    private  int symbol;
    private  Side side;
    private  OrderType type;
    private  BigDecimal price;
    private  BigDecimal originalQuantity;
    private BigDecimal filledAmount = BigDecimal.ZERO;
    private OrderStatus status = OrderStatus.NEW;
    private final Instant timestamp = Instant.now();

    public Order(long orderId, long userId, int symbol, Side side,
                 OrderType type, BigDecimal price, BigDecimal originalQuantity ) {
        this.orderId = orderId;
        this.userId = userId;
        this.symbol = symbol;
        this.side = side;
        this.type = type;
        this.price = (type == OrderType.LIMIT) ? price : BigDecimal.ZERO;
        this.originalQuantity = originalQuantity;
    }
    public void setOrderId(long orderId) {
        this.orderId = orderId;
    }
    public void setUserId(long userId) {
        this.userId = userId;
    }
    public void setSymbol(int symbol) {
        this.symbol = symbol;
    }
    public void setSide(Side side) {
        this.side = side;
    }
    public void setType(OrderType type) {
        this.type = type;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    public void setStatus(OrderStatus status) {
        this.status = status;
    }
    public void setOriginalQuantity(BigDecimal originalQuantity) {
        this.originalQuantity = originalQuantity;
    }
    public void cancel() {
        status = OrderStatus.CANCELLED;
    }

    public void expire() {
        status = OrderStatus.EXPIRED;
    }


    public void partiallyFill(BigDecimal totalFilledSoFar) {
        if (totalFilledSoFar.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Filled amount cannot be negative");
        }

        this.filledAmount = totalFilledSoFar;

        // Cap at original quantity
        if (totalFilledSoFar.compareTo(originalQuantity) >= 0) {
            this.filledAmount = originalQuantity;
            this.status = OrderStatus.FILLED;
        } else {
            this.status = OrderStatus.PARTIALLY_FILLED;
        }
    }


    public void fill() {
        this.filledAmount = originalQuantity;
        this.status = OrderStatus.FILLED;
    }
/// average = (previousFilled * previousAverage + fillQty * fillPrice) / newFilled
    public void fillQuantity(BigDecimal fillQty){
        if(fillQty == null || fillQty.compareTo(BigDecimal.ZERO) <= 0){
            return;
        }
        //update fill amount
        BigDecimal previousFilled = this.filledAmount;
        this.filledAmount = previousFilled.add(fillQty);
        if(this.filledAmount.compareTo(originalQuantity) >= 0){
            this.filledAmount = originalQuantity;
         //   this.averageFillPrice = this.runningTotal.divide(originalQuantity , 8 , RoundingMode.HALF_UP);
            this.status = OrderStatus.FILLED;

        }else{
            this.status = OrderStatus.PARTIALLY_FILLED;
        }

    }


    // ------------------- Getters -------------------

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getOriginalQuantity() {
        return originalQuantity;
    }

    public BigDecimal getFilledAmount() {
        return filledAmount;
    }

    public BigDecimal getRemainingQuantity() {
        return originalQuantity.subtract(filledAmount);
    }

    public OrderType getType() {
        return type;
    }

    public Side getSide() {
        return side;
    }

    public long getOrderId() {
        return orderId;
    }

    public long getUserId() {
        return userId;
    }

    public int getSymbol() {
        return symbol;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

}