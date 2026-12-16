import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Labeled;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Tests the functionality of the Towers of Hanoi game.
 * Tests disk properties, disk comparisons, JavaFX initialization,
 * the starting screen, and minimum move calculations.
 *
 * @author KDX-Batch
 * @author kavinb-492
 */
public class GameTester {

    // ---------- Disk tests ----------

    /**
     * Tests whether a Disk correctly stores its length.
     */
    @Test
    public void diskRemembersItsLength() {
        Disk disk = new Disk(200, Color.RED);
        assertEquals(200, disk.getLength());
    }

    /**
     * Tests whether a Disk correctly stores its color.
     */
    @Test
    public void diskRemembersItsColor() {
        Disk disk = new Disk(200, Color.RED);
        assertEquals(Color.RED, disk.getColor());
    }

    /**
     * Tests whether all disks have a height of 50 pixels,
     * regardless of their length.
     */
    @Test
    public void everyDiskIs50PixelsTall() {
        Disk small = new Disk(100, Color.RED);
        Disk big = new Disk(400, Color.BLUE);
        assertEquals(50, small.getHeight());
        assertEquals(50, big.getHeight());
    }

    /**
     * Tests whether smaller disks are considered smaller than
     * larger disks when using the compareTo method.
     */
    @Test
    public void smallerDiskComesBeforeBiggerDisk() {
        Disk small = new Disk(100, Color.RED);
        Disk big = new Disk(300, Color.BLUE);

        // A small disk can go on a big disk, but not the other way around
        assertTrue(small.compareTo(big) < 0);
        assertTrue(big.compareTo(small) > 0);
    }

    /**
     * Tests whether two disks with the same length are considered equal
     * by the compareTo method, regardless of their colors.
     */
    @Test
    public void sameSizeDisksAreEqual() {
        Disk first = new Disk(150, Color.RED);
        Disk second = new Disk(150, Color.GREEN);
        assertEquals(0, first.compareTo(second));
    }

    /**
     * Tests whether disks can be sorted in ascending order
     * according to their lengths using compareTo.
     */
    @Test
    public void disksCanBeSortedBySize() {
        Disk[] disks = {
                new Disk(300, Color.RED),
                new Disk(100, Color.GREEN),
                new Disk(200, Color.BLUE)
        };
        java.util.Arrays.sort(disks); // uses compareTo

        assertEquals(100, disks[0].getLength());
        assertEquals(200, disks[1].getLength());
        assertEquals(300, disks[2].getLength());
    }

    // ---------- Game tests ----------

    /**
     * Initializes the JavaFX toolkit before running tests
     * that require JavaFX components.
     */
    @BeforeAll
    public static void startJavaFx() {
        try {
            Platform.startup(() -> { });
        } catch (IllegalStateException alreadyStarted) {
            // JavaFX is already running
        }
    }

    /**
     * Opens a new game window and clicks the specified buttons
     * in the order they are provided.
     *
     * @param buttonsToClick the text of the buttons to click
     * @return the Stage containing the game window
     * @throws InterruptedException if the thread is interrupted
     */
    private Stage openGame(String... buttonsToClick) throws InterruptedException {
        Stage[] stage = new Stage[1];
        CountDownLatch done = new CountDownLatch(1);

        Platform.runLater(() -> {
            stage[0] = new Stage();
            new Game().start(stage[0]);
            for (String text : buttonsToClick) {
                findButton(stage[0], text).fire();
            }
            done.countDown();
        });

        done.await(5, TimeUnit.SECONDS);
        return stage[0];
    }

    /**
     * Searches the main scene for a Button with the specified text.
     *
     * @param stage the Stage containing the game
     * @param text the text displayed on the desired button
     * @return the matching Button, or null if no matching button exists
     */
    private Button findButton(Stage stage, String text) {
        for (Node node : stage.getScene().getRoot().getChildrenUnmodifiable()) {
            if (node instanceof Button && ((Button) node).getText().equals(text)) {
                return (Button) node;
            }
        }
        return null;
    }

    /**
     * Checks whether a Button or Label with the specified text
     * is present in the main scene.
     *
     * @param stage the Stage containing the game
     * @param text the text to search for
     * @return true if a matching Button or Label exists, false otherwise
     */
    private boolean isOnScreen(Stage stage, String text) {
        for (Node node : stage.getScene().getRoot().getChildrenUnmodifiable()) {
            if (node instanceof Labeled && ((Labeled) node).getText().equals(text)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Tests whether the starting screen displays the correct title,
     * starting prompt, disk selection buttons, and Start button.
     *
     * @throws InterruptedException if the JavaFX thread is interrupted
     */
    @Test
    public void startScreenShowsPromptAndButtons() throws InterruptedException {
        Stage stage = openGame();

        assertEquals("Towers of Hanoi in Java", stage.getTitle());
        assertTrue(isOnScreen(stage, "Choose an amount of disks."));
        assertTrue(isOnScreen(stage, "2"));
        assertTrue(isOnScreen(stage, "9"));
        assertTrue(isOnScreen(stage, "Start"));
    }

    /**
     * Tests whether selecting three disks displays the correct
     * minimum number of moves and initializes the move counter.
     *
     * @throws InterruptedException if the JavaFX thread is interrupted
     */
    @Test
    public void choosingThreeDisksShowsMinimumOfSevenMoves() throws InterruptedException {
        Stage stage = openGame("3", "Start");

        // 3 disks need at least 2^3 - 1 = 7 moves
        assertTrue(isOnScreen(stage, "Minimum moves: 7"));
        assertTrue(isOnScreen(stage, "Your moves: 0"));
    }
}