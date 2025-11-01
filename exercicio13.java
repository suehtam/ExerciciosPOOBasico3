/*
13. Duplicar valores de um ArrayList<Integer>
Dado um ArrayList<Integer>, crie outro ArrayList com os mesmos valores
multiplicados por 2.
*/
import java.util.ArrayList;
public class exercicio13
{
    public static void main(String[] args)
    {
        ArrayList<Integer> lista = new ArrayList();
        ArrayList<Integer> listaX2 = new ArrayList();
        lista.add(0);
        lista.add(1);
        lista.add(2);
        lista.add(3);
        lista.add(4);
        for(int i = 0; i < lista.size(); i++)
        {
            listaX2.add(lista.get(i) * 2);
        }
        System.out.println(lista);
        System.out.println(listaX2);
    }
}
