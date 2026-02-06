package org.exchange.disruptor;

import com.lmax.disruptor.EventFactory;
import org.exchange.core.model.Order;
import org.exchange.core.model.OrderType;
import org.exchange.core.model.Side;
import org.exchange.disruptor.model.EventType;
import org.exchange.disruptor.model.OrderEvent;

import java.math.BigDecimal;

public class OrderEventFactory implements EventFactory<OrderEvent> {
    @Override
    public OrderEvent newInstance() {
        return new  OrderEvent( null , new Order(-1 , -1 , -1 , null , null , BigDecimal.ZERO, BigDecimal.ZERO) , null);
    }
}
