/*
11. Filtrar strings que começam com uma letra
Em um ArrayList<String>, imprima apenas os nomes que começam com a
letra “A”.
*/
import java.util.ArrayList;
public class exercicio11
{
    public static void main(String[] args)
    {
        ArrayList<String> nomes = new ArrayList();
        nomes.add("Amanda");
        nomes.add("Alessandra");
        nomes.add("Bianca");
        nomes.add("Bruna");
        nomes.add("Caique");
        for(int i = 0; i < nomes.size(); i++)
        {
            if(nomes.get(i).startsWith("A"))
            {
                System.out.println(nomes.get(i));
            }
        }
    }
}