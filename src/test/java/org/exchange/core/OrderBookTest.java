package org.exchange.core;

import org.exchange.core.model.Order;
import org.exchange.core.model.OrderStatus;
import org.exchange.core.model.OrderType;
import org.exchange.core.model.Side;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
class OrderBookTest {

    private OrderBook orderBook;

    private static final int SYMBOL_BTC = 0;
    //private static final int SYMBOL_BTC_EUR = 2;
    @BeforeEach
    void setUp() {
        orderBook = new OrderBook(SYMBOL_BTC);
    }
    @Test
    void Limit0ReBuy1InSell(){
        Order sellOrder = new Order(1L , 101L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("10.0"));
        orderBook.placeOrder( sellOrder );
        assertEquals(new BigDecimal("10.0") , sellOrder.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo( sellOrder.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder.getStatus());
        assertFalse(orderBook.sellTreeMap.isEmpty());
        assertTrue(orderBook.buyTreeMap.isEmpty());

    }

    @Test
    void Limit0ReSell1InBuy(){
        Order buyOrder = new Order(1L , 101L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("10.0"));
        orderBook.placeOrder( buyOrder );
        assertEquals(new BigDecimal("10.0") , buyOrder.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo(buyOrder.getFilledAmount()));
        assertEquals(OrderStatus.NEW , buyOrder.getStatus());
        assertTrue(orderBook.sellTreeMap.isEmpty());
        assertFalse(orderBook.buyTreeMap.isEmpty());
    }
    @Test
    void Limit1ReSell1InBuy(){
        Order sellOrder = new Order(1L , 101L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("10.0"));
        Order buyOrder = new Order(2L , 102L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("10.0"));
        orderBook.placeOrder( sellOrder );
        orderBook.placeOrder(buyOrder);

        assertEquals(0, BigDecimal.ZERO.compareTo( sellOrder.getRemainingQuantity()));
        assertEquals(new BigDecimal("10.0") , sellOrder.getFilledAmount());
        assertEquals(OrderStatus.FILLED , sellOrder.getStatus());

        assertEquals(0, BigDecimal.ZERO.compareTo(buyOrder.getRemainingQuantity()));
        assertEquals(new BigDecimal("10.0") , buyOrder.getFilledAmount());
        assertEquals(OrderStatus.FILLED , sellOrder.getStatus());

        assertTrue(orderBook.sellTreeMap.isEmpty());
        assertTrue(orderBook.buyTreeMap.isEmpty());


    }

    @Test
    void Limit1ReBuy1InSell(){
        Order sellOrder = new Order(1L , 101L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("10.0"));
        Order buyOrder = new Order(2L , 102L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("10.0"));
        orderBook.placeOrder(buyOrder);
        orderBook.placeOrder( sellOrder );

        assertEquals(0, BigDecimal.ZERO.compareTo(sellOrder.getRemainingQuantity()));
        assertEquals(new BigDecimal("10.0") , sellOrder.getFilledAmount());
        assertEquals(OrderStatus.FILLED , sellOrder.getStatus());

        assertEquals(0, BigDecimal.ZERO.compareTo( buyOrder.getRemainingQuantity()));
        assertEquals(new BigDecimal("10.0") , buyOrder.getFilledAmount());
        assertEquals(OrderStatus.FILLED , sellOrder.getStatus());

        assertTrue(orderBook.sellTreeMap.isEmpty());
        assertTrue(orderBook.buyTreeMap.isEmpty());

    }

    @Test
    void Limit4ReBuy1InSell(){
        Order buyOrder1 = new Order(1L , 101L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("1"));
        Order buyOrder2 = new Order(2L , 102L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("5"));
        Order buyOrder3 = new Order(3L , 103L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("2"));
        Order buyOrder4 = new Order(4L , 104L , SYMBOL_BTC ,Side.BUY , OrderType.LIMIT , new BigDecimal("95") , new BigDecimal("3"));
        Order sellOrder = new Order(5L , 105L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("95") , new BigDecimal("5"));


        orderBook.placeOrder(buyOrder1);
        orderBook.placeOrder(buyOrder2);
        orderBook.placeOrder(buyOrder3);
        orderBook.placeOrder(buyOrder4);
        orderBook.placeOrder(sellOrder);

        assertEquals(new BigDecimal("1"), buyOrder1.getRemainingQuantity());
        assertEquals(BigDecimal.ZERO , buyOrder1.getFilledAmount());
        assertEquals(OrderStatus.NEW , buyOrder1.getStatus());

        assertEquals(new BigDecimal("5"), buyOrder2.getRemainingQuantity());
        assertEquals(0,BigDecimal.ZERO.compareTo( buyOrder2.getFilledAmount()));
        assertEquals(OrderStatus.NEW , buyOrder2.getStatus());

        assertEquals(new BigDecimal("2"), buyOrder3.getRemainingQuantity());
        assertEquals(BigDecimal.ZERO , buyOrder3.getFilledAmount());
        assertEquals(OrderStatus.NEW , buyOrder3.getStatus());


        assertEquals(0,BigDecimal.ZERO.compareTo( buyOrder4.getRemainingQuantity()));
        assertEquals(new BigDecimal("3") , buyOrder4.getFilledAmount());
        assertEquals(OrderStatus.FILLED , buyOrder4.getStatus());


        assertEquals(new BigDecimal("2"), sellOrder.getRemainingQuantity());
        assertEquals(new BigDecimal("3") , sellOrder.getFilledAmount());
        assertEquals(OrderStatus.PARTIALLY_FILLED , sellOrder.getStatus());

        assertEquals( 2, orderBook.buyTreeMap.size());
        assertEquals(1 , orderBook.sellTreeMap.size());


    }

    @Test
    void Limit4ReBuy1InSellNoKeyFound(){
        Order buyOrder1 = new Order(1L , 101L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("1"));
        Order buyOrder2 = new Order(2L , 102L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("5"));
        Order buyOrder3 = new Order(3L , 103L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("2"));
        Order buyOrder4 = new Order(4L , 104L , SYMBOL_BTC ,Side.BUY , OrderType.LIMIT , new BigDecimal("95") , new BigDecimal("3"));
        Order sellOrder = new Order(5L , 105L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("96") , new BigDecimal("5"));


        orderBook.placeOrder(buyOrder1);
        orderBook.placeOrder(buyOrder2);
        orderBook.placeOrder(buyOrder3);
        orderBook.placeOrder(buyOrder4);
        orderBook.placeOrder(sellOrder);

        assertEquals(new BigDecimal("1"), buyOrder1.getRemainingQuantity());
        assertEquals(0 ,BigDecimal.ZERO.compareTo( buyOrder1.getFilledAmount()));
        assertEquals(OrderStatus.NEW , buyOrder1.getStatus());

        assertEquals(new BigDecimal("5"), buyOrder2.getRemainingQuantity());
        assertEquals(0 , BigDecimal.ZERO.compareTo(buyOrder2.getFilledAmount()));
        assertEquals(OrderStatus.NEW , buyOrder2.getStatus());

        assertEquals(new BigDecimal("2"), buyOrder3.getRemainingQuantity());
        assertEquals(0 ,BigDecimal.ZERO.compareTo( buyOrder3.getFilledAmount()));
        assertEquals(OrderStatus.NEW , buyOrder3.getStatus());


        assertEquals(new BigDecimal("3") , buyOrder4.getRemainingQuantity());
        assertEquals(0 , BigDecimal.ZERO.compareTo(buyOrder4.getFilledAmount()));
        assertEquals(OrderStatus.NEW , buyOrder4.getStatus());


        assertEquals(new BigDecimal("5"), sellOrder.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo(sellOrder.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder.getStatus());

        assertEquals( 3, orderBook.buyTreeMap.size());
        assertEquals(1 , orderBook.sellTreeMap.size());


    }
    @Test
    void Limit4ReSell1InBuy(){
        Order sellOrder1 = new Order(1L , 101L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("1"));
        Order sellOrder2 = new Order(2L , 102L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("5"));
        Order sellOrder3 = new Order(3L , 103L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("2"));
        Order sellOrder4 = new Order(4L , 104L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("95") , new BigDecimal("3"));
        Order buyOrder = new Order(5L , 105L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("95") , new BigDecimal("5"));
        orderBook.placeOrder(sellOrder1);
        orderBook.placeOrder(sellOrder2);
        orderBook.placeOrder(sellOrder3);
        orderBook.placeOrder(sellOrder4);
        orderBook.placeOrder(buyOrder);

        assertEquals(new BigDecimal("1"), sellOrder1.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo(sellOrder1.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder1.getStatus());

        assertEquals(new BigDecimal("5"), sellOrder2.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo( sellOrder2.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder2.getStatus());

        assertEquals(new BigDecimal("2"), sellOrder3.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo( sellOrder3.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder3.getStatus());


        assertEquals(0, BigDecimal.ZERO.compareTo( sellOrder4.getRemainingQuantity()));
        assertEquals(new BigDecimal("3") , sellOrder4.getFilledAmount());
        assertEquals(OrderStatus.FILLED , sellOrder4.getStatus());


        assertEquals(new BigDecimal("2"), buyOrder.getRemainingQuantity());
        assertEquals(new BigDecimal("3") , buyOrder.getFilledAmount());
        assertEquals(OrderStatus.PARTIALLY_FILLED , buyOrder.getStatus());

        assertEquals( 1, orderBook.buyTreeMap.size());
        assertEquals(2, orderBook.sellTreeMap.size());
    }

    @Test
    void Limit4ReSell1InBuyNoKeyFound(){
        Order sellOrder1 = new Order(1L , 101L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("1"));
        Order sellOrder2 = new Order(2L , 102L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("5"));
        Order sellOrder3 = new Order(3L , 103L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("2"));
        Order sellOrder4 = new Order(4L , 104L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("95") , new BigDecimal("3"));
        Order buyOrder = new Order(5L , 105L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("96") , new BigDecimal("5"));
        orderBook.placeOrder(sellOrder1);
        orderBook.placeOrder(sellOrder2);
        orderBook.placeOrder(sellOrder3);
        orderBook.placeOrder(sellOrder4);
        orderBook.placeOrder(buyOrder);

        assertEquals(new BigDecimal("1"), sellOrder1.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo(sellOrder1.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder1.getStatus());

        assertEquals(new BigDecimal("5"), sellOrder2.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo( sellOrder2.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder2.getStatus());

        assertEquals(new BigDecimal("2"), sellOrder3.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo( sellOrder3.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder3.getStatus());


        assertEquals(new BigDecimal("3"), sellOrder4.getRemainingQuantity());
        assertEquals(0,BigDecimal.ZERO.compareTo( sellOrder4.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder4.getStatus());


        assertEquals(new BigDecimal("5"), buyOrder.getRemainingQuantity());
        assertEquals(0 ,BigDecimal.ZERO.compareTo( buyOrder.getFilledAmount()));
        assertEquals(OrderStatus.NEW , buyOrder.getStatus());

        assertEquals( 1, orderBook.buyTreeMap.size());
        assertEquals(3, orderBook.sellTreeMap.size());
    }

    @Test
    void Limit3ReBuy1InSellHigherPrice(){
        Order buyOrder1 = new Order(1L , 101L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("1"));
        Order buyOrder2 = new Order(2L , 102L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("5"));
        Order buyOrder3 = new Order(3L , 103L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("2"));
        Order sellOrder = new Order(4L , 104L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("101") , new BigDecimal("1"));

        orderBook.placeOrder(buyOrder1);
        orderBook.placeOrder(buyOrder2);
        orderBook.placeOrder(buyOrder3);
        orderBook.placeOrder(sellOrder);


        assertEquals(new BigDecimal("1"),  buyOrder1.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo(buyOrder1.getFilledAmount()));
        assertEquals(OrderStatus.NEW , buyOrder1.getStatus());

        assertEquals(new BigDecimal("5") , buyOrder2.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo(buyOrder2.getFilledAmount()));
        assertEquals(OrderStatus.NEW , buyOrder2.getStatus());

        assertEquals(new BigDecimal("2"),buyOrder3.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo( buyOrder3.getFilledAmount()));
        assertEquals(OrderStatus.NEW , buyOrder3.getStatus());

        assertEquals(new BigDecimal("1"), sellOrder.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo(sellOrder.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder.getStatus());



        assertEquals( 2, orderBook.buyTreeMap.size());
        assertEquals(1, orderBook.sellTreeMap.size());


    }

    @Test
    void Limit3ReSell1InBuyHigherPrice(){
        Order sellOrder1 = new Order(1L , 101L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("1"));
        Order sellOrder2 = new Order(2L , 102L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT ,new BigDecimal("97") , new BigDecimal("5"));
        Order sellOrder3 = new Order(3L , 103L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("2"));
        Order buyOrder = new Order(4L , 104L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("101") , new BigDecimal("1"));

        orderBook.placeOrder(sellOrder1);
        orderBook.placeOrder(sellOrder2);
        orderBook.placeOrder(sellOrder3);
        orderBook.placeOrder(buyOrder);


        assertEquals(0, BigDecimal.ZERO.compareTo(sellOrder1.getRemainingQuantity()));
        assertEquals(new BigDecimal("1") , sellOrder1.getFilledAmount());
        assertEquals(OrderStatus.FILLED , sellOrder1.getStatus());

        assertEquals(new BigDecimal("5"), sellOrder2.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo(sellOrder2.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder2.getStatus());

        assertEquals( new BigDecimal("2"), sellOrder3.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo(sellOrder3.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder3.getStatus());

        assertEquals(0, BigDecimal.ZERO.compareTo(buyOrder.getRemainingQuantity()));
        assertEquals(new BigDecimal("1"), buyOrder.getFilledAmount());
        assertEquals(OrderStatus.FILLED , buyOrder.getStatus());



        assertEquals( 1, orderBook.sellTreeMap.size());
        assertEquals(0, orderBook.buyTreeMap.size());
    }

    @Test
    void Limit3ReSell1InBuyLowerPrice(){
        Order sellOrder1 = new Order(1L , 101L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("1"));
        Order sellOrder2 = new Order(2L , 102L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("5"));
        Order sellOrder3 = new Order(3L , 103L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("2"));
        Order buyOrder = new Order(4L , 104L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("94") , new BigDecimal("3"));

        orderBook.placeOrder(sellOrder1);
        orderBook.placeOrder(sellOrder2);
        orderBook.placeOrder(sellOrder3);
        orderBook.placeOrder(buyOrder);


        assertEquals(new BigDecimal("1"), sellOrder1.getRemainingQuantity());
        assertEquals(0 , BigDecimal.ZERO.compareTo(sellOrder1.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder1.getStatus());

        assertEquals(new BigDecimal("5"), sellOrder2.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo(sellOrder2.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder2.getStatus());

        assertEquals(new BigDecimal("2"), sellOrder3.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo(sellOrder3.getFilledAmount()));
        assertEquals(OrderStatus.NEW , sellOrder3.getStatus());

        assertEquals(new BigDecimal("3"), buyOrder.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo(buyOrder.getFilledAmount()));
        assertEquals(OrderStatus.NEW , buyOrder.getStatus());



        assertEquals( 2, orderBook.sellTreeMap.size());
        assertEquals(1, orderBook.buyTreeMap.size());


    }


    @Test
    void Limit3ReBuy1InSellLowerPrice(){
        Order buyOrder1 = new Order(1L , 101L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("1"));
        Order buyOrder2 = new Order(2L , 102L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("5"));
        Order buyOrder3 = new Order(3L , 103L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("2"));
        Order sellOrder = new Order(4L , 104L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("94") , new BigDecimal("3"));

        orderBook.placeOrder(buyOrder1);
        orderBook.placeOrder(buyOrder2);
        orderBook.placeOrder(buyOrder3);
        orderBook.placeOrder(sellOrder);


        assertEquals(new BigDecimal("1"), buyOrder1.getRemainingQuantity());
        assertEquals(0 , BigDecimal.ZERO.compareTo(buyOrder1.getFilledAmount()));
        assertEquals(OrderStatus.NEW , buyOrder1.getStatus());

//        assertEquals(new BigDecimal("2"), buyOrder2.getRemainingQuantity());
//        assertEquals(new BigDecimal("3") , buyOrder2.getFilledAmount());
//        assertEquals(OrderStatus.PARTIALLY_FILLED , buyOrder2.getStatus());

        assertEquals(new BigDecimal("2"), buyOrder3.getRemainingQuantity());
        assertEquals(0, BigDecimal.ZERO.compareTo(buyOrder3.getFilledAmount()));
        assertEquals(OrderStatus.NEW , buyOrder3.getStatus());

        assertEquals(0, BigDecimal.ZERO.compareTo(sellOrder.getRemainingQuantity()));
        assertEquals(new BigDecimal("3"), sellOrder.getFilledAmount());
        assertEquals(OrderStatus.FILLED , sellOrder.getStatus());



        assertEquals( 2, orderBook.buyTreeMap.size());
        assertEquals(0, orderBook.sellTreeMap.size());

    }

    @Test
    void Market4ReBuy1InSellFilled(){
        Order buyOrder1 = new Order(1L , 101L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("1"));
        Order buyOrder2 = new Order(2L , 102L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("3"));
        Order buyOrder3 = new Order(3L , 103L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("1"));
        Order buyOrder4 = new Order(4L , 104L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("95") , new BigDecimal("1"));
        Order sellOrder = new Order(5L , 105L , SYMBOL_BTC , Side.SELL , OrderType.MARKET , null, new BigDecimal("5"));
        orderBook.placeOrder(buyOrder1);
        orderBook.placeOrder(buyOrder2);
        orderBook.placeOrder(buyOrder3);
        orderBook.placeOrder(buyOrder4);
        orderBook.placeOrder(sellOrder);

        assertEquals(BigDecimal.ZERO, buyOrder1.getRemainingQuantity());
        assertEquals(new BigDecimal("1"), buyOrder1.getFilledAmount());
        //assertEquals(new BigDecimal("100.00000000"),buyOrder1.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , buyOrder1.getStatus());

        assertEquals(BigDecimal.ZERO, buyOrder2.getRemainingQuantity());
        assertEquals(new BigDecimal("3"), buyOrder2.getFilledAmount());
        //assertEquals(new BigDecimal("97.00000000"),buyOrder2.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , buyOrder2.getStatus());

        assertEquals(BigDecimal.ZERO, buyOrder3.getRemainingQuantity());
        assertEquals(new BigDecimal("1"), buyOrder3.getFilledAmount());
        //assertEquals(new BigDecimal("97.00000000"),buyOrder3.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , buyOrder3.getStatus());

        assertEquals(new BigDecimal("1"), buyOrder4.getRemainingQuantity());
        assertEquals(0 , BigDecimal.ZERO.compareTo(buyOrder4.getFilledAmount()));
        //assertEquals(BigDecimal.ZERO , buyOrder4.getAverageFillPrice());
        assertEquals(OrderStatus.NEW , buyOrder4.getStatus());

        assertEquals(BigDecimal.ZERO, sellOrder.getRemainingQuantity());
        assertEquals(new BigDecimal("5"), sellOrder.getFilledAmount());
        //assertEquals(new BigDecimal("97.60000000"), sellOrder.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , sellOrder.getStatus());

        assertEquals( 1, orderBook.buyTreeMap.size());
        assertEquals(0 , orderBook.sellTreeMap.size());
    }


    @Test
    void Market4ReBuy1InSellPartiallyFilled(){
        Order buyOrder1 = new Order(1L , 101L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("1"));
        Order buyOrder2 = new Order(2L , 102L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("3"));
        Order buyOrder3 = new Order(3L , 103L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("1"));
        Order buyOrder4 = new Order(4L , 104L , SYMBOL_BTC , Side.BUY , OrderType.LIMIT , new BigDecimal("95") , new BigDecimal("1"));
        Order sellOrder = new Order(5L , 105L , SYMBOL_BTC , Side.SELL , OrderType.MARKET , null, new BigDecimal("20"));
        orderBook.placeOrder(buyOrder1);
        orderBook.placeOrder(buyOrder2);
        orderBook.placeOrder(buyOrder3);
        orderBook.placeOrder(buyOrder4);
        orderBook.placeOrder(sellOrder);

        assertEquals(BigDecimal.ZERO, buyOrder1.getRemainingQuantity());
        assertEquals(new BigDecimal("1"), buyOrder1.getFilledAmount());
        //assertEquals(new BigDecimal("100.00000000"),buyOrder1.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , buyOrder1.getStatus());

        assertEquals(BigDecimal.ZERO, buyOrder2.getRemainingQuantity());
        assertEquals(new BigDecimal("3"), buyOrder2.getFilledAmount());
        //assertEquals(new BigDecimal("97.00000000"),buyOrder2.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , buyOrder2.getStatus());

        assertEquals(BigDecimal.ZERO, buyOrder3.getRemainingQuantity());
        assertEquals(new BigDecimal("1"), buyOrder3.getFilledAmount());
        //assertEquals(new BigDecimal("97.00000000"),buyOrder3.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , buyOrder3.getStatus());

        assertEquals(0 , BigDecimal.ZERO.compareTo( buyOrder4.getRemainingQuantity()));
        assertEquals(new BigDecimal("1") ,buyOrder4.getFilledAmount());
        //assertEquals(BigDecimal.ZERO , buyOrder4.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , buyOrder4.getStatus());

        assertEquals(new BigDecimal("14"), sellOrder.getRemainingQuantity());
        assertEquals(new BigDecimal("6"), sellOrder.getFilledAmount());
        //assertEquals(new BigDecimal("97.60000000"), sellOrder.getAverageFillPrice());
        assertEquals(OrderStatus.EXPIRED , sellOrder.getStatus());

        assertEquals( 0, orderBook.buyTreeMap.size());
        assertEquals(0 , orderBook.sellTreeMap.size());
    }


    @Test
    void Market4ReSell1InBuyFilled(){
        Order sellOrder1 = new Order(1L , 101L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("1"));
        Order sellOrder2 = new Order(2L , 102L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("3"));
        Order sellOrder3 = new Order(3L , 103L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("1"));
        Order sellOrder4 = new Order(4L , 104L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("95") , new BigDecimal("1"));
        Order buyOrder = new Order(5L , 105L , SYMBOL_BTC , Side.BUY , OrderType.MARKET , null, new BigDecimal("5"));
        orderBook.placeOrder(sellOrder1);
        orderBook.placeOrder(sellOrder2);
        orderBook.placeOrder(sellOrder3);
        orderBook.placeOrder(sellOrder4);
        orderBook.placeOrder(buyOrder);

        assertEquals(new BigDecimal("1"), sellOrder1.getRemainingQuantity());
        assertEquals(0,BigDecimal.ZERO.compareTo( sellOrder1.getFilledAmount()));
        //assertEquals(new BigDecimal("100.00000000"),buyOrder1.getAverageFillPrice());
        assertEquals(OrderStatus.NEW , sellOrder1.getStatus());

        assertEquals(BigDecimal.ZERO, sellOrder2.getRemainingQuantity());
        assertEquals(new BigDecimal("3"), sellOrder2.getFilledAmount());
        //assertEquals(new BigDecimal("97.00000000"),buyOrder2.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , sellOrder2.getStatus());

        assertEquals(BigDecimal.ZERO, sellOrder3.getRemainingQuantity());
        assertEquals(new BigDecimal("1"), sellOrder3.getFilledAmount());
        //assertEquals(new BigDecimal("97.00000000"),buyOrder3.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , sellOrder3.getStatus());

        assertEquals(0,BigDecimal.ZERO.compareTo( sellOrder4.getRemainingQuantity()));
        assertEquals(new BigDecimal("1") , sellOrder4.getFilledAmount());
        //assertEquals(BigDecimal.ZERO , buyOrder4.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , sellOrder4.getStatus());

        assertEquals(BigDecimal.ZERO, buyOrder.getRemainingQuantity());
        assertEquals(new BigDecimal("5"), buyOrder.getFilledAmount());
        //assertEquals(new BigDecimal("97.60000000"), sellOrder.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , buyOrder.getStatus());

        assertEquals( 0, orderBook.buyTreeMap.size());
        assertEquals(1 , orderBook.sellTreeMap.size());
    }


    @Test
    void Market4ReSell1InBuyPartiallyFilled(){
        Order sellOrder1 = new Order(1L , 101L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("1"));
        Order sellOrder2 = new Order(2L , 102L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("3"));
        Order sellOrder3 = new Order(3L , 103L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("97") , new BigDecimal("1"));
        Order sellOrder4 = new Order(4L , 104L , SYMBOL_BTC , Side.SELL , OrderType.LIMIT , new BigDecimal("95") , new BigDecimal("1"));
        Order buyOrder = new Order(5L , 105L , SYMBOL_BTC , Side.BUY , OrderType.MARKET , null, new BigDecimal("20"));
        orderBook.placeOrder(sellOrder1);
        orderBook.placeOrder(sellOrder2);
        orderBook.placeOrder(sellOrder3);
        orderBook.placeOrder(sellOrder4);
        orderBook.placeOrder(buyOrder);

        assertEquals(0, BigDecimal.ZERO.compareTo(sellOrder1.getRemainingQuantity()));
        assertEquals(new BigDecimal("1"),sellOrder1.getFilledAmount());
        //assertEquals(new BigDecimal("100.00000000"),buyOrder1.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , sellOrder1.getStatus());

        assertEquals(BigDecimal.ZERO, sellOrder2.getRemainingQuantity());
        assertEquals(new BigDecimal("3"), sellOrder2.getFilledAmount());
        //assertEquals(new BigDecimal("97.00000000"),buyOrder2.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , sellOrder2.getStatus());

        assertEquals(BigDecimal.ZERO, sellOrder3.getRemainingQuantity());
        assertEquals(new BigDecimal("1"), sellOrder3.getFilledAmount());
        //assertEquals(new BigDecimal("97.00000000"),buyOrder3.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , sellOrder3.getStatus());

        assertEquals(0,BigDecimal.ZERO.compareTo( sellOrder4.getRemainingQuantity()));
        assertEquals(new BigDecimal("1") , sellOrder4.getFilledAmount());
        //assertEquals(BigDecimal.ZERO , buyOrder4.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , sellOrder4.getStatus());

        assertEquals(new BigDecimal("14"), buyOrder.getRemainingQuantity());
        assertEquals(new BigDecimal("6"), buyOrder.getFilledAmount());
        //assertEquals(new BigDecimal("97.60000000"), sellOrder.getAverageFillPrice());
        assertEquals(OrderStatus.EXPIRED , buyOrder.getStatus());

        assertEquals( 0, orderBook.buyTreeMap.size());
        assertEquals(0 , orderBook.sellTreeMap.size());
    }

    @Test
    void Market1ReBuy1InExpired(){
        Order buyOrder1 = new Order(
                1L , 101L , SYMBOL_BTC ,
                Side.BUY , OrderType.LIMIT ,
                new BigDecimal("100.00") , new BigDecimal("1")
        );
        Order sellOrder = new Order(
                5L , 105L , SYMBOL_BTC ,
                Side.SELL , OrderType.MARKET ,
                null, new BigDecimal("5")
        );
        orderBook.placeOrder(buyOrder1);
        orderBook.placeOrder(sellOrder);

        assertEquals(BigDecimal.ZERO, buyOrder1.getRemainingQuantity());
        assertEquals(new BigDecimal("1"), buyOrder1.getFilledAmount());
        //assertEquals(new BigDecimal("100.00000000"),buyOrder1.getAverageFillPrice());
        assertEquals(OrderStatus.FILLED , buyOrder1.getStatus());

        assertEquals(new BigDecimal("4"), sellOrder.getRemainingQuantity());
        assertEquals(new BigDecimal("1"), sellOrder.getFilledAmount());
        //assertEquals(new BigDecimal("100.00000000"), sellOrder.getAverageFillPrice());
        assertEquals(OrderStatus.EXPIRED , sellOrder.getStatus());


    }

//    @Test
//    void CancelSellOrder(){
//        Order sellOrder = new Order(2L, 102L, SYMBOL_BTC, Side.SELL, OrderType.LIMIT,
//                new BigDecimal("101"), new BigDecimal("3"));
//        Order buyOrder = new Order(1L, 101L, SYMBOL_BTC, Side.BUY, OrderType.LIMIT,
//                new BigDecimal("99"), new BigDecimal("5"));
//        orderBook.placeOrder(sellOrder);
//        orderBook.placeOrder(buyOrder);
//
//        orderBook.cancelOrder(sellOrder);
//
//        assertEquals(1 , orderBook.buyTreeMap.size());
//        assertEquals(0, orderBook.sellTreeMap.size());
//
//        assertFalse(orderBook.orderById.isEmpty());
//    }
//
//    @Test
//    void CancelBuyOrder(){
//        Order sellOrder = new Order(2L, 102L, SYMBOL_BTC, Side.SELL, OrderType.LIMIT,
//                new BigDecimal("101"), new BigDecimal("3"));
//        Order buyOrder = new Order(1L, 101L, SYMBOL_BTC, Side.BUY, OrderType.LIMIT,
//                new BigDecimal("99"), new BigDecimal("5"));
//        orderBook.placeOrder(sellOrder);
//        orderBook.placeOrder(buyOrder);
//
//        orderBook.cancelOrder(buyOrder);
//
//        assertEquals(0 , orderBook.buyTreeMap.size());
//        assertEquals(1, orderBook.sellTreeMap.size());
//
//        assertFalse(orderBook.orderById.isEmpty());
//    }
//    @Test
//    void CancelAll() {
//        orderBook.placeOrder(new Order(1L, 101L, SYMBOL_BTC, Side.BUY, OrderType.LIMIT,
//                new BigDecimal("99"), new BigDecimal("5")));
//        orderBook.placeOrder(new Order(2L, 102L, SYMBOL_BTC, Side.SELL, OrderType.LIMIT,
//                new BigDecimal("101"), new BigDecimal("3")));
//
//        orderBook.cancelAll();
//
//        assertTrue(orderBook.buyTreeMap.isEmpty());
//        assertTrue(orderBook.sellTreeMap.isEmpty());
//        assertTrue(orderBook.orderById.isEmpty());
//    }
//    @Test
//    @DisplayName("multiple sellers market buyer")
//    void testMultipleSellersMarketBuyer() {
//        Order sell1 = new Order(1L, 101L, SYMBOL_BTC, Side.SELL, OrderType.LIMIT,
//                new BigDecimal("100"), new BigDecimal("2"));
//        Order sell2 = new Order(2L, 102L, SYMBOL_BTC, Side.SELL, OrderType.LIMIT,
//                new BigDecimal("100"), new BigDecimal("3"));
//        Order sell3 = new Order(3L, 103L, SYMBOL_BTC, Side.SELL, OrderType.LIMIT,
//                new BigDecimal("98"), new BigDecimal("1"));
//
//        Order buy = new Order(4L, 104L, SYMBOL_BTC, Side.BUY, OrderType.MARKET,
//                null, new BigDecimal("10"));
//
//        orderBook.placeOrder(sell1);
//        orderBook.placeOrder(sell2);
//        orderBook.placeOrder(sell3);
//        orderBook.placeOrder(buy);
//        assertEquals(OrderStatus.EXPIRED , buy.getStatus());
//        assertEquals(new BigDecimal("6") , buy.getFilledAmount());
//        assertEquals(new BigDecimal("4") , buy.getRemainingQuantity());
//
//        assertEquals(orderBook.buyTreeMap.isEmpty(), true);
//        assertEquals(orderBook.sellTreeMap.isEmpty(), true);
//        assertEquals(OrderStatus.FILLED , sell1.getStatus());
//        assertEquals(OrderStatus.FILLED , sell2.getStatus());
//        assertEquals(OrderStatus.FILLED , sell3.getStatus());
//
//
//
//    }
////    @Test
//    @DisplayName("Cancel order")
//    void testCancelOrder() {
//        Order limitSell = new Order(1L, 101L, SYMBOL_BTC, Side.SELL, OrderType.LIMIT,
//                new BigDecimal("100"), new BigDecimal("10"));
//
//        orderBook.placeOrder(limitSell);
//
//        orderBook.cancelOrder(limitSell);
//
//        assertEquals(OrderStatus.CANCELLED, limitSell.getStatus());
//        assertTrue(orderBook.sellTreeMap.isEmpty());
//        assertTrue(orderBook.orderById.isEmpty());
//    }
  
}