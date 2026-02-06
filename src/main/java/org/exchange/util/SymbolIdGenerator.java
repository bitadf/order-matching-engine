package org.exchange.util;

import org.exchange.core.model.Symbol;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class SymbolIdGenerator {

    public int findSymbol(String symbolName){
        if(symbolName == null){
            throw new IllegalArgumentException("symbolName is null");
        }
        HashMap<Integer , String> symbols = Symbol.getSymbols();

        Optional<Integer> result = symbols.entrySet().stream().filter(entry -> symbolName.equals(entry.getValue()))
                .map(Map.Entry::getKey).findFirst();
        return result.orElse(-1);

    }

}
