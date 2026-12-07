import java.util.Scanner;

class Medal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Has student completed semester? (true/false): ");
        boolean completed = sc.nextBoolean();

        System.out.print("Enter student's grade: ");
        double grade = sc.nextDouble();

        if (grade >= 3.5) {
            if (completed == true) {
                System.out.println("Student gets a medal.");
            }
            else {
                System.out.println("Semester not completed.");
            }
        }
        else {
            System.out.println("Student does not qualify for medal.");
        }

        sc.close();
    }
}