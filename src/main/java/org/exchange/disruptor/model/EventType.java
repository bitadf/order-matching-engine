package org.exchange.disruptor.model;

public enum EventType {
    PLACE_ORDER,
    CANCEL_ORDER,
    CANCEL_ALL_ORDER,
    ADD_SYMBOL ,
    ADMIN_LOGIN ;
    public static EventType fromInt(int code) {
        return switch (code) {
            case 0  -> PLACE_ORDER;
            case 1  -> CANCEL_ORDER;
            case 2  -> CANCEL_ALL_ORDER;
            case 3  -> ADD_SYMBOL;
            case 4  -> ADMIN_LOGIN;
            default -> throw new IllegalArgumentException("Unknown Side code: " + code);
        };
    }
}

