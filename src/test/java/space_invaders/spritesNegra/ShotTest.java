package space_invaders.spritesNegra;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Shot;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ShotTest {

    private static final int H_SPACE = 6;
    private static final int V_SPACE = 1;

    // Comprueba la posición esperada (x + H_SPACE, y - V_SPACE)
    private void comprobar(int x, int y) {
        Shot shot = new Shot(x, y);
        assertAll(
                () -> assertEquals(x + H_SPACE, shot.getX(), "x"),
                () -> assertEquals(y - V_SPACE, shot.getY(), "y")
        );
    }

    // ==================== EJE X (y = 280) ====================

    @Test
    @DisplayName("SHOT-1: Nominal (150, 280 -> 156, 279)")
    public void testShot1Nominal() { comprobar(150, 280); }

    @Test
    @DisplayName("SHOT-2: x = min (5, 280 -> 11, 279)")
    public void testShot2XMin() { comprobar(5, 280); }

    @Test
    @DisplayName("SHOT-3: x = min + 1 (6, 280 -> 12, 279)")
    public void testShot3XMinMasUno() { comprobar(6, 280); }

    @Test
    @DisplayName("SHOT-4: x = max - 1 (327, 280 -> 333, 279)")
    public void testShot4XMaxMenosUno() { comprobar(327, 280); }

    @Test
    @DisplayName("SHOT-5: x = max (328, 280 -> 334, 279)")
    public void testShot5XMax() { comprobar(328, 280); }

    // ==================== EJE Y (x = 151) ====================

    @Test
    @DisplayName("SHOT-6: y = min (151, 0 -> 157, -1)")
    public void testShot6YMin() { comprobar(151, 0); }

    @Test
    @DisplayName("SHOT-7: y = min + 1 (151, 1 -> 157, 0)")
    public void testShot7YMinMasUno() { comprobar(151, 1); }

    @Test
    @DisplayName("SHOT-8: y = max - 1 (151, 276 -> 157, 275)")
    public void testShot8YMaxMenosUno() { comprobar(151, 276); }

    @Test
    @DisplayName("SHOT-9: y = max (151, 280 -> 157, 279)")
    public void testShot9YMax() { comprobar(151, 280); }
}