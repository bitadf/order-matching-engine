package org.exchange.order_result;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

public class ProcessedResults {
    public ConcurrentHashMap<Long , OrderResult> processedResultsHashMap = new ConcurrentHashMap<>();

    private static ProcessedResults instance = null;
    private static final OrderResult PENDING = new OrderResult(null, null, null);
    public static ProcessedResults getInstance() {
        if (instance == null) {
            instance = new ProcessedResults();
        }
        return instance;
    }

    public void claimSequence(Long sequence){
        processedResultsHashMap.put(sequence , PENDING);
    }
    public void setOrderResult(Long sequence , OrderResult orderResult){
        processedResultsHashMap.put(sequence , orderResult);
    }
    public void removeOrderResult(Long sequence ){
        processedResultsHashMap.remove(sequence);
    }
    public OrderResult getAndRemoveOrderResult(Long sequence ){

        OrderResult res = processedResultsHashMap.get(sequence );
        processedResultsHashMap.remove(sequence);
        return res;

    }
    public int getProcessedOrderResultSize( ){
        return processedResultsHashMap.size();
    }
    public Collection<OrderResult> getProcessedOrderResult(){
        return processedResultsHashMap.values();
    }

}
