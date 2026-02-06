package org.exchange.kafka;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import org.exchange.disruptor.model.OrderEvent;

import java.util.ArrayList;
import java.util.Properties;

public class KafkaOrderEventProducer {

    private static KafkaOrderEventProducer instance ;
    private Producer<String, String> producer;

    private KafkaOrderEventProducer(){
        KafkaOrderEventUtils kafkaOrderEventUtils =  KafkaOrderEventUtils.getInstance();
        Properties props = new Properties();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG , kafkaOrderEventUtils.getBootStrapServers());
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG , StringSerializer.class.getName());
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG , StringSerializer.class.getName());
        props.put(ProducerConfig.ACKS_CONFIG , "all");



        this.producer = new KafkaProducer<>(props);
    }
    public static KafkaOrderEventProducer getInstance(){
        if(instance==null){
            return instance = new KafkaOrderEventProducer();
        }
        return instance;
    }


    public void sendMessageKafka (ArrayList<OrderEvent> orderEvents){
        KafkaOrderEventUtils kafkaOrderEventUtils =  KafkaOrderEventUtils.getInstance();
        kafkaOrderEventUtils.makeTopic();
        try{
            for(OrderEvent orderEvent : orderEvents){
                ProducerRecord<String, String> record = new ProducerRecord<>(kafkaOrderEventUtils.getTopic() ,
                        Long.toString(orderEvent.getSequence()) , orderEvent.makeMessage());
                producer.send(record , (metadata, exception) -> {
                    if (exception != null) {
                        kafkaOrderEventUtils.addFailedMessage(orderEvent);
                    }
                });
            }
            producer.flush();
            if(!kafkaOrderEventUtils.getFailedSendMessages().isEmpty()){
               kafkaOrderEventUtils.writeFailedEventsToFile(kafkaOrderEventUtils.getFailedSendMessages());
                System.exit(1);
            }

        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }
}
