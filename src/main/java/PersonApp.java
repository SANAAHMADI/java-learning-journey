import personservice.PersonImpl;
import personservice.PersonService;

import java.util.Scanner;

public class PersonApp {
    public static void main (String[] args){

        System.out.print("Enter a number: ");

        Scanner scanner = new Scanner(System.in);
        int n =scanner.nextInt();

        PersonService personService = new PersonImpl(n);

//        personService.setPersonInfo();
        personService.setName();
        personService.setAge();
        personService.print();

    }
}