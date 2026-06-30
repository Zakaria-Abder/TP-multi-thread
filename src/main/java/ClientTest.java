import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ClientTest {

    public static void main(String[] args) {

        try (
                Socket socket = new Socket("localhost", 5000);

                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true);

                Scanner clavier = new Scanner(System.in)
        )

        {

            System.out.println(in.readLine());
            System.out.println(in.readLine());

            while (true) {

                System.out.print("Vous : ");

                String message = clavier.nextLine();

                out.println(message);

                String reponse = in.readLine();

                System.out.println("Serveur : " + reponse);

                if (message.equalsIgnoreCase("bye"))
                    break;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}