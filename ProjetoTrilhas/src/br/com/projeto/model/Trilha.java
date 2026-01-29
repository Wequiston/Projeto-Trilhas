package br.com.projeto.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Trilha {
    private String nome;
    private ArrayList<Ponto> pontos;
    private LocalDate dataCadastro;
    private LocalDate ultimaAtualizacao;
    
    // Lista de quem quer receber avisos desta trilha
    private List<Observer> observadores = new ArrayList<>();

    public Trilha(String nome) {
        this.nome = nome;
        this.pontos = new ArrayList<>();
        this.dataCadastro = LocalDate.now();
        this.ultimaAtualizacao = LocalDate.now();
    }

    public void registrarObservador(Observer o) {
        observadores.add(o);
    }

    public void adicionarPonto(Ponto ponto) {
        this.pontos.add(ponto);
        this.ultimaAtualizacao = LocalDate.now();
        notificarTodos("Um novo ponto foi adicionado à trilha " + this.nome);
    }

    private void notificarTodos(String mensagem) {
        for (Observer o : observadores) {
            o.atualizar(mensagem);
        }
    }

    @Override
    public String toString() {
        return "Trilha: " + nome;
    }
}