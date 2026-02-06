package org.exchange.thrift.client;

import org.apache.thrift.TException;
import org.apache.thrift.protocol.TBinaryProtocol;
import org.apache.thrift.protocol.TProtocol;
import org.apache.thrift.transport.TSocket;
import org.apache.thrift.transport.TTransport;
import org.apache.thrift.transport.TTransportException;
import org.exchange.thrift.generated.MakeRequest;
import org.exchange.thrift.generated.OnError;
import org.exchange.thrift.generated.Request;
import org.exchange.thrift.generated.Response;

public class ThriftClient {
    private static final String HOST = "localhost";
    private static final int PORT = 9090;

    private TTransport transport;
    private MakeRequest.Client client;

    public ThriftClient() throws TException {
        transport = new TSocket(HOST, PORT);
        transport.open();
        TProtocol protocol = new TBinaryProtocol(transport);
        client = new MakeRequest.Client(protocol);

        Response ping = client.ping();
        if (!"200".equals(ping.getResponseCode())) {
            throw new TTransportException("Server ping failed");
        }
    }

    public boolean clientMakeRequest(Request orderRequest, Request loginRequest) {
        try {
            Response auth = client.makeRequest(loginRequest);
            if (!"200".equals(auth.getResponseCode())) {
                System.err.println("Auth failed: " + auth.getMessage());
                return false;
            }

            Response result = client.makeRequest(orderRequest);
            if ("200".equals(result.getResponseCode())) {
                System.out.println("SUCCESS: " + result.getMessage());
                return true;
            } else {
                System.out.println("FAILED: " + result.getMessage());
                return false;
            }
        } catch (Exception e) {
            System.err.println("Call failed: " + e.getMessage());
            return false;
        }
    }

    public void close(){
        if (transport != null) {
            transport.close();
        }
    }

//    public boolean makeClientRequest(Request newRequest , Request adminLoginRequest){
//        TTransport transport = null;
//        try{
//            transport = new TSocket(HOST, PORT);
//            transport.open();
//
//            TProtocol protocol = new TBinaryProtocol(transport);
//            MakeRequest.Client client = new MakeRequest.Client(protocol);
//            System.out.println("Ping...");
//            Response pingResponse = client.ping();
//
//            if(!pingResponse.getResponseCode().equals("200"))return false;
//            Response authRes = client.makeRequest(adminLoginRequest);
//            if(!authRes.getResponseCode().equals("200"))return false;
//
//            Response res = client.makeRequest(newRequest);
//            if (res.getResponseCode().equals("200")) {
//                System.out.println("SUCCESS: " + res.getMessage());
//                return true;
//            } else {
//                System.out.println("REJECTED: " + res.getMessage());
//                return false ;
//            }
//
//
//        }catch (TTransportException e) {
//            System.err.println("Cannot connect to server: " + e.getMessage());
//            return false;
//        } catch (OnError e) {
//            System.err.println("Server rejected request → " + e.getErrorCode() + ": " + e.getMessage());
//            return false;
//        } catch (TException e) {
//            System.err.println("Thrift communication error: " + e.getMessage());
//            return false ;
//        } finally {
//            if (transport != null) {
//                transport.close();
//            }
//        }
//
//    }



//
//    public static void main(String[] args) throws Exception{
//        TTransport transport = null;
//        try{
//            transport = new TSocket(HOST, PORT);
//            transport.open();
//
//            TProtocol protocol = new TBinaryProtocol(transport);
//            MakeRequest.Client client = new MakeRequest.Client(protocol);
//
//            System.out.println("Ping...");
//            Response pingResponse = client.ping();
//            System.out.println(pingResponse.getResponseCode());
//
//            if(!pingResponse.getResponseCode().equals("200"))return;
//
//            String authData =  "data :" +
//                    " {\"username\" : \"bitbit\" " +
//                    ",\"password\" : \"123456\" " +
//                    "}";
//            Request authRequest = new Request("ADMIN_LOGIN" , authData);
//            Response authRes = client.makeRequest(authRequest);
//            if(!authRes.getResponseCode().equals("200")){
//                System.out.println(authRes.getMessage());
//                return;
//            }
//            String endpoint = "PLACE_ORDER";
//            String data = "data :" +
//                    " {\"orderId\" : \"0\" " +
//                    ",\"userId\" : \"0\" " +
//                    ",\"symbol\" : \"0\" " +
//                    ",\"side\" : \"BUY\" " +
//                    ",\"type\" : \"LIMIT\" ," +
//                    "\"price\" : \"10.0001\"," +
//                    "\"quantity\" : \"20.0001\"" +
//                    "}";
//            Request request = new Request(endpoint , data);
//
//            Response res = client.makeRequest(request);
//            if (res.getResponseCode().equals("200")) {
//                System.out.println("SUCCESS: " + res.getMessage());
//            } else {
//                System.out.println("REJECTED: " + res.getMessage());
//            }
//
//
//        }catch (TTransportException e) {
//            System.err.println("Cannot connect to server: " + e.getMessage());
//        } catch (OnError e) {
//            System.err.println("Server rejected request → " + e.getErrorCode() + ": " + e.getMessage());
//        } catch (TException e) {
//            System.err.println("Thrift communication error: " + e.getMessage());
//        } finally {
//            if (transport != null) {
//                transport.close();
//            }
//        }
//
//    }
}
