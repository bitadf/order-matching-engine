package org.exchange.disruptor.consumer;

import com.lmax.disruptor.EventHandler;
import com.lmax.disruptor.Sequence;
import org.exchange.disruptor.model.OrderEvent;
import org.exchange.kafka.KafkaOrderEventProducer;
import org.exchange.order_result.JournaledResults;
import org.exchange.order_result.ProcessedResults;

import java.util.ArrayList;

public class JournalHandler implements EventHandler<OrderEvent> {
    public static ArrayList<OrderEvent> orderEvents = new ArrayList<OrderEvent>();
    private JournaledResults journaledResults;
    private ProcessedResults processedResults;
    public JournalHandler(){
        processedResults = ProcessedResults.getInstance();
        journaledResults = JournaledResults.getInstance();
    }


    @Override
    public void onEvent(OrderEvent orderEvent, long sequence, boolean endOfBatch) throws Exception {
        orderEvents.add(orderEvent);
        journaledResults.setOrderResult(sequence , processedResults.getAndRemoveOrderResult(sequence));

        System.out.println("order event journal  " + orderEvent.getSequence() + ' ' + orderEvent.getOrder().getOrderId());
        if(endOfBatch){
            KafkaOrderEventProducer producer = KafkaOrderEventProducer.getInstance();
            producer.sendMessageKafka(orderEvents);
            orderEvents.clear();
        }

    }

    @Override
    public void setSequenceCallback(Sequence sequenceCallback) {
        EventHandler.super.setSequenceCallback(sequenceCallback);
    }
}
