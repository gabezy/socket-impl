package multithreadwebserver;

import java.net.ServerSocket;

public class WebServer {

    private static final int PORT = 8080;
    private static int REQUEST_COUNTER  = 0;

    public static void main(String[] args) throws Exception {
        try (ServerSocket welcomeSocket = new ServerSocket(PORT)) {
            System.out.println("Server is running on port " + PORT);

            while (true) {
                // Accept the client connection and create a new socket dedicated to the client
                var connectionSocket = welcomeSocket.accept();
                REQUEST_COUNTER++;

                System.out.println("Request #" + REQUEST_COUNTER + " received from client");

                // Create a new HttpRequest object to handle the client request
                HttpRequest request = new HttpRequest(connectionSocket);

                // Create a new thread to process the request
                Thread thread = new Thread(request);

                // Start the thread
                thread.start();
            }

        }

    }

}
