/*
10. Ordenar um ArrayList de nomes
Escreva um programa que armazene nomes em um ArrayList e os exiba em
ordem alfabética.
*/
import java.util.ArrayList;
import java.util.Collections;
public class exercicio10
{
    public static void main(String[] args)
    {
        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Amanda");
        nomes.add("Bruno");
        nomes.add("Caio");
        nomes.add("Danilo");
        nomes.add("Ellie");
        Collections.sort(nomes);
        for (int i = 0; i < nomes.size(); i++)
        {
            System.out.println(nomes.get(i));
        }
    }
}