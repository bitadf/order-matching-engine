package org.exchange.core.model;

public enum OrderType {
    LIMIT ,
    MARKET ;
    public static OrderType fromInt(int code) {
        return switch (code) {
            case 0  -> LIMIT;
            case 1  -> MARKET;
            default -> throw new IllegalArgumentException("Unknown Side code: " + code);
        };
    }
}
