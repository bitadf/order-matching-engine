package org.exchange.core.model;

import java.util.HashMap;

public class Symbol {
    private static HashMap<Integer , String> symbols ;
    public Symbol(HashMap<Integer, String> symbols) {
     this.symbols = symbols;
    }
    public static void setSymbols(HashMap<Integer, String> symbols) {
        Symbol.symbols = symbols;
    }
    public static void addSymbol(Integer symbol, String symbolName){
        symbols.put(symbol,symbolName);
    }
    public static void removeSymbol(Integer symbol){
        symbols.remove(symbol);
    }
    public static HashMap<Integer , String>  getSymbols(){
        return symbols;
    }
}
