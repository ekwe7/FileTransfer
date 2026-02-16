import java.io.*;
import java.net.*;

public class FileReceiver {
    private static final int PORT = 5000;
    private static final String SAVE_DIRECTORY = "received_files";

    public static void main(String[] args) {

        File directory = new File(SAVE_DIRECTORY);
        if (!directory.exists()) {
            directory.mkdir();
        }

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("File Receiver listening on port " + PORT);
            System.out.println("Files will be saved to: " + SAVE_DIRECTORY);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket.getInetAddress());

                // Handle client in a separate thread
                new Thread(new ClientHandler(clientSocket, SAVE_DIRECTORY)).start();
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

class ClientHandler implements Runnable {
    private Socket socket;
    private String saveDirectory;

    public ClientHandler(Socket socket, String saveDirectory) {
        this.socket = socket;
        this.saveDirectory = saveDirectory;
    }

    @Override
    public void run() {
        try (InputStream inputStream = socket.getInputStream();
             DataInputStream dataInputStream = new DataInputStream(inputStream)) {

            // Receive filename length and filename
            int filenameLength = dataInputStream.readInt();
            byte[] filenameBytes = new byte[filenameLength];
            dataInputStream.readFully(filenameBytes);
            String filename = new String(filenameBytes);

            // Receive file size
            long fileSize = dataInputStream.readLong();

            // Create file path
            String filePath = saveDirectory + File.separator + filename;
            File file = new File(filePath);

            System.out.println("Receiving file: " + filename + " (" + fileSize + " bytes)");

            // Write file to disk
            try (FileOutputStream fos = new FileOutputStream(file)) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                long totalBytesRead = 0;

                while (totalBytesRead < fileSize && (bytesRead = dataInputStream.read(buffer, 0,
                        (int) Math.min(buffer.length, fileSize - totalBytesRead))) != -1) {
                    fos.write(buffer, 0, bytesRead);
                    totalBytesRead += bytesRead;
                }
            }

            System.out.println("File received successfully: " + filename);

        } catch (IOException e) {
            System.err.println("Error receiving file: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                System.err.println("Error closing socket: " + e.getMessage());
            }
        }
    }
}
