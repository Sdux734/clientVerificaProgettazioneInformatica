package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws IOException {

        ServerSocket ss = new ServerSocket(3000);   //non verra mai chiuso peché il server deve essere sempre attivo
        Socket socket = ss.accept();

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));    
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);  

        do{
            String line = in.readLine();
            System.out.println(line);

            System.out.println("--menu--");
            System.out.println("1. INIT n (per settare)");
            System.out.println("2. BAL");
            System.out.println("3. DEPOSIT n");
            System.out.println("4. WITHDRAW n");
            System.out.println("5. HISTORY");
            System.out.println("6. RESET");
            System.out.println("7. QUIT");


            //volevo associare tramite uno switch i numeri alle stringhe da inviare per le varie casistiche

            

        }while(true);
        



    }
}