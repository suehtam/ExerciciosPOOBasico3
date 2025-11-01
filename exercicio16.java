/*
16. Entregas de São João de Luíz Carlos
Luíz Carlos é um carteiro muito comprometido com seu trabalho. Durante os
festejos de São João, ele foi informado de que deveria entregar pelo menos 100
correspondências por dia para dar conta do grande fluxo de envios.
Escreva um programa que receba como entrada a quantidade de
correspondências entregues por ele em cada um dos sete dias da semana, e
exiba:
• em quantos dias ele cumpriu a meta;
• a média de entregas diárias feitas no período.
Formato de entrada:
7 valores inteiros, um para cada dia da semana.
Formato de saída:
• Um valor inteiro para a quantidade de dias em que ele atingiu a meta.
• Um valor inteiro para a média de entregas da semana.
*/
import java.util.Scanner;
public class exercicio16
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int[] entregas = new int[7];
        int diasMeta = 0;
        int totalEntregas = 0;
        System.out.println("Digite a quantidade de entregas em cada dia da semana:");
        for (int i = 0; i < 7; i++)
        {
            entregas[i] = sc.nextInt();
            totalEntregas += entregas[i];
            if (entregas[i] >= 100)
            {
                diasMeta++;
            }
        }
        int media = totalEntregas / 7;
        System.out.println(diasMeta);
        System.out.println(media);
    }
}