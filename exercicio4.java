/*4. Arrays paralelos para nome e preço de produtos
Declare dois arrays: um de String para os nomes dos produtos e outro de
double para os preços. Preencha os arrays com valores e imprima os detalhes de
cada produto (nome e preço na mesma posição).
*/
public class exercicio4
{
    public static void main(String[] args)
    {
        String [] nomes = {"Pipoca", "Refrigerante", "Chocolate", "Água"};
        Double [] precos = {1.5, 2.0, 1.0, 2.5};
        for(int i = 0; i < 4; i++)
        {
            System.out.println("O produto " + nomes[i] + " custa " + precos[i]);
        }
    }
}