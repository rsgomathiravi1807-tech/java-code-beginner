
import java.util.Scanner;

class Oddeven {

    public static void main(String[] args) {
        Scanner Scan = new Scanner(System.in);
        System.out.print("Enter Number");
        int num = Scan.nextInt();
        if (num % 2 == 0) {
            System.out.print("The number is even");
        } else {
            System.out.print("The number is odd");
        }
    }

}
