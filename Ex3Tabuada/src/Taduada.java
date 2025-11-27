import java.util.Scanner;

public class Taduada {
    public static void main (String[] args){

        int num;
        int mult;
        Scanner L=new Scanner(System.in);
        System.out.println("Digite um número natural para saber sua tabuada de 1 ao 10");
        num=L.nextInt();
        mult=num;
        for(int i =1;i<11;i++){
            mult=num*i;
            System.out.println(i+"x"+num+"="+mult);
        }
        L.close();
    }
}
