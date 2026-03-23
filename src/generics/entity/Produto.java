package generics.entity;

import java.util.ArrayList;
import java.util.List;

//Classe entidade Produto que implementa a interface de comparação para utilizar as ferramenta da interface
public class Produto implements Comparable<Produto>{

    //Atributos da classe Produto
    private String nome;
    private Double preco;
    //List utilizado para guardar os valores digitados pelo usuário e é static para não sobre escrever nenhum valor por outro
    private static List<Produto> listaProdutos = new ArrayList<>();

    //Metodos Getters e Setters do Nome
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    //Metodos Getters e Setters do Preço
    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    //Metodos Getters e Setters da List produtos
    public List<Produto> getListaProdutos() {
        return listaProdutos;
    }

    public void setListaProdutos(Produto ProdutosUsuario) {
        listaProdutos.add(ProdutosUsuario);
    }

    //Método ToString para exibir o nome dos valores dos atributos e não o seu endereço de memoria
    @Override
    public String toString() {
        return "Nome='" + nome + '\'' +
                ", preco=" + preco ;
    }

    //Metodo Compare que irá realizar a organização ditada pelo Cliente
    @Override
    public int compareTo(Produto produtoLista) {

        //Parametro que retorna a organização de forma crescente
        return Double.compare(this.preco, produtoLista.preco);
    }
}
