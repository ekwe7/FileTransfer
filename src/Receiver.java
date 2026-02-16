//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.io.InputStream;
//import java.net.ServerSocket;
//import java.net.Socket;
//
//public class Receiver {
//    public static void main(String[] args) throws IOException {
//        int port = 5000;
//        try (ServerSocket serverSocket = new ServerSocket(port);
//             Socket socket = serverSocket.accept();
//             InputStream inputStream = socket.getInputStream();
//             FileOutputStream fileOutputStream = new FileOutputStream("Received_file.txt")) {
//
//            receiverData(inputStream, fileOutputStream);
//            System.out.println("File received");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//
//    }
//}
