public class Cell {
    private boolean mine;
    private boolean revealed;
    private int adjacentMines;

    public Cell() {
        this.mine = false;
        this.revealed = false;
        this.adjacentMines = 0;
    }

    public boolean isMine() {
        return mine;
    }

    public void placeMine() {
        this.mine = true;
    }

    public boolean isRevealed() {
        return revealed;
    }

    public void reveal() {
        this.revealed = true;
    }

    public int getAdjacentMines() {
        return adjacentMines;
    }

    public void setAdjacentMines(int adjacentMines) {
        this.adjacentMines = adjacentMines;
    }

    public void incrementAdjacentMines() {
        this.adjacentMines++;
    }
}
