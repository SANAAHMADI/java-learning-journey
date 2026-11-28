public class Fibonacci{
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
        int n = 10;
        printFibonacci(n);
    }
}