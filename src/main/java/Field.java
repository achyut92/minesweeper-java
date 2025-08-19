import java.util.Random;

public class Field {
    private final int size;
    private final int totalMines;
    private final Cell[][] grid;
    private int revealedCellsCount;

    public Field(int size, int totalMines) {
        this.size = size;
        this.totalMines = totalMines;
        this.grid = new Cell[size][size];
        this.revealedCellsCount = 0;
        initializeBoard();
    }

    private void initializeBoard() {
        for (int i=0; i<size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = new Cell();
            }
        }
        placeMines();
        calculateAdjacentMines();
    }

    private void placeMines() {
        int mineCount = 0;
        Random random = new Random();
        while (mineCount < totalMines){
            int row = random.nextInt(size);
            int col = random.nextInt(size);
            if (!grid[row][col].isMine()){
                grid[row][col].placeMine();
                mineCount++;
            }
        }
    }

    private void calculateAdjacentMines() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int count = countAdjacentMines(r,c);
                for (int k=0; k<count; k++){
                    grid[r][c].incrementAdjacentMines();
                }
            }
        }
    }

    public int countAdjacentMines(int row, int col) {
        int count = 0;
        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = col - 1; c <= col + 1; c++) {
                if (isValidCell(r,c) && grid[r][c].isMine()) {
                    count++;
                }
            }
        }
        return count;
    }

    private boolean isValidCell(int row, int col) {
        return row >= 0 && col >= 0 && row < size && col < size;
    }

    public boolean revealCell(int row, int col) {
        if (!isValidCell(row, col) || grid[row][col].isRevealed()) {
            return true;
        }

        grid[row][col].reveal();
        revealedCellsCount++;

        if (grid[row][col].isMine()) {
            return false;
        }

        if (grid[row][col].getAdjacentMines() == 0) {
            for (int r = row - 1; r < row + 1; r++) {
                for (int c = col - 1; c < col + 1; c++) {
                    if (!(r == row && c == col)) {
                        revealCell(r,c);
                    }
                }
            }
        }
        return true;
    }

    public boolean hasWon() {
        return revealedCellsCount == size * size - totalMines;
    }

    public int getSize() {
        return size;
    }

    public Cell getCell(int row, int col) {
        return grid[row][col];
    }
}
