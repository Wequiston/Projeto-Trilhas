package br.com.projeto.persistence;

// Precisamos importar as classes do pacote model para usá-las aqui
import br.com.projeto.model.Usuario;
import br.com.projeto.model.Trilha;
import java.util.ArrayList;
import java.util.List;

public class Database {
    
    // 1. Atributo estático que guardará a ÚNICA instância da classe
    private static Database instancia;

    // Listas para armazenar nossos dados em memória
    private List<Usuario> usuarios;
    private List<Trilha> trilhas;

    // 2. CONSTRUTOR PRIVADO: Isso impede que alguém faça "new Database()" em outro lugar
    private Database() {
        this.usuarios = new ArrayList<>();
        this.trilhas = new ArrayList<>();
    }

    // 3. MÉTODO GLOBAL DE ACESSO: É por aqui que o resto do projeto chegará aos dados
    public static synchronized Database getInstance() {
        // Se a instância ainda não existe (primeira vez), nós a criamos
        if (instancia == null) {
            instancia = new Database();
        }
        // Retorna a instância que já existe
        return instancia;
    }

    // Métodos para manipular as listas
    public void salvarUsuario(Usuario u) {
        this.usuarios.add(u);
    }

    public void salvarTrilha(Trilha t) {
        this.trilhas.add(t);
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public List<Trilha> getTrilhas() {
        return trilhas;
    }
}