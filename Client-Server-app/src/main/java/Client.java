import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {

    private static final String SERVER_HOST = "localhost";

    private static final int SERVER_PORT = Ports.PORT;

    public static void main(String[] args) {
        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT)) {
            System.out.println("Клиент подключен к серверу " + SERVER_HOST + ":" + SERVER_PORT);

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String messageToSend = "Гость";
            out.println(messageToSend);
            System.out.println("Отправлено: " + messageToSend);

            String serverResponse = in.readLine();
            System.out.println("Получено от сервера: " + serverResponse);

            out.close();
            in.close();

        } catch (IOException e) {
            System.err.println("Ошибка клиента: " + e.getMessage());
        }
    }
}