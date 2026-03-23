package generics.entity;

import java.util.Collections;
import java.util.List;

public class ListaUtil {
    public void ordenaExibir(List<Produto> listaUsuario){

        Collections.sort(listaUsuario);

        for(Produto listaExibir : listaUsuario){
            System.out.println("Nome do Produto: " + listaExibir.getNome() +
                    "|| Preço do Produto: " + listaExibir.getPreco()
            );

        }
    }
}
