package academy.devcarlos.maratonajava.introducao;

public class Aula02TiposPrimitivos {
    public static void main(String[] args){
        // Tips Primitivos:
        // int, double, float, char, byte, short, long, boolean
        int idade = 10;
        long numeroGrande = 10000;
        double salarioDouble = 2000;
        float salarioFloat = 2500;
        byte idadeByte = 10;
        short idadeShort = 11;
        boolean verdadeiro = true;
        boolean falso = false;
        char caractere = 10;
        System.out.println(caractere);
        if (idadeShort == 10){
            System.out.println("A idade está correta");
        }
        else{
            System.out.println("A idade está incorreta");
        }
    }
}
