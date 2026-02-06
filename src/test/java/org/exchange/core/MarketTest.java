package org.exchange.core;

import org.exchange.core.model.Order;
import org.exchange.core.model.OrderType;
import org.exchange.core.model.Side;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class MarketTest {

    @BeforeEach
    void setUp() {

        Market market = Market.getInstance();
    }

    @Test
    void Make10OrderBooks(){
        Market market = Market.getInstance();
        for (int i = 1; i <= 10; i++) {
            market.makeOrderBook(i);
        }
        assertEquals(10 , market.getOrderBookMap().size());
    }

    @Test
    void Make10OrderBooksAdd1OOrdersEach(){
        Market market = Market.getInstance();
        for (int i = 1; i <= 10; i++) {
            market.makeOrderBook(i);
        }
        for (int i = 1; i <= 10; i++) {
            market.placeOrder(new Order(i , i , i , Side.SELL , OrderType.LIMIT , new BigDecimal("100.00") , new BigDecimal("10.0")));
        }
        for (int i = 1; i <= 10; i++) {
            assertEquals(1 , market.getOrderBookMap().get(i).sellTreeMap.size());
            assertEquals(0 , market.getOrderBookMap().get(i).buyTreeMap.size());
        }
        assertEquals(10 , market.getOrderBookMap().size());
    }


}