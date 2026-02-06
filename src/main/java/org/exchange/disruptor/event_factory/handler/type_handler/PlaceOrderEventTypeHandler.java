package org.exchange.disruptor.event_factory.handler.type_handler;

import org.exchange.core.Market;
import org.exchange.core.model.MarketResult;
import org.exchange.disruptor.event_factory.handler.OrderEventHandler;
import org.exchange.disruptor.model.OrderEvent;

public class PlaceOrderEventTypeHandler implements OrderEventHandler {
    @Override
    public MarketResult process(OrderEvent event) {
        Market market = Market.getInstance();
        return market.placeOrder(event.getOrder());
    }
}
