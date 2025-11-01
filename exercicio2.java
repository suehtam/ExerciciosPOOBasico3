/*2. Array de strings com entrada do usuário
Desenvolva um programa que declare um array de strings e solicite ao usuário
que insira valores para preencher o array. Depois, imprima os elementos
*/
import java.util.Scanner;
public class exercicio2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[5];
        for (int i = 0; i < nomes.length; i++)
        {
            System.out.print("Digite um nome: ");
            nomes[i] = sc.nextLine();
        }
        for (int i = 0; i < nomes.length; i++)
        {
            System.out.println(nomes[i]);
        }
    }
}