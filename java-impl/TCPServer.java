import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class TCPServer {

    private static final int PORT = 6789;

    public static void main(String[] args) throws Exception {
        String clientSentence;
        String capitalizedSentence;

        try (ServerSocket welcomeSocket = new ServerSocket(PORT)) {
            //process the data
            while (true) {
                // Accept the client connection and create a new socket dedicated to the client
                Socket connectionSocket = welcomeSocket.accept();

                BufferedReader inFromClient = new BufferedReader(new InputStreamReader(connectionSocket.getInputStream(), StandardCharsets.UTF_8));
                BufferedWriter outToClient = new BufferedWriter(new OutputStreamWriter(connectionSocket.getOutputStream(), StandardCharsets.UTF_8));

//            DataOutputStream outToClient = new DataOutputStream(connectionSocket.getOutputStream());

                clientSentence = inFromClient.readLine();

                capitalizedSentence = clientSentence.toUpperCase() + "\n";

                outToClient.write(capitalizedSentence);
                outToClient.flush();

                // Close the TCP connection
                connectionSocket.close();
            }
        }
    }

}
