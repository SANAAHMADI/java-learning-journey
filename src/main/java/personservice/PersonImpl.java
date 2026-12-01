package personservice;
import java.util.*;

public class PersonImpl implements PersonService {

    private final Scanner scanner = new Scanner(System.in);
    private final ArrayList<Person> people = new ArrayList<>();
    private final int n;

    public PersonImpl(int n) {

        this.n = n;

        for (int i = 0; i < n; i++) {

            people.add(new Person());
        }
    }

    @Override
    public ArrayList<Person> setName() {

        for (int i = 0; i < n; i++) {

        System.out.print("Enter name: ");
        people.get(i).setName(scanner.next());

        }
        return people;
    }

    @Override
    public ArrayList<Person> setAge() {

        for (int i = 0; i < n; i++) {

            System.out.print("Enter age: ");
            people.get(i).setAge(scanner.nextInt());

        }
        return people;
    }

    //    public void setPersonInfo() {
//
//        for (int i = 0; i < n; i++) {
//
//        Person person = new Person();
//
//        System.out.print("Enter name: ");
//        person.setName(scanner.next());
//
//        System.out.print("Enter age: ");
//        person.setAge(scanner.nextInt());
//
//        people.add(person);
//
//        }
//
//    }

    @Override
    public void print() {

        System.out.println("Person Information: ");

        Map<String, Integer> map = new LinkedHashMap<>();

        for (Person person : people) {

            map.put(person.getName(), person.getAge());
        }

        int index = 1;
        for (Map.Entry<String,Integer> entry : map.entrySet()){
            System.out.println("person" + index + ":" + entry.getKey() + "," + entry.getValue());
            index++;
        }
//       این مدلی هم میشد نوشت ولی زیر for یه خط نارنجی داشت که تبدیلش کرد به کد بالایی.
//        for (int i = 0; i < people.size(); i++) {
//
//            Person person = people.get(i);
//            map.put(person.getName(), person.getAge());
//
//        }

//        System.out.println(map);
    }
}
