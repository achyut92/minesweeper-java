public class Main {
    public static void main(String[] args) {
        Console console = new Console();
        int maxFieldSize = 20;
        int size;
        do {
            size = console.promptInt("Enter field size (max " + maxFieldSize + "): ");
            if (size > maxFieldSize) {
                System.out.println("Field is too big! Please enter " + maxFieldSize + " or fewer.");
            }
        } while (size > maxFieldSize);

        int maxMines = (int) Math.floor(size * size * 0.35);

        int mines;
        do {
            mines = console.promptInt("Enter number of mines (max " + maxMines + "): ");
            if (mines > maxMines) {
                System.out.println("Too many mines! Please enter " + maxMines + " or fewer.");
            }
        } while (mines > maxMines);

        Field field = new Field(size, mines);
        Game game = new Game(field, console);
        game.start();
    }
}
