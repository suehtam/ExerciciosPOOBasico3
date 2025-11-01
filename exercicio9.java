/*
9. Contar elementos maiores que um valor em um array
Crie um array de inteiros e conte quantos elementos são maiores que 50.
*/
import java.util.ArrayList;
public class exercicio9
{
    public static void main(String[] args)
    {
        ArrayList<Integer> numeros = new ArrayList();
        int maiores = 0;
        numeros.add(50);
        numeros.add(100);
        numeros.add(0);
        numeros.add(92);
        numeros.add(62);
        for(int i = 0; i < numeros.size(); i++)
        {
            if(numeros.get(i) > 50)
            {
                maiores++;
            }
        }
        System.out.println("O Array List contém " + maiores + " maiores que 50!");
    }
}
