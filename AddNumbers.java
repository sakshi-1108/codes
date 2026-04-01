

import java.util.Scanner; // यही line बहुत जरूरी है!

class AddNumbers {
    public static void main(String args[]) {
        int a, b, sum;

        System.out.println("Enter two numbers");

        Scanner scan = new Scanner(System.in); // अब error नहीं आएगा
        a = scan.nextInt();
        b = scan.nextInt();

        sum = a + b;

        System.out.println("Sum of a and b is " + sum);
    }
}
