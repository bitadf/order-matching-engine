package org.exchange.thrift;

import org.apache.thrift.TException;
import org.exchange.disruptor.DisruptorConfig;
import org.exchange.thrift.generated.MakeRequest;
import org.exchange.thrift.generated.OnError;
import org.exchange.thrift.generated.Request;
import org.exchange.thrift.generated.Response;
import org.exchange.thrift.validation.ErrorMessages;
import org.exchange.thrift.validation.OrderValidationResult;
import org.exchange.thrift.validation.RequestValidator;
import org.exchange.thrift.validation.ResponseMessages;

public class RequestHandler implements MakeRequest.Iface{

    RequestValidator  requestValidator = new RequestValidator();
    ErrorMessages errorMessages = new ErrorMessages();
    ResponseMessages responseMessages = new ResponseMessages();
    @Override
    public Response makeRequest(Request request) throws OnError, TException {
        if (request == null) {
            throw new OnError("400", errorMessages.getMissingRequest());
        }
        DisruptorConfig disruptorConfig = DisruptorConfig.getInstance();
        String endpoint = request.getEndPoint().trim() ;
        String data = request.getData() ;


        Response basicFieldValidation = requestValidator.validateEndpointAndDataField(data , endpoint);
        if(!basicFieldValidation.getResponseCode().isEmpty())return basicFieldValidation;

        switch (endpoint){
            case "PLACE_ORDER" , "CANCEL_ORDER"  , "CANCEL_ALL_ORDER":{
                OrderValidationResult res = requestValidator.convertOrder(data ,endpoint);
                if(!res.isValid())return new Response("400" ,res.getMessage());
                disruptorConfig.publishEvent(res.getOrderEvent());
                return new Response("200" ,responseMessages.getOrderEventProcessSuccess());

            }
            case "ADMIN_LOGIN" : {
                if(requestValidator.processAdminAuthentication(data)){
                    return new Response("200" , responseMessages.getSuccessfulAdminAuthentication());
                }else{
                    return new Response("401" , errorMessages.getInvalidAdminUserNamePassword());
                }
            }
            default:{
                return new Response("400" ,errorMessages.getInvalidEndPoint());
            }
        }

    }
    @Override
    public Response ping() throws OnError, TException {
        return new Response().setResponseCode("200").setMessage("pong");
    }
}
