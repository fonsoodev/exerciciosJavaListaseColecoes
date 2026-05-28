package exercicios.OrdenarNumerosCollections;

import java.util.ArrayList;
import java.util.Collections;

public class OrdenarNumeros {
    public static void main(String[] args) {

        ArrayList<Integer> listaNumeros = new ArrayList<Integer>();

        int num = 5;
        int num2 = 2;
        int num3 = 3;
        int num4 = 20;

        listaNumeros.add(num);
        listaNumeros.add(num2);
        listaNumeros.add(num3);
        listaNumeros.add(num4);

        System.out.println("Lista sem ordenar: ");
        System.out.println(listaNumeros);

        System.out.println("Lista Ordenada: ");
        Collections.sort(listaNumeros);
        System.out.println(listaNumeros);


    }
}
