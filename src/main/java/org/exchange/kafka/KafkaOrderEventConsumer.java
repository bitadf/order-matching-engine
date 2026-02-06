package org.exchange.kafka;

import jdk.jshell.Snippet;
import org.apache.kafka.clients.consumer.*;
import org.apache.kafka.common.TopicPartition;
import org.apache.kafka.common.serialization.StringDeserializer;

import org.exchange.core.model.Order;
import org.exchange.core.model.OrderStatus;
import org.exchange.core.model.OrderType;
import org.exchange.core.model.Side;
import org.exchange.disruptor.model.EventType;
import org.exchange.disruptor.model.OrderEvent;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.*;

public class KafkaOrderEventConsumer {
    private static KafkaOrderEventConsumer instance;
    private Consumer<String, String> consumer;

    private Map<String, OrderEvent> orderEvents;
    private KafkaOrderEventConsumer(){
        KafkaOrderEventUtils kafkaOrderEventUtils = KafkaOrderEventUtils.getInstance();
        final Properties props = new Properties();

        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,  kafkaOrderEventUtils.getBootStrapServers());
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "group1");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");

        props.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG , "false");

        this.consumer = new KafkaConsumer<>(props);
    }

    public static KafkaOrderEventConsumer getInstance(){
        if(instance==null){
            instance = new KafkaOrderEventConsumer();
        }
        return instance;
    }
    public void consume(){
        KafkaOrderEventUtils kafkaOrderEventUtils =  KafkaOrderEventUtils.getInstance();

        try{
            consumer.subscribe(Arrays.asList(kafkaOrderEventUtils.getTopic()));
            while (true){
                ConsumerRecords<String , String> records = consumer.poll(Duration.ofMillis(100));
                for (ConsumerRecord<String, String> record : records) {
                   // orderEvents.put(record.key(), record.value());
                    System.out.println(record.value());
                    getOrderEventFromMessage(record.value());

                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void consumeFromOffsetAndPartition(int partition , long offset){
        KafkaOrderEventUtils kafkaOrderEventUtils =  KafkaOrderEventUtils.getInstance();
        String topic = kafkaOrderEventUtils.getTopic();
        TopicPartition topicPartition = new TopicPartition(topic, partition);
        try{
            consumer.assign(Collections.singletonList(topicPartition));
            consumer.poll(Duration.ZERO);

            long begin = consumer.beginningOffsets(Collections.singletonList(topicPartition)).get(topicPartition);
            long end = consumer.endOffsets(Collections.singletonList(topicPartition)).get(topicPartition);

            long seekTo = offset;
            if(seekTo < begin)seekTo = begin;
            if(seekTo > end) seekTo = end;

            consumer.seek(topicPartition, seekTo);
            while (true){
                ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
                for (ConsumerRecord<String, String> record : records.records(topicPartition)) {
                    System.out.printf(
                            "topic=%s partition=%d offset=%d key=%s value=%s%n",
                            record.topic(), record.partition(), record.offset(), record.key(), record.value()
                    );
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }
    public OrderEvent getOrderEventFromMessage(String message) {
        String[] splitedMessage = message.split(" ");

        Long seq = Long.parseLong(splitedMessage[0]);

        EventType eventType = EventType.fromInt(Integer.parseInt(splitedMessage[1]));
        Long orderId = Long.parseLong(splitedMessage[2]);
        Long userId = Long.parseLong(splitedMessage[3]);
        int symbol = Integer.parseInt(splitedMessage[4]);
        Side side = Side.fromInt(Integer.parseInt(splitedMessage[5]));
        BigDecimal price = new BigDecimal(splitedMessage[6]);
        BigDecimal quantity = new BigDecimal(splitedMessage[7]);
        BigDecimal filledQuantity = new BigDecimal(splitedMessage[8]);

        OrderStatus orderStatus = OrderStatus.fromInt(Integer.parseInt(splitedMessage[9]));
        OrderType orderType = OrderType.fromInt(Integer.parseInt(splitedMessage[10]));


        return new OrderEvent(
                seq,
                new Order(orderId, userId, symbol, side, orderType, price, quantity),
                eventType
        );
    }

}
