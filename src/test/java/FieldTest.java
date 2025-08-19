import org.junit.Test;

import static org.junit.Assert.*;

public class FieldTest {

    @Test
    public void testRevealMineCell() {
        Field field = new Field(3, 0); // start with no mines
        field.getCell(1, 1).placeMine(); // place mine manually
        boolean result = field.revealCell(1, 1);
        assertFalse(result); // should return false because it's a mine
    }

    @Test
    public void testMineCountOnField() {
        int size = 5;
        int mines = 5;
        Field field = new Field(size, mines);
        int actualMines = 0;

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (field.getCell(r, c).isMine()) {
                    actualMines++;
                }
            }
        }

        assertEquals(mines, actualMines);
    }

    @Test
    public void testCountAdjacentMine() {
        Field field = new Field(3, 0); // start with no mines
        field.getCell(1, 1).placeMine(); // place mine manually
        field.getCell(2, 2).placeMine();
        int adjacentMineCount = field.countAdjacentMines(1,0);
        assertEquals(1, adjacentMineCount);
        adjacentMineCount = field.countAdjacentMines(1,2);
        assertEquals(2, adjacentMineCount);
    }
}
