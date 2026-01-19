import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPServer {

    private static final int PORT = 1234;

    public static void main(String[] args) throws Exception {
        System.out.println("UDP Server is running...");

        DatagramSocket serverSocket = new DatagramSocket(PORT);

        byte[] receiveData = new byte[1024];
        byte[] sendData = new byte[1024];

        while (true) {
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            serverSocket.receive(receivePacket);

            String sentence = new String(receivePacket.getData(), 0, receivePacket.getLength());

            InetAddress IPAddress = receivePacket.getAddress();
            int clientPort = receivePacket.getPort();

            System.out.printf("Received data: %s from IP: %s - PORT: %s\n", sentence, IPAddress.getHostAddress(), clientPort);

            String capitalizedSentence = sentence.toUpperCase();

            sendData = capitalizedSentence.getBytes();

            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, IPAddress, clientPort);
            serverSocket.send(sendPacket);
        }
    }

}
