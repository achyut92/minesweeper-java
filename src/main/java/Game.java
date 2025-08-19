public class Game {

    private final Field field;
    private final Console console;
    public Game(Field field, Console console) {
        this.field = field;
        this.console = console;
    }

    public void start() {
        boolean running = true;
        while (running) {
            console.displayField(field, false);

            String move = console.promptString("Enter cell (e.g., A2): ").toUpperCase().trim();
            if (!isValidMoveFormat(move)) {
                System.out.println("Invalid format. Please use format like A2.");
                continue;
            }

            char rowChar = move.charAt(0);
            int row = rowChar - 'A';
            int col;
            try {
                col = Integer.parseInt(move.substring(1)) - 1; // convert to 0-based index
            } catch (NumberFormatException e) {
                System.out.println("Invalid column number.");
                continue;
            }

            if (row < 0 || row >= field.getSize() || col < 0 || col >= field.getSize()) {
                System.out.println("Out of bounds. Try again.");
                continue;
            }

            boolean safe = field.revealCell(row, col);
            if (!safe) {
                console.displayField(field, true);
                System.out.println("Boom! You hit a mine. Game Over.");
                break;
            }
            if (field.hasWon()) {
                console.displayField(field, true);
                System.out.println("Congratulations! You won!");
                break;
            }
            int adjacentMineCount = field.countAdjacentMines(row, col);
            System.out.println("This square contains " + adjacentMineCount + " adjacent mines.");
        }
    }

    private boolean isValidMoveFormat(String move) {
        return move.length() >= 2 && Character.isLetter(move.charAt(0)) && Character.isDigit(move.charAt(1));
    }
}
