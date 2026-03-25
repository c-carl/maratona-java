package academy.devcarlos.maratonajava.introducao;

import java.util.Scanner;

public class Teste {
    public static void main(String[] args) {
    Scanner user = new Scanner(System.in);

    System.out.print("Digite um número: ");
    int num = user.nextInt();

    for(int i=1; i<11; i++){
        System.out.println(num + " x " + i + " = " + num * i);
    }
    }
}
