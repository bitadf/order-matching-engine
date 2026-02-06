package org.exchange.general;

import org.exchange.core.Market;
import org.exchange.core.OrderBook;
import org.exchange.core.model.OrderStatus;
import org.exchange.disruptor.DisruptorConfig;
import org.exchange.kafka.KafkaOrderEventConsumer;
import org.exchange.kafka.KafkaOrderEventUtils;
import org.exchange.order_result.JournaledResults;
import org.exchange.order_result.OrderResult;
import org.exchange.order_result.ProcessedResults;
import org.exchange.thrift.authentication.PasswordLoader;
import org.exchange.thrift.client.ThriftClient;
import org.exchange.thrift.generated.Request;
import org.exchange.thrift.server.ThriftServer;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
public class EventDrivenAndProcessorTest {
    Request loginRequest = new Request("ADMIN_LOGIN", "{\"username\":\"bitbit\",\"password\":\"123456\"}");
    public List<Request> generateMarketLimitRequestsOneSymbol() {

        List<Request> requests = new ArrayList<>();

        /// ///////////////////// BUY LIMIT
        Request place_buy_limit1 = new Request("PLACE_ORDER",
                "{\"orderId\":\"0\",\"userId\":\"0\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"5\"}");

        Request place_buy_limit2 = new Request("PLACE_ORDER",
                "{\"orderId\":\"1\",\"userId\":\"1\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"1\"}");

        Request place_buy_limit3 = new Request("PLACE_ORDER",
                "{\"orderId\":\"2\",\"userId\":\"2\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"94\",\"quantity\":\"21\"}");

        Request place_buy_limit4 = new Request("PLACE_ORDER",
                "{\"orderId\":\"3\",\"userId\":\"3\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"100\",\"quantity\":\"7\"}");

        Request place_buy_limit5 = new Request("PLACE_ORDER",
                "{\"orderId\":\"4\",\"userId\":\"4\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"101\",\"quantity\":\"3\"}");

        Request place_buy_limit6 = new Request("PLACE_ORDER",
                "{\"orderId\":\"5\",\"userId\":\"5\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"97\",\"quantity\":\"10\"}");

        Request place_buy_limit7 = new Request("PLACE_ORDER",
                "{\"orderId\":\"6\",\"userId\":\"6\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"98\",\"quantity\":\"1\"}");

        Request place_buy_limit8 = new Request("PLACE_ORDER",
                "{\"orderId\":\"7\",\"userId\":\"7\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"2\"}");

        Request place_buy_limit9 = new Request("PLACE_ORDER",
                "{\"orderId\":\"8\",\"userId\":\"8\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"97\",\"quantity\":\"33\"}");

        Request place_buy_limit10 = new Request("PLACE_ORDER",
                "{\"orderId\":\"9\",\"userId\":\"9\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"102\",\"quantity\":\"6\"}");

        /// ///////////////////////////////////////// BUY MARKET
        Request place_buy_market1 = new Request("PLACE_ORDER",
                "{\"orderId\":\"10\",\"userId\":\"10\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"20\"}");

        Request place_buy_market2 = new Request("PLACE_ORDER",
                "{\"orderId\":\"11\",\"userId\":\"11\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"3\"}");

        Request place_buy_market3 = new Request("PLACE_ORDER",
                "{\"orderId\":\"12\",\"userId\":\"12\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"7\"}");

        ///    ////////////////////////////////////// SELL LIMIT
        Request place_sell_limit1 = new Request("PLACE_ORDER",
                "{\"orderId\":\"13\",\"userId\":\"13\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"3\"}");

        Request place_sell_limit2 = new Request("PLACE_ORDER",
                "{\"orderId\":\"14\",\"userId\":\"14\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"97\",\"quantity\":\"40\"}");

        Request place_sell_limit3 = new Request("PLACE_ORDER",
                "{\"orderId\":\"15\",\"userId\":\"15\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"100\",\"quantity\":\"1\"}");

        Request place_sell_limit4 = new Request("PLACE_ORDER",
                "{\"orderId\":\"16\",\"userId\":\"16\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"101\",\"quantity\":\"10\"}");

        Request place_sell_limit5 = new Request("PLACE_ORDER",
                "{\"orderId\":\"17\",\"userId\":\"17\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"93\",\"quantity\":\"5\"}");

        Request place_sell_limit6 = new Request("PLACE_ORDER",
                "{\"orderId\":\"18\",\"userId\":\"18\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"98\",\"quantity\":\"2\"}");

        Request place_sell_limit7 = new Request("PLACE_ORDER",
                "{\"orderId\":\"19\",\"userId\":\"19\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"104\",\"quantity\":\"20\"}");

        Request place_sell_limit8 = new Request("PLACE_ORDER",
                "{\"orderId\":\"20\",\"userId\":\"20\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"93\",\"quantity\":\"8\"}");

        Request place_sell_limit9 = new Request("PLACE_ORDER",
                "{\"orderId\":\"21\",\"userId\":\"21\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"10\"}");

        Request place_sell_limit10 = new Request("PLACE_ORDER",
                "{\"orderId\":\"22\",\"userId\":\"22\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"100\",\"quantity\":\"20\"}");

        /// //////////////////////////////////// SELL MARKET
        Request place_sell_market1 = new Request("PLACE_ORDER",
                "{\"orderId\":\"23\",\"userId\":\"23\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"10\"}");

        Request place_sell_market2 = new Request("PLACE_ORDER",
                "{\"orderId\":\"24\",\"userId\":\"24\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"1\"}");

        Request place_sell_market3 = new Request("PLACE_ORDER",
                "{\"orderId\":\"25\",\"userId\":\"25\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"7\"}");


        // ================= ADD ALL TO LIST =================

        requests.add(place_buy_limit1);
        requests.add(place_buy_limit2);
        requests.add(place_buy_limit3);
        requests.add(place_buy_limit4);
        requests.add(place_buy_limit5);
        requests.add(place_buy_limit6);
        requests.add(place_buy_limit7);
        requests.add(place_buy_limit8);
        requests.add(place_buy_limit9);
        requests.add(place_buy_limit10);

        requests.add(place_buy_market1);
        requests.add(place_buy_market2);
        requests.add(place_buy_market3);

        requests.add(place_sell_limit1);
        requests.add(place_sell_limit2);
        requests.add(place_sell_limit3);
        requests.add(place_sell_limit4);
        requests.add(place_sell_limit5);
        requests.add(place_sell_limit6);
        requests.add(place_sell_limit7);
        requests.add(place_sell_limit8);
        requests.add(place_sell_limit9);
        requests.add(place_sell_limit10);

        requests.add(place_sell_market1);
        requests.add(place_sell_market2);
        requests.add(place_sell_market3);

        return requests;
    }
    @Test
    void noErrorPlaceEventsOneSymbolOneClientAndConsumer() throws InterruptedException {
        KafkaOrderEventUtils kafkaOrderEventUtils = new KafkaOrderEventUtils();
        kafkaOrderEventUtils.makeTopic();
        Market market = Market.getInstance();
        KafkaOrderEventConsumer consumer = KafkaOrderEventConsumer.getInstance();

        DisruptorConfig disruptorConfig = DisruptorConfig.getInstance();
        disruptorConfig.setDisruptor();

        PasswordLoader passwordLoader = PasswordLoader.getInstance();
        passwordLoader.passwordLoaderInit();

        Thread thriftServer = new Thread(() -> {
            ThriftServer server = ThriftServer.getInstance();
            server.startThriftServer();
            System.out.println("server started");
        });
        thriftServer.start();
        Thread thriftClient = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Client thread started");
            try {
                ThriftClient client = new ThriftClient();
                List<Request> requests = generateMarketLimitRequestsOneSymbol();
                for(Request req : requests){
                    client.clientMakeRequest(req, loginRequest);
                }


                client.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

        });
        thriftClient.start();
        thriftClient.join();

        JournaledResults journaledResults = JournaledResults.getInstance();
        ProcessedResults processedResults = ProcessedResults.getInstance();
        consumer.consume();

    }
    public List<Request> generateMarketRequestsOneSymbol(){
        List<Request> requests = new ArrayList<>();
        /// ///////////////////////////////////////// BUY MARKET
        Request place_buy_market1 = new Request("PLACE_ORDER",
                "{\"orderId\":\"10\",\"userId\":\"10\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"20\"}");

        Request place_buy_market2 = new Request("PLACE_ORDER",
                "{\"orderId\":\"11\",\"userId\":\"11\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"3\"}");

        Request place_buy_market3 = new Request("PLACE_ORDER",
                "{\"orderId\":\"12\",\"userId\":\"12\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"7\"}");

        /// //////////////////////////////////// SELL MARKET
        Request place_sell_market1 = new Request("PLACE_ORDER",
                "{\"orderId\":\"23\",\"userId\":\"23\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"10\"}");

        Request place_sell_market2 = new Request("PLACE_ORDER",
                "{\"orderId\":\"24\",\"userId\":\"24\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"1\"}");

        Request place_sell_market3 = new Request("PLACE_ORDER",
                "{\"orderId\":\"25\",\"userId\":\"25\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"7\"}");


        requests.add(place_buy_market1);
        requests.add(place_buy_market2);
        requests.add(place_buy_market3);
        requests.add(place_sell_market1);
        requests.add(place_sell_market2);
        requests.add(place_sell_market3);
        return requests;

    }
    @Test
    void noErrorPlaceMarketOrdersOneSymbolOneClientAndConsumer() throws InterruptedException {
        KafkaOrderEventUtils kafkaOrderEventUtils = new KafkaOrderEventUtils();
        Market market = Market.getInstance();
        KafkaOrderEventConsumer consumer = KafkaOrderEventConsumer.getInstance();
        // kafkaOrderEventUtils.makeTopic();

        DisruptorConfig disruptorConfig = DisruptorConfig.getInstance();
        disruptorConfig.setDisruptor();

        PasswordLoader passwordLoader = PasswordLoader.getInstance();
        passwordLoader.passwordLoaderInit();

        Thread thriftServer = new Thread(() -> {
            ThriftServer server = ThriftServer.getInstance();
            server.startThriftServer();
            System.out.println("server started");
        });
        thriftServer.start();
        Thread thriftClient = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Client thread started");
            try {
                ThriftClient client = new ThriftClient();
                List<Request> requests = generateMarketRequestsOneSymbol();
                for(Request req : requests){
                    client.clientMakeRequest(req, loginRequest);
                }



                client.close();


            } catch (Exception e) {
                e.printStackTrace();
            }

        });

        thriftClient.start();
        thriftClient.join();


        JournaledResults journaledResults = JournaledResults.getInstance();
        ProcessedResults processedResults = ProcessedResults.getInstance();

        assertEquals(6 , journaledResults.getJournaledResultSize()) ;
        assertEquals(0 ,  processedResults.getProcessedOrderResultSize()) ;
        Collection<OrderResult> journalOrderResult = journaledResults.getJournalOrderResult();
        for (OrderResult res : journalOrderResult){
         assertEquals(OrderStatus.EXPIRED , res.getOrder().getStatus());
        }
        consumer.consume();
    }

    public List<Request> generateMarketLimitRequests3Symbols(){
        List<Request> requests = new ArrayList<>();

        /// ///////////////////// BUY LIMIT
        Request place_buy_limit1 = new Request("PLACE_ORDER",
                "{\"orderId\":\"0\",\"userId\":\"0\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"5\"}");

        Request place_buy_limit2 = new Request("PLACE_ORDER",
                "{\"orderId\":\"1\",\"userId\":\"1\",\"symbol\":\"1\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"1\"}");

        Request place_buy_limit3 = new Request("PLACE_ORDER",
                "{\"orderId\":\"2\",\"userId\":\"2\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"94\",\"quantity\":\"21\"}");

        Request place_buy_limit4 = new Request("PLACE_ORDER",
                "{\"orderId\":\"3\",\"userId\":\"3\",\"symbol\":\"2\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"100\",\"quantity\":\"7\"}");

        Request place_buy_limit5 = new Request("PLACE_ORDER",
                "{\"orderId\":\"4\",\"userId\":\"4\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"101\",\"quantity\":\"3\"}");

        Request place_buy_limit6 = new Request("PLACE_ORDER",
                "{\"orderId\":\"5\",\"userId\":\"5\",\"symbol\":\"3\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"97\",\"quantity\":\"10\"}");

        Request place_buy_limit7 = new Request("PLACE_ORDER",
                "{\"orderId\":\"6\",\"userId\":\"6\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"98\",\"quantity\":\"1\"}");

        Request place_buy_limit8 = new Request("PLACE_ORDER",
                "{\"orderId\":\"7\",\"userId\":\"7\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"2\"}");

        Request place_buy_limit9 = new Request("PLACE_ORDER",
                "{\"orderId\":\"8\",\"userId\":\"8\",\"symbol\":\"3\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"97\",\"quantity\":\"33\"}");

        Request place_buy_limit10 = new Request("PLACE_ORDER",
                "{\"orderId\":\"9\",\"userId\":\"9\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"102\",\"quantity\":\"6\"}");

        /// ///////////////////////////////////////// BUY MARKET
        Request place_buy_market1 = new Request("PLACE_ORDER",
                "{\"orderId\":\"10\",\"userId\":\"10\",\"symbol\":\"1\",\"side\":\"BUY\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"20\"}");

        Request place_buy_market2 = new Request("PLACE_ORDER",
                "{\"orderId\":\"11\",\"userId\":\"11\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"3\"}");

        Request place_buy_market3 = new Request("PLACE_ORDER",
                "{\"orderId\":\"12\",\"userId\":\"12\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"7\"}");

        ///    ////////////////////////////////////// SELL LIMIT
        Request place_sell_limit1 = new Request("PLACE_ORDER",
                "{\"orderId\":\"13\",\"userId\":\"13\",\"symbol\":\"1\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"3\"}");

        Request place_sell_limit2 = new Request("PLACE_ORDER",
                "{\"orderId\":\"14\",\"userId\":\"14\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"97\",\"quantity\":\"40\"}");

        Request place_sell_limit3 = new Request("PLACE_ORDER",
                "{\"orderId\":\"15\",\"userId\":\"15\",\"symbol\":\"1\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"100\",\"quantity\":\"1\"}");

        Request place_sell_limit4 = new Request("PLACE_ORDER",
                "{\"orderId\":\"16\",\"userId\":\"16\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"101\",\"quantity\":\"10\"}");

        Request place_sell_limit5 = new Request("PLACE_ORDER",
                "{\"orderId\":\"17\",\"userId\":\"17\",\"symbol\":\"2\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"93\",\"quantity\":\"5\"}");

        Request place_sell_limit6 = new Request("PLACE_ORDER",
                "{\"orderId\":\"18\",\"userId\":\"18\",\"symbol\":\"2\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"98\",\"quantity\":\"2\"}");

        Request place_sell_limit7 = new Request("PLACE_ORDER",
                "{\"orderId\":\"19\",\"userId\":\"19\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"104\",\"quantity\":\"20\"}");

        Request place_sell_limit8 = new Request("PLACE_ORDER",
                "{\"orderId\":\"20\",\"userId\":\"20\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"93\",\"quantity\":\"8\"}");

        Request place_sell_limit9 = new Request("PLACE_ORDER",
                "{\"orderId\":\"21\",\"userId\":\"21\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"10\"}");

        Request place_sell_limit10 = new Request("PLACE_ORDER",
                "{\"orderId\":\"22\",\"userId\":\"22\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"100\",\"quantity\":\"20\"}");

        /// //////////////////////////////////// SELL MARKET
        Request place_sell_market1 = new Request("PLACE_ORDER",
                "{\"orderId\":\"23\",\"userId\":\"23\",\"symbol\":\"2\",\"side\":\"SELL\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"10\"}");

        Request place_sell_market2 = new Request("PLACE_ORDER",
                "{\"orderId\":\"24\",\"userId\":\"24\",\"symbol\":\"2\",\"side\":\"SELL\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"1\"}");

        Request place_sell_market3 = new Request("PLACE_ORDER",
                "{\"orderId\":\"25\",\"userId\":\"25\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"7\"}");


        // ================= ADD ALL TO LIST =================

        requests.add(place_buy_limit1);
        requests.add(place_buy_limit2);
        requests.add(place_buy_limit3);
        requests.add(place_buy_limit4);
        requests.add(place_buy_limit5);
        requests.add(place_buy_limit6);
        requests.add(place_buy_limit7);
        requests.add(place_buy_limit8);
        requests.add(place_buy_limit9);
        requests.add(place_buy_limit10);

        requests.add(place_buy_market1);
        requests.add(place_buy_market2);
        requests.add(place_buy_market3);

        requests.add(place_sell_limit1);
        requests.add(place_sell_limit2);
        requests.add(place_sell_limit3);
        requests.add(place_sell_limit4);
        requests.add(place_sell_limit5);
        requests.add(place_sell_limit6);
        requests.add(place_sell_limit7);
        requests.add(place_sell_limit8);
        requests.add(place_sell_limit9);
        requests.add(place_sell_limit10);

        requests.add(place_sell_market1);
        requests.add(place_sell_market2);
        requests.add(place_sell_market3);

        return requests;
    }

    @Test
    void marketLimitRequests3Symbols() throws InterruptedException {
        KafkaOrderEventUtils kafkaOrderEventUtils = new KafkaOrderEventUtils();
        // kafkaOrderEventUtils.makeTopic();

        DisruptorConfig disruptorConfig = DisruptorConfig.getInstance();
        disruptorConfig.setDisruptor();

        PasswordLoader passwordLoader = PasswordLoader.getInstance();
        passwordLoader.passwordLoaderInit();

        Thread thriftServer = new Thread(() -> {
            ThriftServer server = ThriftServer.getInstance();
            server.startThriftServer();
            System.out.println("server started");
        });
        thriftServer.start();
        Thread thriftClient = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Client thread started");
            try {
                ThriftClient client = new ThriftClient();
                List<Request> requests = generateMarketLimitRequests3Symbols();
                for(Request req : requests){
                    client.clientMakeRequest(req, loginRequest);
                }


//                Request cancel_buy_limit2 = new Request("CANCEL_ORDER",
//                        "{\"orderId\":\"1\",\"userId\":\"1\",\"symbol\":\"1\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"0\",\"quantity\":\"0\"}");
//
//                Request cancel_buy_limit3 = new Request("CANCEL_ORDER",
//                        "{\"orderId\":\"2\",\"userId\":\"2\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"0\",\"quantity\":\"0\"}");
//
//                client.clientMakeRequest(cancel_buy_limit2 , loginRequest);
//                client.clientMakeRequest(cancel_buy_limit3 , loginRequest);


                client.close();


            } catch (Exception e) {
                e.printStackTrace();
            }

        });

        thriftClient.start();
        thriftClient.join();


        JournaledResults journaledResults = JournaledResults.getInstance();
        ProcessedResults processedResults = ProcessedResults.getInstance();

        assertEquals(26 , journaledResults.getJournaledResultSize()) ;
        assertEquals(0 ,  processedResults.getProcessedOrderResultSize()) ;
        Market market = Market.getInstance();
        assertEquals(4, market.getOrderBookMap().size());







    }


    public List<Request> generateMarketLimitRequests3SymbolsDuplicatedID(){
        List<Request> requests = new ArrayList<>();

        /// ///////////////////// BUY LIMIT
        Request place_buy_limit1 = new Request("PLACE_ORDER",
                "{\"orderId\":\"0\",\"userId\":\"0\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"5\"}");

        Request place_buy_limit2 = new Request("PLACE_ORDER",
                "{\"orderId\":\"0\",\"userId\":\"1\",\"symbol\":\"1\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"1\"}");

        Request place_buy_limit3 = new Request("PLACE_ORDER",
                "{\"orderId\":\"2\",\"userId\":\"2\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"94\",\"quantity\":\"21\"}");

        Request place_buy_limit4 = new Request("PLACE_ORDER",
                "{\"orderId\":\"3\",\"userId\":\"3\",\"symbol\":\"2\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"100\",\"quantity\":\"7\"}");

        Request place_buy_limit5 = new Request("PLACE_ORDER",
                "{\"orderId\":\"4\",\"userId\":\"4\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"101\",\"quantity\":\"3\"}");

        Request place_buy_limit6 = new Request("PLACE_ORDER",
                "{\"orderId\":\"5\",\"userId\":\"5\",\"symbol\":\"3\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"97\",\"quantity\":\"10\"}");

        Request place_buy_limit7 = new Request("PLACE_ORDER",
                "{\"orderId\":\"0\",\"userId\":\"6\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"98\",\"quantity\":\"1\"}");

        Request place_buy_limit8 = new Request("PLACE_ORDER",
                "{\"orderId\":\"7\",\"userId\":\"7\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"2\"}");

        Request place_buy_limit9 = new Request("PLACE_ORDER",
                "{\"orderId\":\"8\",\"userId\":\"8\",\"symbol\":\"3\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"97\",\"quantity\":\"33\"}");

        Request place_buy_limit10 = new Request("PLACE_ORDER",
                "{\"orderId\":\"9\",\"userId\":\"9\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"102\",\"quantity\":\"6\"}");

        /// ///////////////////////////////////////// BUY MARKET
        Request place_buy_market1 = new Request("PLACE_ORDER",
                "{\"orderId\":\"10\",\"userId\":\"10\",\"symbol\":\"1\",\"side\":\"BUY\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"20\"}");

        Request place_buy_market2 = new Request("PLACE_ORDER",
                "{\"orderId\":\"0\",\"userId\":\"11\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"3\"}");

        Request place_buy_market3 = new Request("PLACE_ORDER",
                "{\"orderId\":\"12\",\"userId\":\"12\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"7\"}");

        ///    ////////////////////////////////////// SELL LIMIT
        Request place_sell_limit1 = new Request("PLACE_ORDER",
                "{\"orderId\":\"2\",\"userId\":\"13\",\"symbol\":\"1\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"3\"}");

        Request place_sell_limit2 = new Request("PLACE_ORDER",
                "{\"orderId\":\"14\",\"userId\":\"14\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"97\",\"quantity\":\"40\"}");

        Request place_sell_limit3 = new Request("PLACE_ORDER",
                "{\"orderId\":\"2\",\"userId\":\"15\",\"symbol\":\"1\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"100\",\"quantity\":\"1\"}");

        Request place_sell_limit4 = new Request("PLACE_ORDER",
                "{\"orderId\":\"16\",\"userId\":\"16\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"101\",\"quantity\":\"10\"}");

        Request place_sell_limit5 = new Request("PLACE_ORDER",
                "{\"orderId\":\"17\",\"userId\":\"17\",\"symbol\":\"2\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"93\",\"quantity\":\"5\"}");

        Request place_sell_limit6 = new Request("PLACE_ORDER",
                "{\"orderId\":\"18\",\"userId\":\"18\",\"symbol\":\"2\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"98\",\"quantity\":\"2\"}");

        Request place_sell_limit7 = new Request("PLACE_ORDER",
                "{\"orderId\":\"19\",\"userId\":\"19\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"104\",\"quantity\":\"20\"}");

        Request place_sell_limit8 = new Request("PLACE_ORDER",
                "{\"orderId\":\"20\",\"userId\":\"20\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"93\",\"quantity\":\"8\"}");

        Request place_sell_limit9 = new Request("PLACE_ORDER",
                "{\"orderId\":\"21\",\"userId\":\"21\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"10\"}");

        Request place_sell_limit10 = new Request("PLACE_ORDER",
                "{\"orderId\":\"22\",\"userId\":\"22\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"100\",\"quantity\":\"20\"}");

        /// //////////////////////////////////// SELL MARKET
        Request place_sell_market1 = new Request("PLACE_ORDER",
                "{\"orderId\":\"23\",\"userId\":\"23\",\"symbol\":\"2\",\"side\":\"SELL\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"10\"}");

        Request place_sell_market2 = new Request("PLACE_ORDER",
                "{\"orderId\":\"24\",\"userId\":\"24\",\"symbol\":\"2\",\"side\":\"SELL\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"1\"}");

        Request place_sell_market3 = new Request("PLACE_ORDER",
                "{\"orderId\":\"25\",\"userId\":\"25\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"MARKET\",\"price\":\"0\",\"quantity\":\"7\"}");


        // ================= ADD ALL TO LIST =================

        requests.add(place_buy_limit1);
        requests.add(place_buy_limit2);
        requests.add(place_buy_limit3);
        requests.add(place_buy_limit4);
        requests.add(place_buy_limit5);
        requests.add(place_buy_limit6);
        requests.add(place_buy_limit7);
        requests.add(place_buy_limit8);
        requests.add(place_buy_limit9);
        requests.add(place_buy_limit10);

        requests.add(place_buy_market1);
        requests.add(place_buy_market2);
        requests.add(place_buy_market3);

        requests.add(place_sell_limit1);
        requests.add(place_sell_limit2);
        requests.add(place_sell_limit3);
        requests.add(place_sell_limit4);
        requests.add(place_sell_limit5);
        requests.add(place_sell_limit6);
        requests.add(place_sell_limit7);
        requests.add(place_sell_limit8);
        requests.add(place_sell_limit9);
        requests.add(place_sell_limit10);

        requests.add(place_sell_market1);
        requests.add(place_sell_market2);
        requests.add(place_sell_market3);

        return requests;
    }

    @Test
    void marketLimitRequests3SymbolsDuplicatedID() throws InterruptedException {
        KafkaOrderEventUtils kafkaOrderEventUtils = new KafkaOrderEventUtils();
        kafkaOrderEventUtils.makeTopic();

        DisruptorConfig disruptorConfig = DisruptorConfig.getInstance();
        disruptorConfig.setDisruptor();

        PasswordLoader passwordLoader = PasswordLoader.getInstance();
        passwordLoader.passwordLoaderInit();

        Thread thriftServer = new Thread(() -> {
            ThriftServer server = ThriftServer.getInstance();
            server.startThriftServer();
            System.out.println("server started");
        });
        thriftServer.start();
        Thread thriftClient = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Client thread started");
            try {
                ThriftClient client = new ThriftClient();
                List<Request> requests = generateMarketLimitRequests3SymbolsDuplicatedID();
                for(Request req : requests){
                    client.clientMakeRequest(req, loginRequest);
                }
                client.close();


            } catch (Exception e) {
                e.printStackTrace();
            }

        });

        thriftClient.start();
        thriftClient.join();


        JournaledResults journaledResults = JournaledResults.getInstance();
        ProcessedResults processedResults = ProcessedResults.getInstance();

        assertEquals(26 , journaledResults.getJournaledResultSize()) ;
        assertEquals(0 ,  processedResults.getProcessedOrderResultSize()) ;

        Market market = Market.getInstance();
        assertEquals(4, market.getOrderBookMap().size());

    }

    @Test
    void marketLimitSellRequests1SymbolCancelOrder() throws InterruptedException {
        KafkaOrderEventUtils kafkaOrderEventUtils = new KafkaOrderEventUtils();
        kafkaOrderEventUtils.makeTopic();

        DisruptorConfig disruptorConfig = DisruptorConfig.getInstance();
        disruptorConfig.setDisruptor();

        PasswordLoader passwordLoader = PasswordLoader.getInstance();
        passwordLoader.passwordLoaderInit();

        Thread thriftServer = new Thread(() -> {
            ThriftServer server = ThriftServer.getInstance();
            server.startThriftServer();
            System.out.println("server started");
        });
        thriftServer.start();
        Thread thriftClient = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Client thread started");
            try {
                ThriftClient client = new ThriftClient();
                Request place_sell_limit9 = new Request("PLACE_ORDER",
                        "{\"orderId\":\"21\",\"userId\":\"21\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"10\"}");
                Request place_sell_limit10 = new Request("PLACE_ORDER",
                        "{\"orderId\":\"22\",\"userId\":\"22\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"100\",\"quantity\":\"20\"}");
                Request cancel_sell_limit9 = new Request("CANCEL_ORDER",
                        "{\"orderId\":\"21\",\"userId\":\"21\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"0\"}");
                Request cancel_sell_limit10 = new Request("CANCEL_ORDER",
                        "{\"orderId\":\"22\",\"userId\":\"22\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"100\",\"quantity\":\"0\"}");
                client.clientMakeRequest(place_sell_limit9, loginRequest);
                client.clientMakeRequest(place_sell_limit10, loginRequest);
                client.clientMakeRequest(cancel_sell_limit9, loginRequest);
                client.clientMakeRequest(cancel_sell_limit10, loginRequest);

                client.close();


            } catch (Exception e) {
                e.printStackTrace();
            }

        });

        thriftClient.start();
        thriftClient.join();
        JournaledResults journaledResults = JournaledResults.getInstance();
        ProcessedResults processedResults = ProcessedResults.getInstance();
        assertEquals(4 , journaledResults.getJournaledResultSize()) ;
        assertEquals(0 ,  processedResults.getProcessedOrderResultSize()) ;
        Market market = Market.getInstance();
        assertEquals(1, market.getOrderBookMap().size());
    }


    @Test
    void marketLimitSellBuyRequests1SymbolCancelOrder() throws InterruptedException {
        KafkaOrderEventUtils kafkaOrderEventUtils = new KafkaOrderEventUtils();
        kafkaOrderEventUtils.makeTopic();

        DisruptorConfig disruptorConfig = DisruptorConfig.getInstance();
        disruptorConfig.setDisruptor();

        PasswordLoader passwordLoader = PasswordLoader.getInstance();
        passwordLoader.passwordLoaderInit();

        Thread thriftServer = new Thread(() -> {
            ThriftServer server = ThriftServer.getInstance();
            server.startThriftServer();
            System.out.println("server started");
        });
        thriftServer.start();
        Thread thriftClient = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Client thread started");
            try {
                ThriftClient client = new ThriftClient();
                Request place_sell_limit9 = new Request("PLACE_ORDER",
                        "{\"orderId\":\"21\",\"userId\":\"21\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"10\"}");
                Request place_sell_limit10 = new Request("PLACE_ORDER",
                        "{\"orderId\":\"22\",\"userId\":\"22\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"100\",\"quantity\":\"20\"}");
                Request cancel_sell_limit9 = new Request("CANCEL_ORDER",
                        "{\"orderId\":\"21\",\"userId\":\"21\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"0\"}");
                Request cancel_sell_limit10 = new Request("CANCEL_ORDER",
                        "{\"orderId\":\"22\",\"userId\":\"22\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"100\",\"quantity\":\"0\"}");
                client.clientMakeRequest(place_sell_limit9, loginRequest);
                client.clientMakeRequest(place_sell_limit10, loginRequest);
                client.clientMakeRequest(cancel_sell_limit9, loginRequest);
                client.clientMakeRequest(cancel_sell_limit10, loginRequest);

                client.close();


            } catch (Exception e) {
                e.printStackTrace();
            }

        });

        thriftClient.start();
        thriftClient.join();
        JournaledResults journaledResults = JournaledResults.getInstance();
        ProcessedResults processedResults = ProcessedResults.getInstance();
        assertEquals(4 , journaledResults.getJournaledResultSize()) ;
        assertEquals(0 ,  processedResults.getProcessedOrderResultSize()) ;
        Market market = Market.getInstance();
        assertEquals(1, market.getOrderBookMap().size());
    }

    @Test
    void marketLimitSellRequests1SymbolCancelFilledOrder() throws InterruptedException {
        KafkaOrderEventUtils kafkaOrderEventUtils = new KafkaOrderEventUtils();
        kafkaOrderEventUtils.makeTopic();

        DisruptorConfig disruptorConfig = DisruptorConfig.getInstance();
        disruptorConfig.setDisruptor();

        PasswordLoader passwordLoader = PasswordLoader.getInstance();
        passwordLoader.passwordLoaderInit();

        Thread thriftServer = new Thread(() -> {
            ThriftServer server = ThriftServer.getInstance();
            server.startThriftServer();
            System.out.println("server started");
        });
        thriftServer.start();
        Thread thriftClient = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Client thread started");
            try {
                ThriftClient client = new ThriftClient();
                Request place_sell_limit9 = new Request("PLACE_ORDER",
                        "{\"orderId\":\"21\",\"userId\":\"21\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"10\"}");
                Request place_sell_limit10 = new Request("PLACE_ORDER",
                        "{\"orderId\":\"22\",\"userId\":\"22\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"5\"}");
                Request cancel_sell_limit9 = new Request("CANCEL_ORDER",
                        "{\"orderId\":\"21\",\"userId\":\"21\",\"symbol\":\"0\",\"side\":\"SELL\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"0\"}");
                Request cancel_sell_limit10 = new Request("CANCEL_ORDER",
                        "{\"orderId\":\"22\",\"userId\":\"22\",\"symbol\":\"0\",\"side\":\"BUY\",\"type\":\"LIMIT\",\"price\":\"99\",\"quantity\":\"0\"}");
                client.clientMakeRequest(place_sell_limit9, loginRequest);
                client.clientMakeRequest(place_sell_limit10, loginRequest);
                client.clientMakeRequest(cancel_sell_limit9, loginRequest);
                client.clientMakeRequest(cancel_sell_limit10, loginRequest);

                client.close();


            } catch (Exception e) {
                e.printStackTrace();
            }

        });

        thriftClient.start();
        thriftClient.join();
        JournaledResults journaledResults = JournaledResults.getInstance();
        ProcessedResults processedResults = ProcessedResults.getInstance();
        assertEquals(4 , journaledResults.getJournaledResultSize()) ;
        assertEquals(0 ,  processedResults.getProcessedOrderResultSize()) ;
        Market market = Market.getInstance();
        assertEquals(1, market.getOrderBookMap().size());
    }

    @Test
    void CancelAllOrderOneOrderBook() throws InterruptedException {
        Market market = Market.getInstance();
        KafkaOrderEventUtils kafkaOrderEventUtils = new KafkaOrderEventUtils();
        kafkaOrderEventUtils.makeTopic();

        DisruptorConfig disruptorConfig = DisruptorConfig.getInstance();
        disruptorConfig.setDisruptor();

        PasswordLoader passwordLoader = PasswordLoader.getInstance();
        passwordLoader.passwordLoaderInit();

        Thread thriftServer = new Thread(() -> {
            ThriftServer server = ThriftServer.getInstance();
            server.startThriftServer();
            System.out.println("server started");
        });
        thriftServer.start();
        Thread thriftClient = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Client thread started");
            try {
                ThriftClient client = new ThriftClient();
                List<Request> requests = generateMarketLimitRequestsOneSymbol();
                for(Request req : requests){
                    client.clientMakeRequest(req, loginRequest);
                }
                Request cancel_all_request = new Request("CANCEL_ALL_ORDER",
                        "{\"orderId\":\"0\",\"userId\":\"0\",\"symbol\":\"0\",\"side\":\"0\",\"type\":\"0\",\"price\":\"0\",\"quantity\":\"0\"}");
                client.clientMakeRequest(cancel_all_request, loginRequest);

                client.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

        });
        thriftClient.start();
        thriftClient.join();

        JournaledResults journaledResults = JournaledResults.getInstance();
        ProcessedResults processedResults = ProcessedResults.getInstance();

        assertEquals(0 , market.getOrderBookMap().get(0).getBuyTreeMapSize());
        assertEquals(0 , market.getOrderBookMap().get(0).getSellTreeMapSize());

    }

}
