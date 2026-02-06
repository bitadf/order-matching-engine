namespace java thrift

struct Request{
    1 : string endPoint ,
    2 : string data
}
exception OnError {
    1 : string errorCode ,
    2 : string message ,
}
struct Response {
    1:string responseCode ,
    2:string message
}

service MakeRequest{
    Response makeRequest(1 : Request request) throws (1: OnError error),
    Response ping() throws (1:OnError error)
}
