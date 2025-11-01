/*
12. Soma dos elementos pares de um array
Dado um array de inteiros, calcule a soma apenas dos elementos pares.
*/
public class exercicio12
{
    public static void main(String[] args)
    {
        int [] numeros = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        int soma = 0;
        for(int i = 0; i < numeros.length; i++)
        {
            if(numeros[i] % 2 == 0)
            {
                soma = soma + numeros[i];
            }
        }
        System.out.println("A soma dos números pares do Array é: " + soma);
    }
}