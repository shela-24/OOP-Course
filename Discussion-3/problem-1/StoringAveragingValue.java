import java.util.Scanner;

class StoringAveragingValue{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("How many numbers: ");

        int n = sc.nextInt();
        double[]arr=new double[n];
        double sum = 0;
        System.out.print("Enter numbers: ");

        for(int i = 0; i<n; i++){
            arr[i] = sc.nextDouble();
            sum += arr[i];
        }

        double average = sum/n;
        System.out.println("Average= " +average);

        sc.close();
    }
}