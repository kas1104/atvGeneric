import generics.entity.ListaUtil;
import generics.entity.Produto;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class interfacePrincipal {
    public static void main(String... args){

        Produto produto1 = new Produto();
        produto1.setNome("Banana");
        produto1.setPreco(1.50);

        Produto produto2 = new Produto();
        produto2.setNome("Feijão");
        produto2.setPreco(5.50);

        Produto produto3 = new Produto();
        produto3.setNome("Tomate");
        produto3.setPreco(3.60);

        List<Produto> listaUsuario = new ArrayList<>();

        listaUsuario.add(produto1);
        listaUsuario.add(produto2);
        listaUsuario.add(produto3);


        ListaUtil listaExibir = new ListaUtil();

        listaExibir.ordenaExibir(listaUsuario);

    }


}
