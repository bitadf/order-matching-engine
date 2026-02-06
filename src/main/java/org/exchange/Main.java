package org.exchange;

import org.exchange.core.OrderBook;
import org.exchange.disruptor.DisruptorConfig;
import org.exchange.kafka.KafkaOrderEventConsumer;
import org.exchange.kafka.KafkaOrderEventUtils;
import org.exchange.thrift.authentication.PasswordLoader;
import org.exchange.thrift.client.ThriftClient;
import org.exchange.thrift.generated.Request;
import org.exchange.thrift.server.ThriftServer;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        KafkaOrderEventUtils kafkaOrderEventUtils =  KafkaOrderEventUtils.getInstance();
        //kafkaOrderEventUtils.makeTopic();
        DisruptorConfig disruptorConfig = DisruptorConfig.getInstance();
        disruptorConfig.setDisruptor();


        /// ///////////password loader
        PasswordLoader passwordLoader = PasswordLoader.getInstance();
        passwordLoader.passwordLoaderInit();
        /// ///////////////////////



        Thread serverThread = new Thread(() ->{
            ThriftServer thriftServer = ThriftServer.getInstance();
            thriftServer.startThriftServer();
            System.out.println("After startThriftServer");

        });
        serverThread.start();



        Thread thread = new Thread(() -> {

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Client thread started");
            try {
                ThriftClient client = new ThriftClient();
                Request login = new Request("ADMIN_LOGIN", "{\"username\":\"bitbit\",\"password\":\"123456\"}");
                Request order = new Request("PLACE_ORDER", "{\"orderId\":\"0\",\"userId\":\"0\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"10.0001\",\"quantity\":\"20.0001\"}");

                boolean success = client.clientMakeRequest(order, login);
                System.out.println("Overall result: " + success);

                client.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        thread.start();

        thread.join();

    }

//    KafkaOrderEventConsumer consumer = KafkaOrderEventConsumer.getInstance();

}