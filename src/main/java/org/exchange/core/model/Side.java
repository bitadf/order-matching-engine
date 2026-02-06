package org.exchange.core.model;

public enum Side {
        BUY ,
        SELL ;

    public static Side fromInt(int code) {
        return switch (code) {
            case 0  -> BUY;
            case 1  -> SELL;
            default -> throw new IllegalArgumentException("Unknown Side code: " + code);
        };
    }

}
