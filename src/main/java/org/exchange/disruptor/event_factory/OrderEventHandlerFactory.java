package org.exchange.disruptor.event_factory;

import org.exchange.disruptor.event_factory.handler.OrderEventHandler;
import org.exchange.disruptor.event_factory.handler.type_handler.CancelAllOrderEventTypeHandler;
import org.exchange.disruptor.event_factory.handler.type_handler.CancelOrderEventTypeHandler;
import org.exchange.disruptor.event_factory.handler.type_handler.PlaceOrderEventTypeHandler;
import org.exchange.disruptor.model.EventType;

public class OrderEventHandlerFactory {
    public static OrderEventHandler getOrderEventHandler(EventType eventType) {
        return switch (eventType) {
            case PLACE_ORDER -> new PlaceOrderEventTypeHandler();
            case CANCEL_ORDER -> new CancelOrderEventTypeHandler();
            case CANCEL_ALL_ORDER -> new CancelAllOrderEventTypeHandler();
            default -> null;
        };
    }
}
