/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 *
 * @author bv3032299
 */
public class Servidor {
    public static void main(String[] args) {
        try {
            ServerSocket ssServer = new ServerSocket(8189);
            
            System.out.println("Aguardando conexao...");
            //Aguardar a conexao de um cliente
            Socket sIncoming = ssServer.accept();
            System.out.println("Chegou alguem");
            
            //Preparar para receber dados do cliente
            InputStream inStream = sIncoming.getInputStream();
            Scanner in = new Scanner(inStream, StandardCharsets.UTF_8);
            
            //Preparar para enviar dados para o cliente
            OutputStream outStream = sIncoming.getOutputStream();
            PrintWriter out = new PrintWriter(outStream, true, StandardCharsets.UTF_8);
            
            //Loop de comunicação
            boolean fim = false;
            
            //enquanto não for fim e tiver uma linha
            //Vou enviar ou receber
            while (!fim && in.hasNextLine()) {
                //Consumir os dados do cliente
                String linha = in.nextLine();
                System.out.println("Cliente: " + linha);
                
                //Fim da comunicação
                if (linha.equalsIgnoreCase("TCHAU")) {
                    fim = true;
                    out.println("Foi bom falar contigo.");
                }
                //Envia uma mensagem para o cliente
                out.println("ok");
            }
            
            //Fechar conexão
            sIncoming.close();
            
        } catch (IOException ex) {
            System.out.println("Não foi possível iniciar o servidor.");
        }
    }
}
