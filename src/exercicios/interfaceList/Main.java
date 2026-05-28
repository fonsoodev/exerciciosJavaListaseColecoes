package exercicios.interfaceList;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<String> minhaLista = new ArrayList<>();

        minhaLista.add("Java");
        minhaLista.add("Python");
        minhaLista.add("C#");

        System.out.println("Lista com a interface List chamando a filha ArrayList: \n" + minhaLista);

        List<String> listaLincada = new LinkedList<>();
        listaLincada.add("Afonso");
        listaLincada.add("João");
        listaLincada.add("Raphael Veiga");

        System.out.println("Lista com a mesma interface, porem agora é uma LinkedList: \n" + listaLincada);

        //Basicamente temos a interface List, como o ArrayList, LinkedList, etc, amanhã posso criar qualquer outra lista
        //Sem precisar ficar instanciando cada uma com seu nome tipo ArrayList new ArrayList, LinkedList new Linkedlist,
        //Podemos usar só o list para tudo, ela tem as regras do List com os métodos add. remove, get, etc.
    }
}
