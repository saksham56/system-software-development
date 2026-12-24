public class NumberGrid {
    public void output(int range) {
        for (int row = 1; row <= range; row++) {
            for (int col = 1; col <= range; col++) {
                System.out.print(row + "\t");
            }
            System.out.println();
        }
    }
}
