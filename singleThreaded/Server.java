package singleThreaded;





import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

// single threaded web server

public class Server {
    public void run()  {
        int port = 1236;
        try {
            ServerSocket socket = new ServerSocket(port);
            socket.setSoTimeout(10000);
            while(true) {
                try {
                    System.out.println("Server is listening on port " + port);
                    Socket acceptedConnections = socket.accept();
                    System.out.println("connection accepted from client" + acceptedConnections.getRemoteSocketAddress());
                    PrintWriter toClient = new PrintWriter(acceptedConnections.getOutputStream());
                    BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedConnections.getInputStream()));
                    toClient.println("hello from the server ");
                    toClient.close();
                    fromClient.close();
                    acceptedConnections.close();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Server server = new Server();
        try {
            server.run();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}