/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aluno;

import java.util.Scanner;

/**
 *
 * @author aluno
 */
public class Aluno {

    /**
     * @param args the command line arguments
     */
     String nome;
    int idade;
    double coragem;
    double inteligencia;
    double ambicao;
    double lealdade;
    String casa;

    void exibirInformacoes() {
        System.out.println("\n===== DADOS DO ALUNO =====");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Coragem: " + coragem);
        System.out.println("Inteligencia: " + inteligencia);
        System.out.println("Ambicao: " + ambicao);
        System.out.println("Lealdade: " + lealdade);
        System.out.println("Casa escolhida: " + casa);
    }

    void calcularCasa() {

        double grifinoria = (2 * coragem) + lealdade;

        double sonserina = (2 * ambicao) + inteligencia;

        double corvinal = (2 * inteligencia) + ambicao;

        double lufalufa = ((2 * lealdade) + coragem) / 3;

        double maior = grifinoria;
        casa = "Grifinoria";

        if (sonserina > maior) {
            maior = sonserina;
            casa = "Sonserina";
        }

        if (corvinal > maior) {
            maior = corvinal;
            casa = "Corvinal";
        }

        if (lufalufa > maior) {
            maior = lufalufa;
            casa = "Lufa-Lufa";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Aluno a = new Aluno();

        System.out.print("Digite o nome do aluno: ");
        a.nome = sc.nextLine();

        System.out.print("Digite a idade: ");
        a.idade = sc.nextInt();

        System.out.print("Digite a coragem: ");
        a.coragem = sc.nextDouble();

        System.out.print("Digite a inteligencia: ");
        a.inteligencia = sc.nextDouble();

        System.out.print("Digite a ambicao: ");
        a.ambicao = sc.nextDouble();

        System.out.print("Digite a lealdade: ");
        a.lealdade = sc.nextDouble();

        a.calcularCasa();

        a.exibirInformacoes();

        sc.close();
    }
}
