package org.exchange.order_result;

import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

public class JournaledResults {
    public ConcurrentHashMap<Long , OrderResult> journaledResults = new ConcurrentHashMap<>();
    private static JournaledResults instance = null;
    public static JournaledResults getInstance(){
        if(instance==null){
            instance = new JournaledResults();
        }
        return instance;
    }

    public void setOrderResult(Long sequence , OrderResult orderResult){
        journaledResults.put(sequence , orderResult);
    }
    public void removeOrderResult(Long sequence ){
        journaledResults.remove(sequence);
    }
    public int getJournaledResultSize(){
        return journaledResults.size();
    }
    public Collection<OrderResult> getJournalOrderResult(){
        return journaledResults.values();
    }
}
