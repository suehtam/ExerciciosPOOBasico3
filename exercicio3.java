/*3. Array de doubles com média
Faça um programa que declare um array de double e calcule a média dos
valores armazenados.
*/
public class exercicio3
{
    public static void main(String[] args)
    {
       double [] notas = {8, 10, 0, 10};
       double soma = 0;
       for(int i = 0; i < notas.length; i++)
       {
           soma = soma + notas[i];
       }
       double media = soma / 4;
       System.out.println("A média é: " + media);
    }
}
