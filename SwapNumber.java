import java.util.Scanner ;

class SwapNumber{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        System.out.println("\nBefore Swapping:");
        System.out.println("Number 1: " + num1);
        System.out.println("Number 2: " + num2);

        // Swapping using temp variable
        int temp = num1;
        num1 = num2;
        num2 = temp;

        System.out.println("\nAfter Swapping:");
        System.out.println("Number 1: " + num1);
        System.out.println("Number 2: " + num2);

	}
}