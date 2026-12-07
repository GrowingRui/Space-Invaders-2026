package space_invaders.spritesNegra;

import main.Commons;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import space_invaders.sprites.Player;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerTest {

    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player();
    }

    private void setPlayerDx(int dx) throws Exception {
        Field field = player.getClass().getSuperclass().getDeclaredField("dx");
        field.setAccessible(true);
        field.setInt(player, dx);
    }

    private int getPlayerDx() throws Exception {
        Field field = player.getClass().getSuperclass().getDeclaredField("dx");
        field.setAccessible(true);
        return field.getInt(player);
    }

    private KeyEvent crearKeyEvent(int id, int keyCode) {
        Component component = new JPanel();
        return new KeyEvent(component, id, System.currentTimeMillis(), 0, keyCode, KeyEvent.CHAR_UNDEFINED);
    }

    // ==================== PRUEBAS DEL MÉTODO act() ====================
    private static final int LIMITE_IZQ = Commons.BORDER_LEFT;                              // 5
    private static final int LIMITE_DER = Commons.BOARD_WIDTH - 2 * Commons.PLAYER_WIDTH;   // 328

    @Test
    public void testBVT1_XMinimoDxNegativo() throws Exception {
        player.setX(LIMITE_IZQ);
        setPlayerDx(-2);
        player.act();
        assertEquals(LIMITE_IZQ, player.getX());
    }

    @Test
    public void testBVT2_XMinimoMasDosDxNegativo() throws Exception {
        player.setX(LIMITE_IZQ + 2);
        setPlayerDx(-2);
        player.act();
        assertEquals(LIMITE_IZQ, player.getX());
    }

    @Test
    public void testBVT3_XCentroDxNegativo() throws Exception {
        player.setX(179);
        setPlayerDx(-2);
        player.act();
        assertEquals(177, player.getX());
    }

    @Test
    public void testBVT4_XMaximoMenosDosDxPositivo() throws Exception {
        player.setX(LIMITE_DER - 2);
        setPlayerDx(2);
        player.act();
        assertEquals(LIMITE_DER, player.getX());
    }

    @Test
    public void testBVT5_XMaximoDxPositivo() throws Exception {
        player.setX(LIMITE_DER);
        setPlayerDx(2);
        player.act();
        assertEquals(LIMITE_DER, player.getX());
    }

    // ==================== PRUEBAS DEL MÉTODO keyPressed(KeyEvent) ====================

    @Test
    public void testKP1_TeclaIzquierda() throws Exception {
        setPlayerDx(0);
        player.keyPressed(crearKeyEvent(KeyEvent.KEY_PRESSED, KeyEvent.VK_LEFT));
        assertEquals(-2, getPlayerDx());
    }

    @Test
    public void testKP2_TeclaDerecha() throws Exception {
        setPlayerDx(0);
        player.keyPressed(crearKeyEvent(KeyEvent.KEY_PRESSED, KeyEvent.VK_RIGHT));
        assertEquals(2, getPlayerDx());
    }

    @Test
    public void testKP3_TeclaEspacio() throws Exception {
        setPlayerDx(0);
        player.keyPressed(crearKeyEvent(KeyEvent.KEY_PRESSED, KeyEvent.VK_SPACE));
        assertEquals(0, getPlayerDx());
    }

    // ==================== PRUEBAS DEL MÉTODO keyReleased(KeyEvent) ====================

    @Test
    public void testKR1_TeclaIzquierdaLiberada() throws Exception {
        setPlayerDx(-2);
        player.keyReleased(crearKeyEvent(KeyEvent.KEY_RELEASED, KeyEvent.VK_LEFT));
        assertEquals(0, getPlayerDx());
    }

    @Test
    public void testKR2_TeclaDerechaLiberada() throws Exception {
        setPlayerDx(2);
        player.keyReleased(crearKeyEvent(KeyEvent.KEY_RELEASED, KeyEvent.VK_RIGHT));
        assertEquals(0, getPlayerDx());
    }

    @Test
    public void testKR3_TeclaEspacioLiberada() throws Exception {
        setPlayerDx(2);
        player.keyReleased(crearKeyEvent(KeyEvent.KEY_RELEASED, KeyEvent.VK_SPACE));
        assertEquals(2, getPlayerDx());
    }

    // ==================== PRUEBAS DEL MÉTODO initPlayer() ====================

    @Test
    public void testINIT1_PosicionInicial() {
        assertEquals(Commons.BOARD_WIDTH / 2, player.getX());
        assertEquals(Commons.GROUND - 10, player.getY());
    }
}