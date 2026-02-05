import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;
public class Server  {
    public void run() throws IOException {
        int port = 8010;
        ServerSocket serverSocket = new ServerSocket(port);
        serverSocket.setSoTimeout(10000);
        while(true){
            try {
                System.out.println("Server is listening on port " + port);
                Socket server = serverSocket.accept();
                System.out.println("Connection accepted from " + server.getRemoteSocketAddress());
                PrintWriter toClient = new PrintWriter(server.getOutputStream(), true);
                BufferedReader fromClient = new BufferedReader(new InputStreamReader(server.getInputStream()));
                toClient.println("Hello from the server");
                toClient.close();
                fromClient.close();
                server.close();

            }
            catch (IOException e){
                e.printStackTrace();
                break;
            }
        }
    }
    public static void main(String[] args) {
        System.out.println("Server is running...");
        Server server = new Server();
        try{
            server.run();
        }
        catch(Exception e){
            System.out.println(e.getStackTrace());
        }
    }
    //printwrite converts data to stream of bytes and sends to client
    //bufferedreader reads stream of bytes from client and converts to data
}