/*
14. Leitura de sexo e salário de 10 pessoas
Escreva um programa que leia o sexo ('m' ou 'f') e o salário (número decimal
maior que zero) de 10 pessoas. Em seguida, calcule e exiba:
• a quantidade de homens;
• a quantidade de mulheres;
• a média dos salários de homens e mulheres (com precisão de 1 casa
decimal);
• o sexo da pessoa com o maior salário;
• a média dos salários dos homens (com precisão de 1 casa decimal).
Formato de entrada:
O sexo e o salário de 10 pessoas, uma por linha (ex: m 2500.0, f 3200.5, etc).
Formato de saída:
• quantidade de homens
• quantidade de mulheres
• média do salário das 10 pessoas (1 casa decimal)
• sexo da pessoa com maior salário (m ou f)
• média de salário dos homens (1 casa decimal)
*/
import java.util.Scanner;
public class exercicio14
{
    public static void main(String[] args)
    {
        int pessoas = 10;
        int homens = 0;
        int mulheres = 0;
        double somaSalarios = 0;
        double somaHomens = 0;
        double somaMulheres = 0;
        double maiorSalario = 0;
        String sexoMaiorSalario = "";
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < pessoas; i++)
        {
            String sexo;
            double salario;
            while(true)
            {
                System.out.println("Digite seu sexo: ");
                sexo = sc.next();
                if(sexo.equals("m") || sexo.equals("f"))
                {
                    break;
                }
                System.out.println("Sexo inválido. Digite 'm' ou 'f'.");
            }
            while(true)
            {
                System.out.println("Digite seu salário: ");
                salario = sc.nextDouble();
                if(salario > 0)
                {
                    break;
                }
                System.out.println("Salário inválido. Digite um valor maior que 0.");
            }
            somaSalarios += salario;
            if(sexo.equals("m"))
            {
                homens++;
                somaHomens += salario;
            }
            else
            {
                mulheres++;
                somaMulheres += salario;
            }
            if(salario > maiorSalario)
            {
                maiorSalario = salario;
                sexoMaiorSalario = sexo;
            }
        }
        double media = somaSalarios / pessoas;
        double mediaHomens = somaHomens / homens;
        double mediaMulheres = somaMulheres / mulheres;
        System.out.println("Quantidade de homens: " + homens);
        System.out.println("Quantidade de mulheres: " + mulheres);
        System.out.printf("Média salarial geral: %.1f\n", media);
        System.out.println("Sexo da pessoa com maior salário: " + sexoMaiorSalario);
        System.out.printf("Média salarial dos homens: %.1f\n", mediaHomens);
    }
}