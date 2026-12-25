import static org.junit.jupiter.api.Assertions.*;

import java.awt.event.KeyEvent;
import javax.swing.JPanel;
import org.junit.jupiter.api.Test;

class MazeMovementTest {
    // A short corridor: two junctions with one pellet between them, walled in.
    private static final char[][] CORRIDOR = {
        "XXXXX".toCharArray(),
        "X+.+X".toCharArray(),
        "XXXXX".toCharArray()
    };

    private static void press(Pacman pacman, int keyCode) {
        pacman.keyPressed(new KeyEvent(new JPanel(), KeyEvent.KEY_PRESSED, 0, 0,
                keyCode, KeyEvent.CHAR_UNDEFINED));
    }

    // Run small time steps, like the game loop does.
    private static void run(Pacman pacman, int frames) {
        for (int i = 0; i < frames; i++) pacman.update(0.02);
    }

    @Test
    void neighbouringNodesAreLinkedBothWays() {
        MazeGroup group = new MazeGroup(CORRIDOR);
        Maze left = group.getNodeList().get(0);
        Maze middle = group.getNodeList().get(1);
        assertSame(middle, left.getNeighbor(Constants.RIGHT));
        assertSame(left, middle.getNeighbor(Constants.LEFT));
        assertNull(left.getNeighbor(Constants.UP));
    }

    @Test
    void wallBlocksAConnection() {
        MazeGroup group = new MazeGroup(new char[][] {"+X+".toCharArray()});
        assertNull(group.getNodeList().get(0).getNeighbor(Constants.RIGHT));
    }

    @Test
    void pelletsAreCreatedOnlyOnPathTiles() {
        assertEquals(1, new MazeGroup(CORRIDOR).getPellets().size());
    }

    @Test
    void pacmanStopsAtTheEndOfACorridor() {
        MazeGroup group = new MazeGroup(CORRIDOR);
        Pacman pacman = new Pacman(group.getNodeList().get(0));
        press(pacman, KeyEvent.VK_RIGHT);
        run(pacman, 100);
        assertEquals(group.getNodeList().get(2).getPosition(), pacman.getPosition());
    }

    @Test
    void pacmanCannotMoveIntoAWall() {
        MazeGroup group = new MazeGroup(CORRIDOR);
        Pacman pacman = new Pacman(group.getNodeList().get(0));
        press(pacman, KeyEvent.VK_UP);
        run(pacman, 50);
        assertEquals(group.getNodeList().get(0).getPosition(), pacman.getPosition());
    }
}
