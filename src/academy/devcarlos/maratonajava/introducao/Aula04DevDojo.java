package academy.devcarlos.maratonajava.introducao;

import java.util.Scanner;

public class Aula04DevDojo {
    public static void main(String[] args) {
        // Operadores Lógicos:
        // + - / *
        int numero01 = 10;
        int numero02 = 20;
        double resultado = numero01 / (double) numero02;
        System.out.println(resultado);

        // %
        int num = 21 / 7;
        System.out.println(num);

        // < > , <= >= , == , !=
        boolean isDezMenorQueVinte = 10 < 20;
        boolean isDezMaiorQueVinte = 10 > 20;
        boolean isDezIgualVinte = 10 == 20;
        boolean isDezDiferenteDez = 10 != 10;

        System.out.println(isDezMenorQueVinte);
        System.out.println(isDezMaiorQueVinte);
        System.out.println(isDezIgualVinte);
        System.out.println(isDezDiferenteDez);

        // && (AND), || (OR), !(NOT)
        int idade = 40;
        float salario = 4000;

        System.out.println("========================================");
        boolean isIdadeMaiorQueTrinta = idade > 30 && salario >=5000;
        System.out.println(isIdadeMaiorQueTrinta);

        System.out.println("========================================");
        boolean isIdadeMaiorOuTrinta = idade > 30 || salario >5000;
        System.out.println(isIdadeMaiorOuTrinta);

        double valorTotalContaCorrente = 200;
        double valorTotalCOntaPoupanca = 10000;
        float valorPlaystation = 5000F;

        boolean isPlaystationCincoCompravel = valorTotalContaCorrente > valorPlaystation || valorTotalCOntaPoupanca > valorPlaystation;
        System.out.println("Parabéns!!! Você consegue comprar um Playstation 5 " + isPlaystationCincoCompravel);

        // = , += , -= , *= , %=

        Scanner user = new Scanner(System.in);
        double sale = 1800;
        double bonusMetaConcluida = 1000;
        double descontoNaoConclusao = 200;

        System.out.println("O usuário atingiu a meta mensal?");
        System.out.println("1 - atingiu a meta");
        System.out.println("2 - não atingiu a meta");
        int metaMensalConcluida = user.nextInt();

        if( metaMensalConcluida == 1){
            sale += bonusMetaConcluida;
            System.out.println("Parabéns por concluir a meta mensal!!!\n" +
                    "Você recebeu um bônus de: " + sale);
        }else{
            sale -= descontoNaoConclusao;
            System.out.println("Sinto muito por não concluir a meta mensal.\n" +
                    "Você recebeu um desconto de: " + sale);
        }


        /*
        int contador = 0;
        contador += 4; // contador = contador + 3;
        contador ++;
        contador --;
        System.out.println(contador);
        */


    }
}
