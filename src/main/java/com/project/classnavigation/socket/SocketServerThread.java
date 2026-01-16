package com.project.classnavigation.socket;

import org.springframework.stereotype.Component;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

@Component
public class SocketServerThread extends Thread {

    private ServerSocket serverSocket;
    private boolean running = true;

    @Override
    public void run() {
        try {
            serverSocket = new ServerSocket(9090);
            System.out.println(">>> RAW SOCKET SERVER STARTED ON PORT 9090 (Waiting for Admin connections...)");

            while (running) {
                Socket clientSocket = serverSocket.accept();
                new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleClient(Socket socket) {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
        ) {
            out.println("WELCOME TO THE ADMIN CONSOLE");
            out.println("Type 'STATUS' to check server health or 'EXIT' to disconnect.");

            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                System.out.println("Socket Command Received: " + inputLine);

                if ("EXIT".equalsIgnoreCase(inputLine)) {
                    out.println("Goodbye!");
                    break;
                } else if ("STATUS".equalsIgnoreCase(inputLine)) {
                    out.println("Server Status: RUNNING. Database: CONNECTED.");
                } else {
                    out.println("Unknown command: " + inputLine);
                }
            }
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}