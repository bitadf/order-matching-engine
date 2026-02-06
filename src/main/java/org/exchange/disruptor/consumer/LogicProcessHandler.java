package org.exchange.disruptor.consumer;

import com.lmax.disruptor.EventHandler;
import com.lmax.disruptor.Sequence;
import org.exchange.core.model.MarketResult;
import org.exchange.disruptor.event_factory.OrderEventHandlerFactory;
import org.exchange.disruptor.event_factory.handler.OrderEventHandler;
import org.exchange.disruptor.model.OrderEvent;
import org.exchange.order_result.OrderResult;
import org.exchange.order_result.ProcessedResults;

public class LogicProcessHandler implements EventHandler<OrderEvent> {
    public static long seq = 0;

    private ProcessedResults processedResults;

    public LogicProcessHandler(){
        processedResults = ProcessedResults.getInstance();

    }
    @Override
    public void onEvent(OrderEvent orderEvent, long sequence, boolean endOfBatch) throws Exception {
        seq = sequence;
        OrderEventHandler orderEventHandler = OrderEventHandlerFactory.getOrderEventHandler(orderEvent.getEventType());

        processedResults.claimSequence(sequence);
        MarketResult newMarketResult = orderEventHandler.process(orderEvent);
        processedResults.setOrderResult(sequence , new OrderResult(orderEvent.getOrder() , newMarketResult.getEffectedOrder(),newMarketResult.getTrade()));


        System.out.println("order event processor :     sequence:" + orderEvent.getSequence() + "-orderId:" + newMarketResult.getOrder().getOrderId() +
                "-status:" + newMarketResult.getOrder().getStatus() + "-filledAmount:" + newMarketResult.getOrder().getFilledAmount() +
                "-originalQuantity:" + newMarketResult.getOrder().getOriginalQuantity() + "-remainingQuantity:" + newMarketResult.getOrder().getRemainingQuantity() +
                "-symbol:" + newMarketResult.getOrder().getSymbol());
    }

    @Override
    public void setSequenceCallback(Sequence sequenceCallback) {
        EventHandler.super.setSequenceCallback(sequenceCallback);
    }
}
