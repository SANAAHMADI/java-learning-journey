import fibonacciservice.FibonacciArrayListService;
import fibonacciservice.FibonacciArrayService;
import fibonacciservice.FibonacciLinkedListService;
import fibonacciservice.FibonacciService;

import java.util.Scanner;

public class FibonacciApp {
    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);
        FibonacciService fibonacciLinkedListService = new FibonacciLinkedListService();
        FibonacciService fibonacciArrayListService = new FibonacciArrayListService();
        FibonacciService fibonacciArrayService = new FibonacciArrayService();

        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
        fibonacciArrayListService.printFibonacci(n);
        fibonacciLinkedListService.printFibonacci(n);
        fibonacciArrayService.printFibonacci(n);

        scanner.close();

    }
}
