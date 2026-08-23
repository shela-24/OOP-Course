import java.util.Scanner;
class OddSeries{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        for(int i = 1 ; i < 20 ;i+=2){
            System.out.print( i + " " );
        }

        sc.close();
    }
}