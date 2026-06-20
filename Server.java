import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
class Server{
    private static void log(String message) {
        System.out.println("[" + new java.util.Date() + "] " + message);
    }
    public void handleclient(Socket socket) throws IOException {
        log("Client connected: " + socket.getInetAddress().getHostAddress());
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String message = in.readLine();
        log("Received from client: " + message);
        String line;
        while(!(line = in.readLine()).isEmpty()){
            log("Header: " + line);
        }
        PrintWriter toClient = new PrintWriter(socket.getOutputStream(), true);
        toClient.println("HTTP/1.1 200 OK");
        toClient.println("Content-Type: text/html");
        toClient.println("");
        toClient.println("<html>");
        toClient.println("<body>");
        toClient.println("<h1>Hello from my Java Server!</h1>");
        toClient.println("<p>Multithreaded server working!</p>");
        toClient.println("</body>");
        toClient.println("</html>");
        socket.close();
    }
    public void run() throws IOException{
        ExecutorService executor = Executors.newFixedThreadPool(10);
        ServerSocket serverSocket = new ServerSocket(8080);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            log("Shutting down server...");
            try {
                serverSocket.close();
                executor.shutdown();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }));
        while (true) {
            Socket socket = serverSocket.accept();
            executor.submit(() -> {
                try {
                    handleclient(socket);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
        }
    }
    public static void main(String[] args) {
        log("Server is running...");
        Server server = new Server();
        try {
            server.run();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}