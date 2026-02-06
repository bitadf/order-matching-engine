package org.exchange.disruptor;

import org.exchange.core.model.Order;
import org.exchange.core.model.OrderType;
import org.exchange.core.model.Side;
import org.exchange.disruptor.model.EventType;
import org.exchange.disruptor.model.OrderEvent;
import org.exchange.kafka.KafkaOrderEventConsumer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class DisruptorConfigTest {

    @BeforeEach
    void setUp() {
        DisruptorConfig.getInstance();
    }

//    @Test
//    void OrdersMoreThanRingBuffer() {
//        DisruptorConfig config = DisruptorConfig.getInstance();
//        int SYMBOL_BTC = 0;
//        config.setDisruptor();
//        for(int i = 0 ; i < 10000 ; i++){
//            if(i % 2 == 0){
//                config.publishEvent(new Order(i , i , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("10.0")));
//            }else {
//               config.publishEvent( new Order(i , i , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("10.0")));
//            }
//        }
////    }


    int SYMBOL_BTC = 0;
    ArrayList<OrderEvent> make4Market4Limit4Place4Cancel() {
        OrderEvent event1 = new OrderEvent(1L , new Order(1L , 1L , SYMBOL_BTC , Side.SELL , OrderType.MARKET , new BigDecimal("90.00") , new BigDecimal("5.0")), EventType.CANCEL_ORDER);
        OrderEvent event2 = new OrderEvent(2L , new Order(2L , 2L , SYMBOL_BTC , Side.BUY , OrderType.MARKET , new BigDecimal("91.50") , new BigDecimal("10.0")), EventType.PLACE_ORDER);
        OrderEvent event3 = new OrderEvent(3L , new Order(3L , 3L , SYMBOL_BTC , Side.SELL , OrderType.MARKET , new BigDecimal("93.00") , new BigDecimal("11.0")), EventType.CANCEL_ORDER);
        OrderEvent event4 = new OrderEvent(4L , new Order(4L , 4L , SYMBOL_BTC , Side.BUY , OrderType.MARKET , new BigDecimal("101.00") , new BigDecimal("20.0")), EventType.PLACE_ORDER);
        OrderEvent event5 = new OrderEvent(5L , new Order(5L, 5L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("21.0")), EventType.CANCEL_ORDER);
        OrderEvent event6 = new OrderEvent(6L, new Order(6L , 6L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("102.00") , new BigDecimal("9.0")), EventType.PLACE_ORDER);
        OrderEvent event7 = new OrderEvent(7L , new Order(7L , 7L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("90.50") , new BigDecimal("10.5")), EventType.CANCEL_ORDER);
        OrderEvent event8 = new OrderEvent(8L, new Order(8L , 8L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("11.0")), EventType.PLACE_ORDER);

        ArrayList<OrderEvent> orderEvents = new ArrayList<>();
        orderEvents.add(event1);
        orderEvents.add(event2);
        orderEvents.add(event3);
        orderEvents.add(event4);
        orderEvents.add(event5);
        orderEvents.add(event6);
        orderEvents.add(event7);
        orderEvents.add(event8);

        return orderEvents;
    }

    ArrayList<OrderEvent> make4Market4Limit8Place() {
        OrderEvent event1 = new OrderEvent(1L , new Order(1L , 1L , SYMBOL_BTC , Side.SELL , OrderType.MARKET , new BigDecimal("90.00") , new BigDecimal("5.0")), EventType.PLACE_ORDER);
        OrderEvent event2 = new OrderEvent(2L , new Order(2L , 2L , SYMBOL_BTC , Side.BUY , OrderType.MARKET , new BigDecimal("91.50") , new BigDecimal("10.0")), EventType.PLACE_ORDER);
        OrderEvent event3 = new OrderEvent(3L , new Order(3L , 3L , SYMBOL_BTC , Side.SELL , OrderType.MARKET , new BigDecimal("93.00") , new BigDecimal("11.0")), EventType.PLACE_ORDER);
        OrderEvent event4 = new OrderEvent(4L , new Order(4L , 4L , SYMBOL_BTC , Side.BUY , OrderType.MARKET , new BigDecimal("101.00") , new BigDecimal("20.0")), EventType.PLACE_ORDER);
        OrderEvent event5 = new OrderEvent(5L , new Order(5L, 5L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("21.0")), EventType.PLACE_ORDER);
        OrderEvent event6 = new OrderEvent(6L, new Order(6L , 6L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("102.00") , new BigDecimal("9.0")), EventType.PLACE_ORDER);
        OrderEvent event7 = new OrderEvent(7L , new Order(7L , 7L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("90.50") , new BigDecimal("10.5")), EventType.PLACE_ORDER);
        OrderEvent event8 = new OrderEvent(8L, new Order(8L , 8L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("11.0")), EventType.PLACE_ORDER);

        ArrayList<OrderEvent> orderEvents = new ArrayList<>();
        orderEvents.add(event1);
        orderEvents.add(event2);
        orderEvents.add(event3);
        orderEvents.add(event4);
        orderEvents.add(event5);
        orderEvents.add(event6);
        orderEvents.add(event7);
        orderEvents.add(event8);

        return orderEvents;
    }

    @Test
    void publish4Market4Limit8Place(){
        ArrayList<OrderEvent> orderEvents = make4Market4Limit8Place();
        DisruptorConfig disruptorConfig = DisruptorConfig.getInstance();
        disruptorConfig.setDisruptor();

        for(OrderEvent orderEvent : orderEvents){
            disruptorConfig.publishEvent(orderEvent);
        }
       KafkaOrderEventConsumer consumer = KafkaOrderEventConsumer.getInstance();
        consumer.consume();
        while (true);
    }

}