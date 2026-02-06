package org.exchange.thrift.validation;

public class ErrorMessages {
    public String missingRequest = "Missing request";
    public String missingEndpoint = "Missing Endpoint";
    public String missingData = "Missing Data";
    public String invalidEndPoint = "Invalid Endpoint";
    public String invalidData = "Invalid Data Format";

    public String missingAdminUserName = "Missing Admin Username";
    public String missingAdminPassword = "Missing Admin Password";
    public String invalidAdminUserNamePassword = "Authentication Invalid Admin Username or Password ";

    public String missingOrderId = "Missing Order ID";
    public String missingUserId = "Missing User ID";
    public String missingSymbol = "Missing Symbol";
    public String missingOrderType = "Missing Order Type";
    public String missingOrderSide = "Missing Order Side";
    public String missingOrderPrice = "Missing Order Price";
    public String missingOrderQuantity = "Missing Order Quantity";

    public String unexpectedError = "Unexpected error";

    public String getMissingAdminUserName() {
        return missingAdminUserName;
    }
    public String getMissingAdminPassword() {
        return missingAdminPassword;
    }
    public String getInvalidAdminUserNamePassword() {
        return  invalidAdminUserNamePassword;
    }
    public String getMissingRequest(){
        return missingRequest ;
    }
    public String getUnexpectedError(){
        return unexpectedError;
    }
    public String getInvalidEndPoint(){
        return invalidEndPoint;
    }
    public String getInvalidData(){
        return invalidData;
    }
    public String getMissingEndpoint() {
        return missingEndpoint;
    }
    public String getMissingData() {
        return missingData;
    }
    public String getMissingOrderId() {
        return missingOrderId;
    }
    public String getMissingUserId() {
        return missingUserId;
    }
    public String getMissingSymbol() {
        return missingSymbol;
    }
    public String getMissingOrderType() {
        return missingOrderType;
    }
    public String getMissingOrderSide() {
        return missingOrderSide;
    }
    public String getMissingOrderPrice() {
        return missingOrderPrice;
    }
    public String getMissingOrderQuantity() {
        return missingOrderQuantity;
    }

    public String getOrderMissingFieldErrors(String missingField){
        return switch (missingField){
            case "orderid" -> missingOrderId;
            case "userid" -> missingUserId;
            case "symbol" -> missingSymbol;
            case "side"  -> missingOrderSide;
            case "type" -> missingOrderType;
            case "price" -> missingOrderPrice;
            case "quantity" -> missingOrderQuantity;
            default -> "";
        };
    }



}
