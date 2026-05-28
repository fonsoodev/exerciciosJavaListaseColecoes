package exercicios.CompararClasseTitulo;

public class Titulo implements Comparable<Titulo>{
    private String nome;
    private int anoLancamento;

    public Titulo(String nome,int anoLancamento) {
        this.nome = nome;
        this.anoLancamento = anoLancamento;
    }

    public String getNome(){
        return nome;
    }
    public int getAnoLancamento(){
        return anoLancamento;
    }

    @Override
    public int compareTo(Titulo nome) {
        return this.getNome().compareTo(nome.getNome());
    }

    @Override
    public String toString() {
        return "Nome: " + nome + "(" + anoLancamento + ")";
    }
}
