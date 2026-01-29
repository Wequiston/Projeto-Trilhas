package br.com.projeto.main;

import br.com.projeto.model.*;
import br.com.projeto.persistence.Database;
import br.com.projeto.adapter.*;
import java.time.LocalDate;

public class Principal {
    public static void main(String[] args) {
        // 1. TESTANDO O ADAPTER
        System.out.println("1. Iniciando carga de dados...");
        CarregadorDados carregador = new JsonAdapter(new LeitorJson());
        carregador.carregar();

        // 2. TESTANDO O SINGLETON
        Database db = Database.getInstance();
        
        // Criando objetos
        Usuario user1 = new Usuario("João", "123", "Rua A", LocalDate.of(1990, 5, 10));
        Trilha trilha1 = new Trilha("Caminho das Águas");
        
        db.salvarUsuario(user1);
        db.salvarTrilha(trilha1);

        // 3. TESTANDO O OBSERVER
        System.out.println("\n2. Testando Notificações (Observer)...");
        // Quando o usuário favorita a trilha, ele vira um "observador" dela
        user1.adicionarFavorita(trilha1);
        
        // Se adicionarmos um ponto na trilha, o usuário será avisado automaticamente!
        trilha1.adicionarPonto(new Ponto(10, 20));
    }
}