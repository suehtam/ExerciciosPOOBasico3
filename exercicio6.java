/*
6. ArrayList de strings com remoção
Desenvolva um programa que declare um ArrayList<String>, adicione várias
strings e remova uma string específica. Imprima o resultado.
*/
import java.util.ArrayList;
public class exercicio6
{
    public static void main(String[] args)
    {
        ArrayList<String> nomes = new ArrayList();
        nomes.add("Ana");
        nomes.add("Bruno");
        nomes.add("Carlos");
        nomes.add("Diana");
        nomes.add("Eliana");
        nomes.remove("Diana");
        System.out.println(nomes);
    }
}
