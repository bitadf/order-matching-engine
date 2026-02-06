package org.exchange.disruptor.event_factory.handler;

import org.exchange.core.model.MarketResult;
import org.exchange.disruptor.model.OrderEvent;

public interface OrderEventHandler {

    MarketResult process(OrderEvent event);

}
