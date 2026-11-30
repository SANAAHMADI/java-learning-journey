import nameageservice.GetNameAgeService;
import nameageservice.NameAgeService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NameApp {
    public static void main (String[] args){
        System.out.print("Enter a number: ");

        Scanner scanner = new Scanner(System.in);
        int n =scanner.nextInt();

        NameAgeService getNameAgeService = new GetNameAgeService(n);

        getNameAgeService.setPersonInfo();
        getNameAgeService.print();



    }
}