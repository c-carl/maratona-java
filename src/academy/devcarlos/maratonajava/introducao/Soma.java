package academy.devcarlos.maratonajava.introducao;

import java.util.Scanner;

public class Soma {
    public static void main(String[] args){

        Scanner user = new Scanner(System.in);

        System.out.print("Digite as notas das avaliações: ");
        float av = user.nextFloat();
        float av2 = user.nextFloat();
        float av3 = user.nextFloat();
        float av4 = user.nextFloat();

        float soma = (av + av2 + av3 + av4)/2;
        if (soma >= 7){
            System.out.println("Você foi aprovado com a nota " + soma);
        }else{
            System.out.println("Você foi reprovado com a média " + soma);
        }
    }
}
