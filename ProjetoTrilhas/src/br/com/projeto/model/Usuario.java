package br.com.projeto.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Usuario implements Observer {
    private String nome;
    private String senha;
    private String endereco;
    private LocalDate dataNascimento;
    private ArrayList<Trilha> trilhasFavoritas;

    public Usuario(String nome, String senha, String endereco, LocalDate dataNascimento) {
        this.nome = nome;
        this.senha = senha;
        this.endereco = endereco;
        this.dataNascimento = dataNascimento;
        this.trilhasFavoritas = new ArrayList<>();
    }

    // Método que o Observer exige
    @Override
    public void atualizar(String mensagem) {
        System.out.println("NOTIFICAÇÃO PARA " + this.nome + ": " + mensagem);
    }

    public void adicionarFavorita(Trilha trilha) {
        this.trilhasFavoritas.add(trilha);
        // Quando ele favorita, ele passa a observar a trilha
        trilha.registrarObservador(this);
    }
    
    // Getters e Setters (pode gerar pelo Eclipse: Source > Generate Getters/Setters)
}