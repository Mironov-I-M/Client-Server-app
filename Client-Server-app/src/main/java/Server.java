import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    private static final int PORT = Ports.PORT;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Сервер запущен на порту " + PORT);

            Socket clientSocket = serverSocket.accept();
            System.out.println("Новое соединение принято от: " + clientSocket.getInetAddress() + ":" + clientSocket.getPort());

            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            String clientMessage = in.readLine();
            System.out.println("Сообщение от клиента (порт " + clientSocket.getPort() + "): " + clientMessage);

            out.println(String.format("Привет, %s! Твой порт: %d", clientMessage, clientSocket.getPort()));

            out.close();
            in.close();
            clientSocket.close();
            System.out.println("Соединение с клиентом закрыто.");

        } catch (IOException e) {
            System.err.println("Ошибка сервера: " + e.getMessage());
        }
    }
}