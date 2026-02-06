package org.exchange.thrift.validation;

import org.exchange.core.model.Order;
import org.exchange.disruptor.model.OrderEvent;

public class OrderValidationResult {
    public boolean isValid = false ;
    public OrderEvent orderEvent = null;
    public String message = "" ;

    public OrderValidationResult(boolean isValid , OrderEvent orderEvent , String message) {
        this.isValid = isValid ;
        this.orderEvent = orderEvent ;
        this.message = message;
    }
    public OrderEvent getOrderEvent() {
        return orderEvent;
    }
    public String getMessage(){
        return message;
    }
    public boolean isValid() {
        return isValid;
    }


}
