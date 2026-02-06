import java.util.Scanner;

public class hollow{
    public static void main(String args[]){
        // lets start pattern prinitng 
        Scanner sc = new Scanner(System.in);
        System.out.println("enter Number of Rows ");
        int Rows = sc.nextInt();
        System.out.println("enter Number of Columns  ");
        int Columns = sc.nextInt();

        for(int i=0;i<Rows;i++){
            for(int j=0;j<Columns;j++){
               if(i==0||i==Rows-1)
               {
                System.out.print("*");
               }else if (j==0 || j==Columns-1){
                System.out.print("*");
               }else {
                System.out.print(" ");
               }
            }
            System.out.println();
        }
    }
}