/*
18. Contar ocorrências de um número específico
Descrição
Leia 10 números inteiros.
Depois leia mais um número inteiro x.
Sua missão é imprimir quantas vezes x apareceu entre os 10 primeiros inteiros
lidos.
Formato de entrada
• 11 linhas, cada uma contendo um inteiro.
• A última linha é o número x a ser buscado.
• Todos os inteiros estão entre 0 e 10000.
Formato de saída
• Um número inteiro indicando quantas vezes x apareceu nos 10
primeiros números.
*/
import java.util.Scanner;
import java.util.ArrayList;
public class exercicio18
{
    public static void main(String[] args)
    {
        ArrayList<Integer> numeros = new ArrayList();
        int numeroBuscado = 0;
        int numeroVezes = 0;
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < 10; i++)
        {
            do
            {
                numeros.add(sc.nextInt());
                if(numeros.get(i) < 0 || numeros.get(i) > 10000)
                {
                    System.out.println("Número inválido. Digite um número entre 0 e 10000.");
                }
            }
            while(numeros.get(i) < 0 || numeros.get(i) > 10000 );
        }
        do
        {
            numeroBuscado = sc.nextInt();
            if(numeroBuscado < 0 || numeroBuscado > 10000)
            {
                System.out.println("Número inválido. Digite um número entre - e 10000.");
            }
        }
        while(numeroBuscado < 0 || numeroBuscado > 10000);
        for(int i = 0; i < 10; i++)
        {
            if(numeroBuscado == numeros.get(i))
            {
                numeroVezes++;
            }
        }
        System.out.println(numeroVezes);
    }
}