import java.util.Scanner;
public class Fibonacci2{
    static void printFibonacci(int n){ 
	int x=0;
	int y=1;
	for (int i = 0; i < n; i++){
	    System.out.print (x + ",");
	    int next = x + y;
	    x=y;
	    y=next;
	    }
	}
    public static void main(String[] args){
	Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");

        int n = scanner.nextInt();

        System.out.println("Fibonacci Series:");

        printFibonacci(n);

        scanner.close();
    }
}