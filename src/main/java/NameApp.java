import nameageservice.GetNameAgeService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NameApp {
    public static void main (String[] args){

        GetNameAgeService getNameAgeService = new GetNameAgeService();
        getNameAgeService.getName();
        getNameAgeService.getAge();
        getNameAgeService.print();



    }
}