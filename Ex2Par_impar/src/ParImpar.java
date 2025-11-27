import java.util.Scanner;

public class ParImpar {
    public static void main(String[] args){
        /*Desafio: Desenvolva um programa que peça um número inteiro
        ao usuário e determine se ele é par ou ímpar, exibindo a mensagem
        correspondente.*/

        Scanner S = new Scanner(System.in);
        int n;

        System.out.println("Digite inteiro:");
        n=S.nextInt();
        if(n%2==0){
            System.out.println(n+" é par");
        }else{
            System.out.println(n+" é impar");
        }
        S.close();
    }
}
