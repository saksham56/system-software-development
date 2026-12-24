public class Menu {
    private static final int MIN_OPTION = 1;

    private static final int MAX_OPTION = 3;

    public void displayMenuOption(int opt) throws InvalidOptionException {
        if (opt < MIN_OPTION || opt > MAX_OPTION) {
            throw new InvalidOptionException("Option " + opt + " is not valid (use 1 to 3)");
        }
        System.out.println("Menu option " + opt + " selected");
    }
}
