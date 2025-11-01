/*
5. Maior e menor valor em um array
Escreva um programa que declare um array de inteiros e encontre o maior e o
menor valor armazenado.
 */
public class exercicio5
{
    public static void main(String[] args)
    {
        int [] numeros = {10, 8, 1, 2, 11};
        int menor = 0;
        int maior = 0;
        for(int i = 0; i < 5; i++)
        {
            if(numeros[i] <= menor)
            {
                menor = numeros[i];
            }
            if(numeros[i] >= maior)
            {
                maior = numeros[i];
            }
        }
        System.out.println("O menor valor é: " + menor + " e o maior valor é: " + maior);
    }
}