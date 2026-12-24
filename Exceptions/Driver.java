public class Driver {
    public static void main(String[] args) {
        ArrayProcessor ap = new ArrayProcessor();
        int len = ap.getArrayLength(new String[] {"one", "two", "three"});
        System.out.println("Array length is " + len);
        System.out.println("Empty array length is " + ap.getArrayLength(new Object[0]));

        Menu menu = new Menu();
        int[] tests = {1, 2, 3, 0, 4, -5};
        for (int opt : tests) {
            try {
                menu.displayMenuOption(opt);
            } catch (InvalidOptionException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
