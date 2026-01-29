package br.com.projeto.adapter;

public class JsonAdapter implements CarregadorDados {
    private LeitorJson leitorJson;

    public JsonAdapter(LeitorJson leitorJson) {
        this.leitorJson = leitorJson;
    }

    @Override
    public void carregar() {
        // Quando o sistema pede "carregar()", o adaptador traduz para o método do JSON
        leitorJson.lerEConverterJson();
    }
}