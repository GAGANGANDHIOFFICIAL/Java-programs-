import java.util.Scanner;

public class right{
    public static void main(String args[]){
        // lets start pattern prinitng 
        Scanner sc = new Scanner(System.in);
        System.out.println("enter Number of Rows ");
        int Rows = sc.nextInt();
        System.out.println("enter Number of Columns  ");
        int Columns = sc.nextInt();

        for(int i=0;i<=Rows-1;i++){
            for(int j=0;j<=Columns-1;j++){
               if(j<=i){
                System.out.print("*");
               }else {
                System.out.print(" ");
               }
            }
            System.out.println();
        }
    }
}