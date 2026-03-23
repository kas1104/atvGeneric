package generics.entity;

public class Produto implements Comparable<Produto>{
    private String nome;
    private Double preco;


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }


    @Override
    public int compareTo(Produto produtoLista) {
        return Double.compare(this.preco, produtoLista.preco);
    }
}
