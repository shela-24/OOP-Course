import java.util.Scanner;

class OddEven {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("How many numbers: ");

        int n = sc.nextInt();
        int[] arr = new int[n];

        int even = 0;
        int odd = 0;
        System.out.print("Enter numbers: ");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            if (arr[i] % 2 == 0) {
                even++;
            }
            else {
                odd++;
            }
        }

        System.out.println("Even numbers = " + even);
        System.out.println("Odd numbers = " + odd);

        sc.close();
    }
}
