/*
17. Pontuação dos jogadores de basquete da Unifacisa
Faça um programa que receba os nomes e a pontuação de vários jogadores de
basquete da Unifacisa até que o usuário digite "sair" no lugar do nome de um
jogador. Ao final, exiba:
• O nome do jogador que fez a menor quantidade de pontos
• O nome do jogador que fez a maior quantidade de pontos
• A média dos pontos de todos os jogadores (com duas casas decimais)
Se nenhum jogador for registrado, imprima:
Nenhum jogador foi registrado.
Em caso de empate na maior ou menor pontuação, considere o último jogador
inserido com aquela pontuação.
Formato de entrada:
• Nomes (String) e pontuação (inteiro) de vários jogadores
• O programa encerra quando o nome "sair" for digitado.
Formato de saída:
• Nome do jogador com menor pontuação
• Nome do jogador com maior pontuação
• Média dos pontos (com duas casas decimais)
• Ou a mensagem de aviso, caso nenhum dado tenha sido inserido.
*/
import java.util.Scanner;
import java.util.ArrayList;

public class exercicio17
{
    public static void main(String[] args)
    {
        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Integer> pontos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Digite o nome do jogador: ");
            String nome = sc.next();
            if (nome.equalsIgnoreCase("sair"))
            {
                break;
            }
            System.out.print("Digite a quantidade de pontos: ");
            int pontuacao = sc.nextInt();
            nomes.add(nome);
            pontos.add(pontuacao);
        }
        if (nomes.isEmpty())
        {
            System.out.println("Nenhum jogador foi registrado.");
        } else
        {
            int menorPontuacao = pontos.get(0);
            int maiorPontuacao = pontos.get(0);
            String jogadorMenor = nomes.get(0);
            String jogadorMaior = nomes.get(0);
            int soma = pontos.get(0);
            for (int i = 1; i < pontos.size(); i++)
            {
                int pontuacao = pontos.get(i);
                soma += pontuacao;
                if (pontuacao <= menorPontuacao)
                {
                    menorPontuacao = pontuacao;
                    jogadorMenor = nomes.get(i);
                }
                if (pontuacao >= maiorPontuacao)
                {
                    maiorPontuacao = pontuacao;
                    jogadorMaior = nomes.get(i);
                }
            }
            double media = (double) soma / pontos.size();
            System.out.println("Jogador com menor pontuação: " + jogadorMenor);
            System.out.println("Jogador com maior pontuação: " + jogadorMaior);
            System.out.printf("Média de pontos: %.2f\n", media);
        }
    }
}