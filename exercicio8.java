/*
8. Buscar número em um ArrayList
Escreva um programa que declare um ArrayList<Integer> e verifique se um
número informado pelo usuário está presente.
*/
import java.util.ArrayList;
import java.util.Scanner;
public class exercicio8
{
    public static void main(String[] args)
    {
        ArrayList<Integer> numeros = new ArrayList();
        numeros.add(0);
        numeros.add(1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(4);
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int numeroDigitado = sc.nextInt();
        if(numeros.contains(numeroDigitado))
        {
            System.out.println("O número "+ numeroDigitado + " está presente no ArrayList!");
        }
        else
        {
            System.out.println("O número " + numeroDigitado + " não está presente no ArrayList!");
        }
    }
}
