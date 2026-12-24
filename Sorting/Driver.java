public class Driver {
    public static void main(String[] args) {
        Census census = new Census();
        Person ram = new Person(170, 25, true);
        census.addPerson(ram);
        census.addPerson(new Person(160, 30, false));
        census.addPerson(new Person(182, 19, true));
        census.addPerson(new Person(155, 42, false));
        census.addPerson(new Person(175, 35, true));

        System.out.println("People: " + census.countPeople()
                + ", males: " + census.countMales()
                + ", females: " + census.countFemales());

        System.out.println("Removed Ram? " + census.removePerson(ram));
        System.out.println("Removed Ram again? " + census.removePerson(ram));
        System.out.println("People now: " + census.countPeople());

        census.sortOnAge();
        System.out.println("\nSorted on age:\n" + census);
        census.sortOnHeight();
        System.out.println("Sorted on height:\n" + census);
        census.sortOnGender();
        System.out.println("Sorted on gender:\n" + census);
    }
}
