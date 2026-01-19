import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class TCPClient {

    public static void main(String[] args) throws Exception {
        String sentence;
        String modifiedSentence;

        BufferedReader brFromUser = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));

        // is it when make the three-way handshake?
        Socket clientSocket = new Socket("localhost", 6789);

//        DataOutputStream outToServer = new DataOutputStream(clientSocket.getOutputStream());
        BufferedWriter outToServer = new BufferedWriter(new OutputStreamWriter(clientSocket.getOutputStream(), StandardCharsets.UTF_8));
        BufferedReader inFromServer = new BufferedReader(new InputStreamReader(clientSocket.getInputStream(), StandardCharsets.UTF_8));

        sentence = brFromUser.readLine();
        // put a carriage return at the end of the sentence because many TCP servers expect it on the end of the message
        outToServer.write(sentence + "\n");
        outToServer.flush();

        modifiedSentence = inFromServer.readLine();

        System.out.println("Server says: " + modifiedSentence);

        clientSocket.close();
    }

}
