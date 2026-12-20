import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Census {
    private List<Person> people = new ArrayList<Person>();

    public void addPerson(Person person) {
        people.add(person);
    }

    public boolean removePerson(Person person) {
        return people.remove(person);
    }

    public int countPeople() {
        return people.size();
    }

    public int countMales() {
        int males = 0;
        for (Person p : people) {
            if (p.isMale()) {
                males++;
            }
        }
        return males;
    }

    public int countFemales() {
        return countPeople() - countMales();
    }

    public void sortOnAge() {
        Collections.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return Integer.compare(p1.getAge(), p2.getAge());
            }
        });
    }

    public void sortOnHeight() {
        Collections.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return Integer.compare(p1.getHeight(), p2.getHeight());
            }
        });
    }

    public void sortOnGender() {
        Collections.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return Boolean.compare(p1.isMale(), p2.isMale());
            }
        });
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Person p : people) {
            sb.append(p).append("\n");
        }
        return sb.toString();
    }
}
