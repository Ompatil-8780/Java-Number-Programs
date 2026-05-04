import java.util.*;

class EvenOdd{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in) ;
		System.out.print("Enter the number : ");
		int num = sc.nextInt();

		if(num<0){
			System.out.println("Invalid number");
		}else if(num % 2 == 0){
			System.out.println(num + " is Even");
		}else{
			System.out.println(num + " is Odd");
		}
	}
}