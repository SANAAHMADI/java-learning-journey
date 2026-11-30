package nameageservice;
import java.util.*;

import static java.util.Collections.list;

public class GetNameAgeService implements NameAgeService {

    private final Scanner scanner = new Scanner(System.in);
    private final List<String> names = new ArrayList<>();
    private final List<Integer> ages = new ArrayList<>();

    public  List<String> getName() {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter 10 names: ");

        for (int i = 0; i<10; i++){

            System.out.print("Name" + (i+1) + ":");
            names.add(scanner.next());

        }

        return names;

    }

    public List<Integer> getAge () {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter 10 ages: ");

        for (int i = 0; i<10; i++){

            System.out.print("Age" + (i+1) + ":");
            ages.add(scanner.nextInt());

        }

        scanner.close();

        return ages;
    }

    @Override
    public void print() {

        System.out.print("Name And Age Dictionry: ");

        Map<String, Integer> map = new LinkedHashMap<>();

        for (int i = 0; i<10; i++){

            map.put(names.get(i),ages.get(i));

        }

        System.out.println(map);
    }
}
