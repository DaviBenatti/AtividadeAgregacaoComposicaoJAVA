/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividadeagregacaocomposicao;

/**
 *
 * @author davil
 */
public class Console {
    
    // Atributos
    private String nome;
    private int anoLancamento;
    
    // Composição
    private Fabricante fabricante;
    
    // Métodos
    public void dadosConsole(){
        System.out.println("\n=== DADOS DO CONSOLE ===");
        System.out.println("Nome do console: " + getNome());
        System.out.println("Ano de lançamento do console: " + getAnoLancamento());
        System.out.println("Fabricante do console: " + fabricante.getNome());
    }
    
    // Contrutores
    public Console(){
    }
    
    public Console(String nome, int anoLancamento, String nomeFabricante) {
        this.nome = nome;
        this.anoLancamento = anoLancamento;
        this.fabricante = new Fabricante(nomeFabricante);
    }
    
    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public Fabricante getFabricante() {
        return fabricante;
    }

    public void setFabricante(Fabricante fabricante) {
        this.fabricante = fabricante;
    }
}
