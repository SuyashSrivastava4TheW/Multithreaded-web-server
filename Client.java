import java.io.*;
import java.net.*;

class Client{
    public void run() throws IOException{
        Socket socket = new Socket( "localhost", 8080);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        out.println("Hello Server mc from client");
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String message = in.readLine();
        System.out.println("Received from server: " + message);
        socket.close();
    }
    public static void main(String[] args) {
        System.out.println("Client is running...");
        Client client = new Client();
        try {
            client.run();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}