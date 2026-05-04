import java.util.* ;
class Power{
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

        System.out.print("Enter base number: ");
        int base = sc.nextInt();

        System.out.print("Enter power: ");
        int power = sc.nextInt();

        int result = calculatePower(base, power);

        System.out.println("Result: " + result);
	}
	 public static int calculatePower(int base, int power) {
        int result = 1;

        for (int i = 1; i <= power; i++) {
            result *= base;
        }

        return result;
    }
}