package org.exchange.thrift.validation;

import com.google.gson.Gson;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import org.apache.kafka.common.protocol.types.Field;
import org.exchange.core.model.Order;
import org.exchange.core.model.OrderType;
import org.exchange.core.model.Side;
import org.exchange.disruptor.model.EventType;
import org.exchange.disruptor.model.OrderEvent;
import org.exchange.thrift.authentication.PasswordLoader;
import org.exchange.thrift.authentication.PasswordManager;
import org.exchange.thrift.generated.Response;

import java.math.BigDecimal;
import java.util.*;

public class RequestValidator {
    public ErrorMessages errorMessages = new ErrorMessages();
    public ResponseMessages responseMessages = new ResponseMessages();
    public PasswordManager passwordManager = new PasswordManager() ;

    public boolean endpointIsEmpty(String endpoint){
        endpoint = endpoint.trim();
        if(endpoint.isEmpty()){
            return true;
        }
        return false;
    }
    ///client and server
    public boolean endpointExists(String endpoint) {
        try{
            EventType.valueOf(endpoint);
        }catch(IllegalArgumentException e){
            return false;
        }
        return true;
    }
    public boolean dataIsEmpty(String data){
        data = data.trim();
        if(data.isEmpty()){
            return true;
        }
        return false;
    }
    //client and server
    public boolean jsonFormatExists(String data){
        if(data==null || data.isEmpty()){
            return false;
        }
        int start = data.indexOf('{');
        if(start == -1){
            return false;
        }
        String jsonFormatString = data.substring(start);

        try {
            var parsed = JsonParser.parseString(jsonFormatString);
            return parsed.isJsonObject();
        } catch (JsonSyntaxException e) {
            return false;
        }
    }
    ///server
    public OrderValidationResult convertOrder(String data, String endpoint) {
        String jsonFormatString = data.substring(data.indexOf('{')).trim().toLowerCase();

        String errorMessage = "";
        Gson gson = new Gson();

        try {
            Map<String, Object> map = gson.fromJson(
                    JsonParser.parseString(jsonFormatString),
                    new TypeToken<Map<String, Object>>() {}.getType()
            );

            Set<String> keySet = map.keySet();

            if (Objects.equals(endpoint, "CANCEL_ALL_ORDER")) {
                String required = "symbol";

                if (keySet.contains(required)) {
                    // NOTE: your old code had: if (errorMessage.isEmpty()) { return ... } else { errorMessage = missingSymbol }
                    // That "else" can never happen because errorMessage is still empty here.
                    return new OrderValidationResult(
                            true,
                            new OrderEvent(
                                    null,
                                    new Order(
                                            0L,
                                            0L,
                                            Integer.parseInt(map.get("symbol").toString()),
                                            Side.SELL,
                                            OrderType.MARKET,
                                            safeDecimal(""),
                                            safeDecimal("")
                                    ),
                                    EventType.valueOf(endpoint)
                            ),
                            responseMessages.getOrderEventProcessSuccess()
                    );
                } else {
                    errorMessage = errorMessages.getMissingSymbol();
                    return new OrderValidationResult(false, null, errorMessage);
                }
            }

            // Not CANCEL_ALL_ORDER -> validate normal order fields
            Set<String> requiredKeys = new HashSet<>(Arrays.asList(
                    "orderid",
                    "userid",
                    "symbol",
                    "side",
                    "type",
                    "price",
                    "quantity"
            ));

            for (String key : requiredKeys) {
                if (!keySet.contains(key)) {
                    errorMessage = errorMessage.isEmpty()
                            ? errorMessages.getOrderMissingFieldErrors(key)
                            : errorMessage + "/" + errorMessages.getOrderMissingFieldErrors(key);
                }
            }

            if (!errorMessage.isEmpty()) {
                return new OrderValidationResult(false, null, errorMessage);
            }

            return new OrderValidationResult(
                    true,
                    new OrderEvent(
                            null,
                            new Order(
                                    Long.parseLong(map.get("orderid").toString()),
                                    Long.parseLong(map.get("userid").toString()),
                                    Integer.parseInt(map.get("symbol").toString()),
                                    Side.valueOf(map.get("side").toString().toUpperCase()),
                                    OrderType.valueOf(map.get("type").toString().toUpperCase()),
                                    safeDecimal(map.get("price").toString()),
                                    safeDecimal(map.get("quantity").toString())
                            ),
                            EventType.valueOf(endpoint)
                    ),
                    responseMessages.getOrderEventProcessSuccess()
            );

        } catch (JsonSyntaxException e) {
            errorMessage = errorMessage + errorMessages.getUnexpectedError();
            return new OrderValidationResult(false, null, errorMessage);
        } catch (Exception e) {
            // optional but recommended so you always return something
            errorMessage = errorMessage + errorMessages.getUnexpectedError();
            return new OrderValidationResult(false, null, errorMessage);
        }
    }

    public static BigDecimal safeDecimal(String s) {
        if (s == null || s.isBlank()) {
            return BigDecimal.ZERO;
        }
        return new BigDecimal(s);
    }
    public boolean processAdminAuthentication(String data){
        String jsonFormatString = data.substring(data.indexOf('{')).trim().toLowerCase();

        Gson gson = new Gson();

        try{
         Map<String,Object> map = gson.fromJson(JsonParser.parseString(jsonFormatString),new TypeToken<Map<String,Object>>(){}.getType());

         if(!map.containsKey("username"))return false;
         if(!map.containsKey("password"))return false;

         boolean res = passwordManager.isAdmin(map.get("username").toString(),map.get("password").toString());

         return res;
        }catch (JsonSyntaxException e){
            throw  new RuntimeException("JsonSyntaxException in processAdminAuthentication");
        }
    }

    public Response validateEndpointAndDataField(String data , String endpoint){
        if(endpointIsEmpty(endpoint)){
            return new Response("400" ,errorMessages.getMissingEndpoint());
        }
        if(!endpointExists(endpoint)){
            return new Response("400" ,errorMessages.getInvalidEndPoint());
        }
        if(dataIsEmpty(data)){
            return new Response("400" ,errorMessages.getMissingData());
        }
        if(!jsonFormatExists(data)){
            return new Response("400" ,errorMessages.getInvalidData());
        }
        return new Response("" , "");

    }



}
