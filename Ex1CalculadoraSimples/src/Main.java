import java.util.Locale;
import java.util.Scanner;

/*Crie um programa que solicite dois números ao usuário e a operação
desejada (soma, subtração, multiplicação, divisão). Exiba o resultado
da operação.*/
public class Main {
    public static void main (String[] args){
        Locale.setDefault(Locale.US);
        Scanner leitor= new Scanner(System.in);

        int x=0, y=0,result;
        int opcao;
        float x2,y2, result2;
        System.out.println("Digite a operação desejada");
        System.out.println("1 - para soma");
        System.out.println("2 - para subtração");
        System.out.println("3 - para multiplicação");
        System.out.println("4 - para divisão");
        System.out.println("5 - para sair");
        opcao=leitor.nextInt();
        if(opcao==1||opcao==2||opcao==3||opcao==4)
        {
            System.out.println("Digite x");
            x=leitor.nextInt();
            System.out.println("Digite y");
            y=leitor.nextInt();
        }
        if (opcao == 1) {
            result=x+y;
            System.out.println("A soma vale "+result);
        }else if (opcao == 2) {
            result=x-y;
            System.out.println("A subtração vale "+result);
        }else if (opcao == 3 ) {
            result=x*y;
            System.out.println("A multiplicação vale "+result);
        }else if (opcao == 4) {
            x2=(float) x;
            y2=(float) y;
            result2=x2/y2;
            System.out.printf("A divisão vale %.2f%n",result2);
        }else if (opcao!=5&& opcao!=4 && opcao!=3 && opcao!=2 && opcao!=1){
            System.out.println("Opção inválida");
        }
        while(opcao!=5){
            System.out.println("Digite a operação desejada");
            System.out.println("1 - para soma");
            System.out.println("2 - para subtração");
            System.out.println("3 - para multiplicação");
            System.out.println("4 - para divisão");
            System.out.println("5 - para sair");
            opcao=leitor.nextInt();
            if(opcao==1||opcao==2||opcao==3||opcao==4)
            {

                System.out.println("Digite x");
                x=leitor.nextInt();
                System.out.println("Digite y");
                y=leitor.nextInt();
            }
            if (opcao == 1) {
                result=x+y;
                System.out.println("A soma vale "+result);
            }else if (opcao == 2) {
                result=x-y;
                System.out.println("A subtração vale "+result);
            }else if (opcao == 3 ) {
                result=x*y;
                System.out.println("A multiplicação vale "+result);
            }else if (opcao == 4) {
                x2=(float) x;
                y2=(float) y;
                result2=x2/y2;
                System.out.printf("A divisão vale %.2f%n",result2);
            }else if (opcao!=5&& opcao!=4 && opcao!=3 && opcao!=2 && opcao!=1){
                System.out.println("Opção inválida");
            }

        }

        System.out.println("FIM - Obrigada por sua visita");
        leitor.close();
    }

}
