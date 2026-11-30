package nameageservice;
import java.util.*;

public class GetNameAgeService implements NameAgeService {

    private final Scanner scanner = new Scanner(System.in);
    private final ArrayList<Person> people = new ArrayList<>();
    private final int n;

    public GetNameAgeService(int n) {
        this.n = n;
    }

    public void setPersonInfo() {

        for (int i = 0; i < n; i++) {
        Person person = new Person();

        System.out.print("Enter name: ");
        person.setName(scanner.next());

        System.out.print("Enter age: ");
        person.setAge(scanner.nextInt());

        people.add(person);
        }

    }

    @Override
    public void print() {

        System.out.print("Person Information: ");

        Map<String, Integer> map = new LinkedHashMap<>();

        for (Person person: people){

            map.put(person.getName(),person.getAge());

        }

        System.out.println(map);
    }
}
