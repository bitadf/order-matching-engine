package org.exchange.core.model;

public enum OrderStatus {
    NEW ,
    PARTIALLY_FILLED ,
    FILLED ,
    CANCELLED ,
    EXPIRED ,
    ID_DUPLICATED ,
    ID_NOT_FOUND ,

    INVALID_ORDER_QUANTITY,
    INVALID_ORDER_SIDE,
    INVALID_ORDER_PRICE,
    INVALID_ORDER_TYPE ,
    COULD_NOT_FIND_ORDER_IN_ORDER_BOOK,

    SYMBOL_NOT_FOUND;

    public static OrderStatus fromInt(int code) {
        return switch (code) {
            case 0  -> NEW ;
            case 1  -> PARTIALLY_FILLED ;
            case 2  -> FILLED ;
            case 3  -> CANCELLED ;
            case 4  -> EXPIRED ;
            case 5  -> ID_DUPLICATED ;
            case 6  -> ID_NOT_FOUND ;
            case 7  -> INVALID_ORDER_QUANTITY ;
            case 8  -> INVALID_ORDER_SIDE ;
            case 9  -> INVALID_ORDER_PRICE ;
            case 10 -> INVALID_ORDER_TYPE ;
            case 11 -> COULD_NOT_FIND_ORDER_IN_ORDER_BOOK ;
            case 12 -> SYMBOL_NOT_FOUND ;
            default -> throw new IllegalArgumentException("Unknown Side code: " + code);
        };
    }



}
