package personservice;
import java.util.*;

public class PersonImpl implements PersonService {

    private final Scanner scanner = new Scanner(System.in);
    private final ArrayList<Person> people = new ArrayList<>();
    private final int n;

    public PersonImpl(int n) {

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

        for (Person person : people) {

            map.put(person.getName(), person.getAge());

        }
//       این مدلی هم میشد نوشت ولی زیر for یه خط نارنجی داشت که تبدیلش کرد به کد بالایی.
//        for (int i = 0; i < people.size(); i++) {
//
//            Person person = people.get(i);
//            map.put(person.getName(), person.getAge());
//
//        }

        System.out.println(map);
    }
}
