package exercicios.CompararClasseTitulo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        Titulo titulo1 = new Titulo("Devoradores de Estrelas",2026);
        Titulo titulo2 = new Titulo("Chaves", 1983);
        Titulo titulo3 = new Titulo("Invocação do mal",2016);
        Titulo titulo4 = new Titulo("Harry potter",2006);

        ArrayList<Titulo> lista = new ArrayList<>();
        lista.add(titulo1);
        lista.add(titulo2);
        lista.add(titulo3);
        lista.add(titulo4);

        System.out.println("Lista na ordem de inserção:");
        System.out.println(lista);
        System.out.println("Lista na ordem alfabética");
        Collections.sort(lista);
        System.out.println(lista);
        System.out.println("Por ordem de Lançamento: ");
        lista.sort(Comparator.comparing(Titulo::getAnoLancamento));
        System.out.println(lista);
        System.out.println("Ordem de Lançamento decrescente: ");
        lista.sort(Comparator.comparing(Titulo::getAnoLancamento).reversed());
        System.out.println(lista);
    }
}
