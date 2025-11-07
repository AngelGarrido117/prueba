/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

/**
 *
 * @author garri
 */
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class servidor {
    public static void main(String[] args) {
        int puerto = 5000;
        System.out.println("=== Servidor Iniciado ===");

        try (ServerSocket serverSocket = new ServerSocket(puerto)) {
            System.out.println("Esperando conexión en el puerto " + puerto + "...");
            Socket socket = serverSocket.accept();
            System.out.println("Cliente conectado desde: " + socket.getInetAddress());

            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in);

            // Hilo para recibir mensajes
            Thread recibir = new Thread(() -> {
                try {
                    String mensaje;
                    while ((mensaje = entrada.readLine()) != null) {
                        System.out.println("Cliente: " + mensaje);
                    }
                } catch (IOException e) {
                    System.out.println("Conexión finalizada por el cliente.");
                }
            });
            recibir.start();

            // Enviar mensajes
            while (true) {
                String texto = scanner.nextLine();
                salida.println(texto);
                if (texto.equalsIgnoreCase("salir")) break;
            }

            socket.close();
            System.out.println("Servidor cerrado.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}