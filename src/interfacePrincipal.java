import generics.entity.ListaUtil;
import generics.entity.Produto;

import java.util.*;

public class interfacePrincipal {
    public static void main(String... args){
        //Objeto da classe Scanner
        Scanner sc = new Scanner(System.in);

        //Objeto instanciado da Classe Produto
        Produto produto1 = new Produto();

        //Meetodo que puxa a função de adicionar um item a lista
        adicionarLista(sc);

        //Metodo que chama a função de exxibir os itens da lista
        exibirLista(produto1);

        //Parametro que fecha o Scanner impedindo vazamento de memoria
        sc.close();
    }

    //Função que exibe os itens dentro da lista produto de forma ordena pelo preço
    public static void exibirLista(Produto produtoExbir){

        //Objeto instanciado da classe ListaUtil
        ListaUtil listaExibir = new ListaUtil();

        //Parametro que chama o metodo de exibir os itens
        listaExibir.ordenaExibir(produtoExbir.getListaProdutos());

    }

    //Função que adiciona os itens a lista
    public static void adicionarLista(Scanner sc){

        //Estrutura de Repetição que adiciona até 10 itens a lista
        for(int x = 0; x < 10; x++){
            //Objeto instanciado da Classe Produto
            Produto produtoAdicionar = new Produto();

            //Mensagem que pergunta ao usuario o nome do produto
            System.out.println("Digite o nome do produto: ");
            String nome = sc.nextLine();

            //Parametro que define o nome do Produto
            produtoAdicionar.setNome(nome);

            //Mensagem que pergunta ao usuario o preço do produto
            System.out.println("Digite o preço do Produto");
            Double preco = sc.nextDouble();

            //Parametro que define o preço do produto
            produtoAdicionar.setPreco(preco);

            //Parametro que define os itens que serão adicionados a lista
           produtoAdicionar.setListaProdutos(produtoAdicionar);

            //Mensagem que pergunta ao usuario qual das operações abaixo ele quer realizar
            System.out.println("\nDeseja encerrar a lista aqui? 1-Sim ou 2--Não ou 3-Remover");
            int decidir = sc.nextInt();

            if(decidir == 1){
                //Parametro que encerrar esta função e retorna a função principal
                break;
            }
            else if(decidir == 3){
                //Parametro que remove o ultimo item da lista
                produtoAdicionar.getListaProdutos().removeLast();

                System.out.println(produtoAdicionar.getListaProdutos().removeLast() + ", Foi removido");
            }

            //Parametro que limpa o buffer da memoria
            sc.nextLine();
        }
    }

}
