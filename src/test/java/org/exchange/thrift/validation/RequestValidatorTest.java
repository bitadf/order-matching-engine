package org.exchange.thrift.validation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RequestValidatorTest {
    public RequestValidator requestValidator = new RequestValidator();
    public ErrorMessages errorMessages = new ErrorMessages();
    public ResponseMessages responseMessages = new ResponseMessages();
    @Test
    void rightFormatJsonRequest1(){
        String data = "data :" +
                " {\"orderId\" : \"0\" " +
                ",\"userId\" : \"0\" " +
                ",\"symbol\" : \"0\" " +
                ",\"side\" : \"BUY\" " +
                ",\"type\" : \"LIMIT\" ," +
                "\"price\" : \"10.0001\"," +
                "\"quantity\" : \"20.0001\"" +
                "}";
        assertTrue(requestValidator.jsonFormatExists(data));
    }

    @Test
    void rightFormatOrderRequest1(){
        String endpoint = "PLACE_ORDER";
        String data = "data :" +
                " {\"orderId\" : \"0\" " +
                ",\"userId\" : \"0\" " +
                ",\"symbol\" : \"0\" " +
                ",\"side\" : \"BUY\" " +
                ",\"type\" : \"LIMIT\" ," +
                "\"price\" : \"10.0001\"," +
                "\"quantity\" : \"20.0001\"" +
                "}";

        OrderValidationResult res = requestValidator.convertOrder(data , endpoint);

        assertTrue(res.isValid());
    }
    @Test
    void wrongFormatOrderRequestMissingOrderId(){
        String endpoint = "PLACE_ORDER";
        String data = "data :{" +
                "\"userId\" : \"0\" " +
                ",\"symbol\" : \"0\" " +
                ",\"side\" : \"BUY\" " +
                ",\"type\" : \"LIMIT\" ," +
                "\"price\" : \"10.0001\"," +
                "\"quantity\" : \"20.0001\"" +
                "}";

        OrderValidationResult res = requestValidator.convertOrder(data , endpoint);
        assertEquals( errorMessages.getMissingOrderId(), res.getMessage());
        assertFalse(res.isValid());
    }
    @Test
    void wrongFormatOrderRequestMissingOrderIdAndSymbol(){
        String endpoint = "PLACE_ORDER";
        String data = "data :{" +
                "\"userId\" : \"0\" " +
                ",\"side\" : \"BUY\" " +
                ",\"type\" : \"LIMIT\" ," +
                "\"price\" : \"10.0001\"," +
                "\"quantity\" : \"20.0001\"" +
                "}";

        OrderValidationResult res = requestValidator.convertOrder(data , endpoint);
        String expectedError = errorMessages.getMissingSymbol() + "/"+errorMessages.getMissingOrderId();
        assertEquals( expectedError  , res.getMessage());
        assertFalse(res.isValid());
    }
}