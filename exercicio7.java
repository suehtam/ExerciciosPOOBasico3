/*
7. ArrayLists paralelos para nomes e idades
Use dois ArrayList: um para os nomes (String) e outro para as idades
(Integer). Armazene e imprima os dados de várias pessoas.
*/
import java.util.ArrayList;
public class exercicio7
{
    public static void main(String[] args)
    {
        ArrayList<String> nomes = new ArrayList();
        ArrayList<Integer> idades = new ArrayList();
        nomes.add("Arthur");
        nomes.add("Bruna");
        nomes.add("Carlos");
        nomes.add("Dário");
        nomes.add("Edivan");
        idades.add(28);
        idades.add(32);
        idades.add(30);
        idades.add(18);
        idades.add(52);
        for(int i = 0; i < 5; i++)
        {
            System.out.println(nomes.get(i) + " tem " + idades.get(i) + " anos!");
        }
    }
}
