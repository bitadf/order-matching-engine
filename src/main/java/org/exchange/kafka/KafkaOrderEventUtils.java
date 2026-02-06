package org.exchange.kafka;

import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.errors.TopicExistsException;
import org.apache.kafka.common.protocol.types.Field;
import org.exchange.core.model.Order;
import org.exchange.core.model.OrderStatus;
import org.exchange.core.model.OrderType;
import org.exchange.core.model.Side;
import org.exchange.disruptor.model.EventType;
import org.exchange.disruptor.model.OrderEvent;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;

public class KafkaOrderEventUtils {
    private final Path FAILED_EVENTS_FILE = Paths.get("failed_events.txt");
    public String TOPIC = "orders";
    public String BOOTSTRAP_SERVERS = "127.0.0.1:9092";
    public TreeMap<Long, OrderEvent> failedSendMessages = new TreeMap<>();
    private static KafkaOrderEventUtils instance = null;

    public static KafkaOrderEventUtils getInstance() {
        if (instance == null) {
            instance = new KafkaOrderEventUtils();
        }
        return instance;
    }
    public void addFailedMessage(OrderEvent orderEvent) {
        failedSendMessages.put(orderEvent.getSequence() , orderEvent);
    }
    public TreeMap<Long, OrderEvent> getFailedSendMessages() {
        return failedSendMessages;
    }
    public String getTopic(){
        return TOPIC;
    }
    public String getBootStrapServers(){
        return BOOTSTRAP_SERVERS;
    }
    public void writeFailedEventsToFile(TreeMap<Long, OrderEvent> failedSendMessages) {
        try{
            Files.createDirectories(FAILED_EVENTS_FILE.getParent());
            Files.createFile(FAILED_EVENTS_FILE);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
        try(FileWriter fw = new FileWriter(FAILED_EVENTS_FILE.toFile() , true);
            BufferedWriter writer = new BufferedWriter(fw , 32768) ){
            for(Map.Entry<Long, OrderEvent> entry : failedSendMessages.entrySet()){
                //writer.write(makeMessage(entry.getValue()));
                writer.write(entry.getValue().makeMessage());
                writer.newLine();
            }
            writer.flush();
        } catch (IOException e) {

            throw new RuntimeException(e);
        }
    }

    public  void makeTopic(){
        Properties adminProps = new Properties();
        adminProps.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG , BOOTSTRAP_SERVERS) ;
        AdminClient adminClient = AdminClient.create(adminProps);
        NewTopic newTopic = new NewTopic(TOPIC, 1, (short) 1);
        try {
            adminClient.createTopics(Collections.singleton(newTopic)).all().get();
        }catch (Exception e) {
            if (e instanceof ExecutionException) {
                e.getCause();
            }
            if (e instanceof TopicExistsException) {
               // System.out.println("Topic already exists: " + e.getMessage());
            } else {
                //throw new RuntimeException("Failed to create topic", e);
            }
        }
        adminClient.close();
    }

}
