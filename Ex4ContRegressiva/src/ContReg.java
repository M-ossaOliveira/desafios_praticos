import javax.swing.*;
import java.util.Scanner;

public class ContReg {
    public static void main (String[] args){
        Scanner s=new Scanner(System.in);
        int inicio,decresce;
        int passo=1;
        char yn;


        System.out.println("Digite o início da contagem");
        inicio=s.nextInt();
        System.out.println("deseja dar o valor do passo? (y/n)");
        yn=s.next().charAt(0);
        s.nextLine(); //limpar buffer
        if(yn=='y'||yn=='Y'){
            System.out.println("digite valor do passo");
            passo=s.nextInt();
        }
        decresce=inicio;
        while(decresce>=0){
            System.out.println(decresce);
            decresce-=passo;
            if(decresce<0){
                System.out.println("0");
            }
        }
        s.close();
    }
}
