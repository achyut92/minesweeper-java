import java.util.Scanner;

public class Console {

    private final Scanner scanner = new Scanner(System.in);

    public int promptInt(String s) {
        System.out.print(s);
        while (!scanner.hasNextLine()) {
            scanner.next();
            System.out.print("Please enter a valid number: ");
        }
        String intStr = scanner.nextLine();
        return Integer.valueOf(intStr);
    }

    public String promptString(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    public void displayField(Field field, boolean revealMines) {
        int size = field.getSize();
        System.out.print("   ");
        for (int col = 1; col <= size; col++) {
            System.out.printf("%2d ", col);
        }
        System.out.println();
        for (int r = 0; r < size; r++) {
            char rowLabel = (char) ('A' + r);
            System.out.printf("%2c ", rowLabel);
            for (int c = 0; c < size; c++) {
                Cell cell = field.getCell(r, c);
                if (!cell.isRevealed()) {
                    System.out.print(" _ ");
                } else if (cell.isMine()) {
                    System.out.print(revealMines ? " * " : " _ ");
                } else {
                    System.out.print(" " + cell.getAdjacentMines() + " ");
                }
            }
            System.out.println();
        }
    }
}
