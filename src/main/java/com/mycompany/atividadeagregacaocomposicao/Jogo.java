/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividadeagregacaocomposicao;

/**
 *
 * @author davil
 */
public class Jogo {
    
    // Atributos
    private String nome;
    private int qtdJogadores;
    private boolean online;
    // Agregação
    private Console console;
    
    // Métodos
    public void dadosJogo(){
        System.out.println("\n=== DADOS DO JOGO ===");
        System.out.println("Nome do jogo: " + getNome());
        System.out.println("Quantidade de jogadores: " + getQtdJogadores());
        if (isOnline() == true) {
            System.out.println("É online: Sim");
        } else {
            System.out.println("É online: Não");
        }
        System.out.println("Console atrelado a este jogo: " + getConsole().getNome());
    }
    
    // Contrutores
    public Jogo(){
    }

    public Jogo(String nome) {
        this.nome = nome;
    }
    
    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQtdJogadores() {
        return qtdJogadores;
    }

    public void setQtdJogadores(int qtdJogadores) {
        this.qtdJogadores = qtdJogadores;
    }

    public boolean isOnline() {
        return online;
    }

    public void setOnline(boolean online) {
        this.online = online;
    }

    public Console getConsole() {
        return console;
    }

    public void setConsole(Console console) {
        this.console = console;
    }
}
