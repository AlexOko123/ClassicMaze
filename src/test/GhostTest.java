import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class GhostTest {
    private static Ghost ghostAt(Maze node) {
        return new Ghost(0, node, node, Color.RED);
    }

    @Test
    void ghostCatchesPacmanOnlyWhenClose() {
        Ghost ghost = ghostAt(new Maze(100, 100));
        assertTrue(ghost.isCollidingWith(new Vector(110, 100)));
        assertFalse(ghost.isCollidingWith(new Vector(150, 100)));
    }

    @Test
    void frightenedGhostIsEatenInsteadOfCatchingPacman() {
        Ghost ghost = ghostAt(new Maze(100, 100));
        ghost.frighten();
        assertFalse(ghost.collideWithPacman());
        assertEquals(Constants.EATEN, ghost.getBehavior());
    }

    @Disabled("Known bug: respawn() keeps the old target node, so the ghost jumps back there")
    @Test
    void respawnedGhostStaysAtItsStart() {
        MazeGroup group = new MazeGroup(new char[][] {"+.+".toCharArray()});
        Maze start = group.getNodeList().get(0);
        Ghost ghost = new Ghost(0, start, group.getNodeList().get(2), Color.RED);
        Pacman pacman = new Pacman(group.getNodeList().get(2));
        ghost.update(0.02, pacman);   // picks a target away from the start
        ghost.respawn();
        ghost.update(0.02, pacman);
        assertEquals(start.getPosition(), ghost.getPosition());
    }
}
