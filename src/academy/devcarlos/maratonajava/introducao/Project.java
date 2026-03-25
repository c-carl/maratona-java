package academy.devcarlos.maratonajava.introducao;

import java.util.Scanner;

public class Project {
    public static void main(String[] args) {
        Scanner user = new Scanner(System.in);

        double salario = 1856.48D;
        double bonusMetaConcluida = 1000;
        double descontoNaoConclusaoDeMeta = 453;
        String nomeGestor = "Carlos Alberto";
        String funcionarioUm = "André Luiz";
        String funcionarioDois = "Leonardo Junior";
        String funcionarioTres = "Billy Kimber";

        System.out.println("===================================================================");
        System.out.println("                      Olá Gestor " + nomeGestor);
        System.out.println("               Seja bem-vindo ao gerenciador de metas");
        System.out.println("===================================================================");
        System.out.println("                      Funcionários Cadastrados");
        System.out.println("===================================================================");
        System.out.println("1 - André Luiz ");
        System.out.println("2 - Leonardo Junior ");
        System.out.println("3 - Billy Kimber ");
        System.out.print("\nSelecione um funcionário cadastrado no sistema: ");
        int respostaGestor = user.nextInt();
        System.out.println("===================================================================");
        System.out.println("                     Informações do funcionário");
        System.out.println("===================================================================");
        if (respostaGestor == 1){
            System.out.println("Nome: André Luiz Moreira dos Santos ");
            System.out.println("CPF: 999.989.890-98 ");
            System.out.println("Data de nascimento: 04/01/1976 ");
            System.out.println("Área de atuação: Técnico de Segurança");
            System.out.println("Nacionalidade: Brasileiro \n");
            System.out.println("Concluiu a meta do mês ?");
            System.out.println("1 - Sim");
            System.out.println("2 - Não");
            System.out.print("Opção selecionada: ");
            int resposGestorConclusaoDeMeta = user.nextInt();
            System.out.println("===================================================================");
            if (resposGestorConclusaoDeMeta == 1){
                salario += bonusMetaConcluida;
                System.out.println("O funcionário " + funcionarioUm + " concluiu a meta mensal!!!\n" +
                        "Devido a meta concluída, foi adicionado um bônus de: " + bonusMetaConcluida + "\n"
                        + "Seu salário no mês seguinte terá o valor de: R$ " + salario);
                System.out.println("===================================================================");

            }else{
                salario -= descontoNaoConclusaoDeMeta;
                System.out.println("O funcionário " + funcionarioUm + " não concluíu a meta mensal!!!\n" +
                        "Devido a meta não concluída, foi realizado um desconto de: " + descontoNaoConclusaoDeMeta + "\n"
                        + "Seu salário no mês seguinte terá o valor de: R$ " + salario);
                System.out.println("===================================================================");

            }
        } else if (respostaGestor == 2){
            System.out.println("Nome: Leonardo Junior Maciel Rodrigues ");
            System.out.println("CPF: 999.989.890-98 ");
            System.out.println("Data de nascimento: 23/09/2003 ");
            System.out.println("Área de atuação: Soldador");
            System.out.println("Nacionalidade: Brasileiro \n");
            System.out.println("Concluiu a meta do mês ?");
            System.out.println("1 - Sim");
            System.out.println("2 - Não");
            System.out.print("Opção selecionada: ");
            int respostaGestorConclusaoDeMetaDois = user.nextInt();
            System.out.println("===================================================================");
            if (respostaGestorConclusaoDeMetaDois == 1){
                salario += bonusMetaConcluida;
                System.out.println("O funcionário " + funcionarioDois + " concluiu a meta mensal!!!\n" +
                        "Devido a meta concluída, foi adicionado um bônus de: " + bonusMetaConcluida + "\n"
                        + "Seu salário no mês seguinte terá o valor de: R$ " + salario);
                System.out.println("===================================================================");

            }else{
                salario -= descontoNaoConclusaoDeMeta;
                System.out.println("O funcionário " + funcionarioDois + " não concluíu a meta mensal!!!\n" +
                        "Devido a meta não concluída, foi realizado um desconto de: " + descontoNaoConclusaoDeMeta + "\n"
                        + "Seu salário no mês seguinte terá o valor de: R$ " + salario);
                System.out.println("===================================================================");

            }
        }else{
            System.out.println("Nome: Billy Kimber ");
            System.out.println("CPF: 999.989.890-98 ");
            System.out.println("Data de nascimento: 18/06/1958 ");
            System.out.println("Área de atuação: Apostador de Corrida de Cavalos");
            System.out.println("Nacionalidade: Brasileiro \n");
            System.out.println("Concluiu a meta do mês ?");
            System.out.println("1 - Sim");
            System.out.println("2 - Não");
            System.out.print("Opção selecionada: ");
            int respostaGestorConclusaoDeMetaTres = user.nextInt();
            System.out.println("===================================================================");
            if (respostaGestorConclusaoDeMetaTres == 1){
                salario += bonusMetaConcluida;
                System.out.println("O funcionário " + funcionarioTres + " concluiu a meta mensal!!!\n" +
                        "Devido a meta concluída, foi adicionado um bônus de: " + bonusMetaConcluida + "\n"
                        + "Seu salário no mês seguinte terá o valor de: R$ " + salario);
                System.out.println("===================================================================");

            }else{
                salario -= descontoNaoConclusaoDeMeta;
                System.out.println("O funcionário " + funcionarioTres + " não concluíu a meta mensal!!!\n" +
                        "Devido a meta não concluída, foi realizado um desconto de: " + descontoNaoConclusaoDeMeta + "\n"
                        + "Seu salário no mês seguinte terá o valor de: R$ " + salario);
                System.out.println("===================================================================");
            }
        }
    }
}