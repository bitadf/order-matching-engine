package org.exchange.core.model;

import java.math.BigDecimal;
import java.time.Instant;

public class Trade {
    private final BigDecimal matchedPrice;
    private final BigDecimal matchedQuantity ;
//    private final Order makerOrder ;
//    private final Order takerOrder ;
    private final long makerOrderId;
    private final long takerOrderId;
    private final long makerUserId;
    private final long takerUserId;
    private final Instant timestamp =  Instant.now();

    public Trade(BigDecimal matchedPrice, BigDecimal matchedQuantity,long makerOrderId, long takerOrderId, long makerUserId, long takerUserId) {
        this.matchedPrice = matchedPrice;
        this.matchedQuantity = matchedQuantity;
        this.makerOrderId = makerOrderId;
        this.takerOrderId = takerOrderId;
        this.makerUserId = makerUserId;
        this.takerUserId = takerUserId;

    }
}
