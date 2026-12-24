public class Driver {
    public static void main(String[] args) {
        NameManager manager = new NameManager();
        manager.addName("M.Mickleson");
        manager.addName("Johnua Taylor Biggs");
        manager.addName("P.Smith");
        manager.addName("Peter Jonathan Smythton");
        manager.addName("P.Thompson");

        manager.printNames();
        manager.removeLongNames();
        manager.printNames();

        NumberSorter sorter = new NumberSorter();
        sorter.sort(new int[] {1, 9, 2, 3, 10, 8, 12, 1, 99, 2, 43, 68, 109, 0});
        sorter.sort(new int[] {1, 2, 3, 4});
        sorter.sort(new int[] {4, 3, 2, 1});

        System.out.println("Descending:");
        sorter.sort(new int[] {1, 9, 2, 3, 10, 8, 12, 1, 99, 2, 43, 68, 109, 0}, false);
        sorter.sort(new int[] {1, 2, 3, 4}, false);
    }
}
