/*
15. Economia semanal de Poliana
Poliana resolveu economizar dinheiro para comprar um carro. Ela traçou como
meta depositar um valor X no primeiro dia da semana, e ir guardando a cada
manhã o valor do dia anterior acrescido de pelo menos R$ 0,50.
Escreva um programa que receba como entrada o valor inicial depositado e, em
seguida, os valores depositados em cada dia da semana. Ao final, exiba o total
poupado e quantas vezes Poliana conseguiu cumprir sua meta.
Dica: compare o valor de cada dia com o do dia anterior.
Formato de entrada:
Valores reais (um para cada dia da semana).
Formato de saída:
• Um valor real com duas casas decimais precedido por R$ (ex: R$ 7.80)
• Um valor inteiro indicando em quantos dias Poliana cumpriu sua meta
*/
import java.util.Scanner;
public class exercicio15
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        double[] valores = new double[7];
        int diasCumpridos = 0;
        double total = 0.0;
        System.out.println("Digite o valor depositado no primeiro dia:");
        valores[0] = sc.nextDouble();
        total += valores[0];
        for (int i = 1; i < 7; i++)
        {
            System.out.println("Digite o valor depositado no dia " + (i + 1) + ":");
            valores[i] = sc.nextDouble();
            total += valores[i];
            if (valores[i] >= valores[i - 1] + 0.50)
            {
                diasCumpridos++;
            }
        }
        System.out.printf("R$ %.2f\n", total);
        System.out.println(diasCumpridos);
    }
}