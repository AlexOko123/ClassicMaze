import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GameStateTest {
    private GameState state;

    @BeforeEach
    void start() {
        state = new GameState();
        state.startGame();
    }

    @Test
    void newGameHasThreeLivesAndNoScore() {
        assertEquals(3, state.getLives());
        assertEquals(0, state.getScore());
        assertTrue(state.isPlaying());
    }

    @Test
    void thirdDeathEndsTheGame() {
        assertTrue(state.pacmanDeath());
        assertTrue(state.pacmanDeath());
        assertFalse(state.pacmanDeath());
        assertEquals(Constants.GAME_OVER, state.getCurrentState());
    }

    @Test
    void crossingTenThousandPointsGivesOneExtraLife() {
        state.addScore(9_990);
        assertEquals(3, state.getLives());
        state.addScore(Constants.DOT_SCORE);
        assertEquals(4, state.getLives());
    }

    @Test
    void pauseTogglesBackToPlaying() {
        state.togglePause();
        assertTrue(state.isPaused());
        state.togglePause();
        assertTrue(state.isPlaying());
    }
}
