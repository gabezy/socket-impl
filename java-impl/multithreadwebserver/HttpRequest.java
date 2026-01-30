package multithreadwebserver;

import java.io.*;
import java.net.Socket;
import java.util.Random;
import java.util.StringTokenizer;

public class HttpRequest implements Runnable {

    private static final String CRLF = "\r\n";
    private static final String BASE_PATH = "./java-impl/multithreadwebserver";

    private final Socket socket;

    // Receive the client's socket (connection)
    public HttpRequest(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            processRequest();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void processRequest() throws Exception {
        // Get a reference to the socket's input and output streams.
        InputStream in = socket.getInputStream();
        DataOutputStream os = new DataOutputStream(socket.getOutputStream());

        // Set up input stream filters.
        BufferedReader br = new BufferedReader(new InputStreamReader(in));

        // Get the request line of the HTTP request message.
        String requestLine = br.readLine();

        if (requestLine == null) {
            closeSocket(os, br);
            return;
        }

        StringTokenizer tokens = new StringTokenizer(requestLine);
        // Ignore the Method (GET) and the Request URI.
        tokens.nextToken();
        String fileName = BASE_PATH + tokens.nextToken();

        FileInputStream fis = null;
        boolean fileExists = true;

        try {
            fis = new FileInputStream(fileName);
        } catch (Exception e) {
            fileExists = false;
        }


        String statusLine = null;
        String contentTypeLine = null;
        String body = null;

        if (fileExists) {
            statusLine = "HTTP/1.1 200 OK";
            contentTypeLine = "Content-Type: " + contentType(fileName);
        } else {
            statusLine = "HTTP/1.1 404 NOT FOUND";
            contentTypeLine = "Content-Type: text/html";
            body = "<HTML><HEAD><TITLE>Not Found</TITLE></HEAD><BODY>Not Found</BODY></HTML>";
        }

        delay();

        os.writeBytes(statusLine + CRLF);
        os.writeBytes(contentTypeLine + CRLF);

        // Send a blank line to indicate the end of the header lines.
        os.writeBytes(CRLF);

        if (fileExists) {
            sendBytes(fis, os);
            fis.close();
        } else {
            os.writeBytes(body);
        }

        closeSocket(os, br);
    }

    private void sendBytes(FileInputStream fis, DataOutputStream os) throws Exception {
        // Construct a 1K buffer to hold bytes on their way to the socket.
        byte[] buffer = new byte[1024];
        int bytesRead;

        // Copy the requested file into the socket's output stream.
        while ((bytesRead = fis.read(buffer)) != -1) {
            os.write(buffer, 0, bytesRead);
        }
    }

    private String contentType(String fileName) {
        String extension = fileName.substring(fileName.lastIndexOf('.'));
        return switch (extension) {
            case ".htm", ".html" -> "text/html";
            case ".jpg", ".jpeg" -> "image/jpeg";
            case ".gif" -> "image/gif";
            default -> "application/octet-stream";
        };
    }

    private void closeSocket(DataOutputStream os, BufferedReader br) throws Exception {
        os.close();
        br.close();
        socket.close();
    }

    private void delay() throws Exception {
//        Random rand = new Random();
//        boolean delay = rand.nextBoolean();
//
//        System.out.println("add delay " + delay);
//
//        if (delay) {
//            Thread.sleep(10000);
//        }

        Thread.sleep(10000);
    }

}
