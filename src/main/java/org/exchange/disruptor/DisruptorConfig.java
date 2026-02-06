package org.exchange.disruptor;

import com.lmax.disruptor.ExceptionHandler;
import com.lmax.disruptor.RingBuffer;
import com.lmax.disruptor.YieldingWaitStrategy;
import com.lmax.disruptor.dsl.Disruptor;
import com.lmax.disruptor.dsl.ProducerType;
import com.lmax.disruptor.util.DaemonThreadFactory;
import org.exchange.core.model.Order;
import org.exchange.disruptor.consumer.JournalHandler;
import org.exchange.disruptor.consumer.LogicProcessHandler;
import org.exchange.disruptor.model.EventType;
import org.exchange.disruptor.model.OrderEvent;

public class DisruptorConfig {
    private  final int BUFFER_SIZE = 1024;
    private  Disruptor<OrderEvent> disruptor;
    private  OrderEventFactory  orderEventFactory = new OrderEventFactory();
    private static DisruptorConfig instance = null ;
    public static DisruptorConfig getInstance(){
        if(instance==null){
            instance = new DisruptorConfig();
        }
        return instance;
    }
    public void setDisruptor() {
        disruptor = new Disruptor<>(
                orderEventFactory
                ,  BUFFER_SIZE , DaemonThreadFactory.INSTANCE , ProducerType.MULTI ,
                new YieldingWaitStrategy());
        disruptor.handleEventsWith(new LogicProcessHandler()).then(new JournalHandler());
        disruptor.setDefaultExceptionHandler(new ExceptionHandler<OrderEvent>() {
            @Override
            public void handleEventException(Throwable throwable, long l, OrderEvent event) {
                throwable.printStackTrace();
                System.exit(4);
                throw new RuntimeException(throwable);
            }

            @Override
            public void handleOnStartException(Throwable throwable) {
                throwable.printStackTrace();
                System.exit(5);
                throw new RuntimeException(throwable);
            }

            @Override
            public void handleOnShutdownException(Throwable throwable) {
                throwable.printStackTrace();
                System.exit(6);
                throw new RuntimeException(throwable);
            }
        });

        disruptor.start();

    }

    public void publishEvent(OrderEvent incomingEvent) {
        RingBuffer<OrderEvent> ringBuffer = disruptor.getRingBuffer();
        long sequence = ringBuffer.next();
        try{
            OrderEvent event = ringBuffer.get(sequence);
            event.setOrder(incomingEvent.getOrder());
            event.setEventType(incomingEvent.getEventType());
            event.setSequence(sequence);
        }finally {
            ringBuffer.publish(sequence);
        }

    }
}
