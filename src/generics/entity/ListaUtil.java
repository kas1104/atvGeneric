package generics.entity;

import java.util.Collections;
import java.util.List;

public class ListaUtil {

    //Função que exibe os itens da List de forma ordenada
    public void ordenaExibir(List<Produto> listaUsuario){

        //Parâmetro que puxa a List após a organização feita na classe Produto
        Collections.sort(listaUsuario);

        //Estrutura de repetição que retorna o nome e preço dos produtos dentro da List
        for(Produto listaExibir : listaUsuario){
            System.out.println("Nome do Produto: " + listaExibir.getNome() +
                    "|| Preço do Produto: " + listaExibir.getPreco()
            );

        }
    }
}
