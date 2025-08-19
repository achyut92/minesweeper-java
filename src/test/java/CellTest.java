import org.junit.Test;

import static org.junit.Assert.*;

public class CellTest {

    @Test
    public void testCellMineState() {
        Cell cell = new Cell();
        assertFalse(cell.isMine());
        cell.placeMine();
        assertTrue(cell.isMine());
    }

    @Test
    public void testCellAdjacentMine() {
        Cell cell = new Cell();
        cell.incrementAdjacentMines();
        cell.incrementAdjacentMines();
        assertEquals(2, cell.getAdjacentMines());
    }
}
