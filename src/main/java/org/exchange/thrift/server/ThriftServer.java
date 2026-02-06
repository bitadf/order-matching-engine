package org.exchange.thrift.server;

import org.apache.thrift.protocol.TBinaryProtocol;
import org.apache.thrift.server.TServer;
import org.apache.thrift.server.TThreadPoolServer;
import org.apache.thrift.transport.TServerSocket;
import org.apache.thrift.transport.TServerTransport;
import org.exchange.thrift.RequestHandler;
import org.exchange.thrift.generated.MakeRequest;

public class ThriftServer {
    private final int PORT = 9090;
    private static ThriftServer instance = null ;

    public static ThriftServer getInstance(){
        if(instance==null){
            instance = new ThriftServer();
        }
        return instance;
    }

    public void startThriftServer(){

        try{
            MakeRequest.Iface handler = new RequestHandler();
            MakeRequest.Processor<MakeRequest.Iface> processor = new MakeRequest.Processor<>(handler);

            TServerTransport serverTransport = new TServerSocket(PORT);
            TThreadPoolServer.Args serverArgs = new TThreadPoolServer.Args(serverTransport)
                    .processor(processor)
                    .protocolFactory(new TBinaryProtocol.Factory())
                    .minWorkerThreads(4)
                    .maxWorkerThreads(64);
            TServer server = new TThreadPoolServer(serverArgs);

            System.out.println("Thrift server running on port " + PORT);

            server.serve();
        }catch (Exception e){
            System.err.println("Failed to start Thrift server: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
