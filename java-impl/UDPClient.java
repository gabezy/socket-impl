import java.io.BufferedReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPClient {

    public static final int SEND_PORT = 1234;

    public static void main(String[] args) throws Exception {
        System.out.println("UDP Client is running...");

        BufferedReader brFromUser = new BufferedReader(new java.io.InputStreamReader(System.in));

        // Creates the client's socket
        DatagramSocket clientSocket = new DatagramSocket();

        // Perform a DNS lookup to get the IP address of the server
        InetAddress IPAddress = InetAddress.getByName("localhost");

        byte[] sendData = new byte[1024];
        byte[] receiveData = new byte[1024];

        String sentence = brFromUser.readLine();
        sendData = sentence.getBytes();

        DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, IPAddress, SEND_PORT);

        clientSocket.send(sendPacket);

        DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);

        clientSocket.receive(receivePacket);

        String receivedSentence = new String(receivePacket.getData(), 0, receivePacket.getLength());
        InetAddress IPAddressFromServer = receivePacket.getAddress();
        int serverPort = receivePacket.getPort();

        System.out.printf("Received data: %s from IP: %s - PORT: %s\n", receivedSentence, IPAddressFromServer.getHostAddress(), serverPort);

        clientSocket.close();
    }

}
