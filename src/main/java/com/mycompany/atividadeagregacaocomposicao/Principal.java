/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividadeagregacaocomposicao;
// Biblioteca do sistema
import java.util.Scanner;

/**
 *
 * @author davil
 */
public class Principal {

    public static void main(String[] args) {
        
        // Criando o Scanner para ler o teclado
        Scanner leitor = new Scanner(System.in);
        
        System.out.println("=== CADASTRANDO O FABRICANTE E O CONSOLE ===");
        System.out.println("Digite o nome do fabricante: ");
        String nomeFabricante = leitor.nextLine();
        
        System.out.println("Digite o nome do console: ");
        String nomeConsole = leitor.nextLine();
        
        int anoConsole = 0;
        while (true) {            
            System.out.println("Digite o ano de lançamento: ");
            String textoAnoConsole = leitor.nextLine();
            
            try {
                anoConsole = Integer.parseInt(textoAnoConsole);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, digite um ano válido contendo apenas números.");
            }
        }
        
        Console console = new Console(nomeConsole, anoConsole, nomeFabricante);
        
        System.out.println("\n=== CADASTRANDO O JOGO ===");
        System.out.println("Digite o nome do jogo: ");
        String nomeJogo = leitor.nextLine();
        
        int qtdJogadores = 0;
        while (true) {            
            System.out.println("Quantos jogadores?: ");
            String textoQtdJogadores = leitor.nextLine();
            
            try {
                qtdJogadores = Integer.parseInt(textoQtdJogadores);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, digite uma quantidade válida contendo apenas números.");
            }
        }
        
        boolean isOnline = false;
        while (true) {
            System.out.println("É online? (true para 'sim', false para 'não'): ");
            String textoIsOnline = leitor.nextLine().trim().toLowerCase();
            
            if (textoIsOnline.equals("sim")) {
                isOnline = true;
                break;
            } else if (textoIsOnline.equals("nao") || textoIsOnline.equals("não")) {
                isOnline = false;
                break;
            } else {
                System.out.println("Erro: Por favor, responda apenas com 'sim' ou 'nao'.");
            }
        }
        
        Jogo jogo = new Jogo(nomeJogo);
        jogo.setQtdJogadores(qtdJogadores);
        jogo.setOnline(isOnline);

        // Agregação
        jogo.setConsole(console);
        
        // Exibindo os dados do jogo
        jogo.dadosJogo();
        
        // Exibindo os dados do console
        console.dadosConsole();
        
        // Fechando o leitor
        leitor.close();
    }
}