import java.util.Scanner;

public class ArmstrongNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int num = sc.nextInt();

        if (isArmstrong(num)) {
            System.out.println(num + " is an Armstrong Number");
        } else {
            System.out.println(num + " is Not an Armstrong Number");
        }

        sc.close();
    }

    public static boolean isArmstrong(int num) {
        int original = num;
        int sum = 0;
        int count = countDigits(num);

        while (num != 0) {
            int digit = num % 10;
            sum += power(digit, count);
            num /= 10;
        }

        return sum == original;
    }

    public static int countDigits(int num) {
        int count = 0;

        while (num != 0) {
            num /= 10;
            count++;
        }

        return count;
    }

    public static int power(int num, int power) {
        int result = 1;

        while (power > 0) {
            result *= num;
            power--;
        }

        return result;
    }
}