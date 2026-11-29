import java.util.Scanner;
import java.util.Arrays;
import java.util.ArrayList;

public class Fibonacci{

    static int[] fibonacciArray(int n){ 

        int[] fibArrayNm = new int[n];

	    int x = 0;
	    int y = 1;

        for (int i = 0; i < n; i++) {

            fibArrayNm[i] = x;

            int next = x + y;
	        x = y;
	        y = next;

        }

        return fibArrayNm;
    }

    static ArrayList<Integer> fibonacciArrayList(int n){ 

        ArrayList<Integer> fibArrayListNm = new ArrayList<>();

	    int x = 0;
	    int y = 1;

        for (int i = 0; i < n; i++) {

            fibArrayListNm.add(x);

            int next = x + y;
	        x = y;
	        y = next;

        }

        return fibArrayListNm;
    }


    static void printFibonacciArray(int n){ 

        System.out.println("Array Fibonacci Series:");

        int[] array = fibonacciArray(n);
        System.out.println(Arrays.toString(array));

    }

    static void printFibonacciArrayList(int n){ 

        System.out.println("Array List Fibonacci Series:");

        ArrayList<Integer> arrayList = fibonacciArrayList(n);
        System.out.println(arrayList);;

    }

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");

        int n = scanner.nextInt();

        printFibonacciArray(n);
        
        printFibonacciArrayList(n);

        scanner.close();
    }

}