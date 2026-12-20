import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class NameManager {
    private static final int MAX_LENGTH = 15;

    private List<String> names = new ArrayList<String>();

    public void addName(String name) {
        names.add(name);
    }

    public void printNames() {
        for (String name : names) {
            System.out.println(name);
        }
        System.out.println("----");
    }

    public void removeLongNames() {
        Iterator<String> it = names.iterator();
        while (it.hasNext()) {
            if (it.next().length() > MAX_LENGTH) {
                it.remove();
            }
        }
    }
}
