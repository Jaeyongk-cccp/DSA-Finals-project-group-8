import java.util.ArrayList;
import java.util.Stack;

import javafx.animation.Animation;
import javafx.animation.FillTransition;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;
/**
 * Runs the Towers of Hanoi game from start to finish.
 * Chooses the amount of disks, draws them, places them, and displays messages for
 * legal/illegal/finishing moves.
 *
 * @author KDX-Batch
 * @author kavinb-492
 */
public class Game extends Application implements EventHandler<ActionEvent> {
    private Pane mainPane;
    private final Pane diskPane = new Pane();
    private final Label illegalMoveMessage = new Label();
    private final ArrayList<Stack<Disk>> pegs = new ArrayList<>(3);
    private final Button[] buttons = new Button[8];
    private int difference = 0;
    private int moves;
    private int numDisks;
    private int selectedIndex = 0;
    private boolean gameStarted = false;
    private static final Color[] COLORS = {Color.CRIMSON, Color.CHOCOLATE, Color.GOLDENROD, Color.SEAGREEN,
            Color.TEAL, Color.ROYALBLUE, Color.SLATEBLUE, Color.MEDIUMORCHID, Color.SIENNA};
    private final Rectangle[] towerShapes = new Rectangle[3];
    private final FillTransition towerFlash = new FillTransition(
            Duration.millis(350), Color.DARKGREEN, Color.LIMEGREEN);

    private int selectedTower;
    private int pickupTower;
    private Disk heldDisk;
    private boolean spaceHeld;
    private Label moveCounter;

    /**
     * Makes an instance of a game (initializes Stacks for tester class).
     */
    public Game() {
        for (int i = 0; i < 3; i++) {
            pegs.add(new Stack<>());
        }
    }

    /**
     * Controls the pregame, including the starting prompt and disk quantity decision.
     * @param stage the stage for this application which contains the scene that the game plays on
     */
    @Override
    public void start(Stage stage) {
        Label startingPrompt = new Label("Choose an amount of disks.");
        startingPrompt.setFont(new Font(35));
        startingPrompt.setLayoutX(505);
        startingPrompt.setLayoutY(50);
        mainPane = new Pane(startingPrompt);
        Scene scene = new Scene(mainPane, 1500, 900);
        stage.setTitle("Towers of Hanoi in Java");
        stage.setScene(scene);
        stage.show();

        for (int i = 0; i < buttons.length; i++) {
            buttons[i] = new Button("" + (i + 2));
            Button button = buttons[i];
            button.setFont(new Font(25));
            button.setPrefSize(75, 75);
            button.setLayoutX(335 + 100 * i);
            button.setLayoutY(150);
            button.setOnAction(this);
            mainPane.getChildren().add(button);
        }

        for (int i = 0; i < 3; i++) {
            pegs.add(new Stack<>());
        }

        Button startButton = new Button("Start");
        startButton.setFont(new Font(25));
        startButton.setPrefSize(150, 60);
        startButton.setLayoutX(650);
        startButton.setLayoutY(260);
        mainPane.getChildren().add(startButton);

        startButton.setOnAction(event -> {
            gameStarted = true;
            buttons[selectedIndex].fire();
            startButton.setVisible(false);
            startButton.setManaged(false);
            startingPrompt.setVisible(false);
        });

        scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (gameStarted) {
                handleTowerKey(event);
                return;
            }

            switch (event.getCode()) {
                case LEFT:
                    selectDiskButton(Math.floorMod(selectedIndex - 1, buttons.length));
                    break;
                case RIGHT:
                    selectDiskButton((selectedIndex + 1) % buttons.length);
                    break;
                case DOWN:
                    startButton.requestFocus();
                    break;
                case UP:
                    buttons[selectedIndex].requestFocus();
                    break;
                case ENTER:
                    if (startButton.isFocused()) {
                        startButton.fire();
                    } else {
                        buttons[selectedIndex].fire();
                    }
                    break;
                default:
                    return;
            }

            event.consume();
            
        });

        scene.addEventFilter(KeyEvent.KEY_RELEASED, event -> {
            if (event.getCode() == javafx.scene.input.KeyCode.SPACE) {
                spaceHeld = false;
                if (gameStarted) {
                    event.consume();
                }
            }
        });
        selectDiskButton(0);
    }

    /**
     * Controls actions based on what event occurred.
     * @param event the event (click, key press) that occurred
     */
    @Override
    public void handle(ActionEvent event) {
        for (int i = 0; i < buttons.length; i++) { // Make this the else block in the if/else-if/else chain after adding keybinds
            Button button = buttons[i];

            if (button == event.getSource()) {
                if (!gameStarted) {
                    selectDiskButton(i);
                    break;
                }

                illegalMoveMessage.setFont(new Font(50));
                illegalMoveMessage.setLayoutX(645);
                illegalMoveMessage.setLayoutY(100);
                mainPane.getChildren().add(illegalMoveMessage);

                numDisks = Integer.parseInt(button.getText());

                for (int j = 0; j < numDisks; j++) {
                    pegs.get(0).push(new Disk(400 - difference, COLORS[j]));
                    difference += 40;
                }

                for (Button b : buttons) {
                    b.setVisible(false);
                    b.setManaged(false);
                }

                Label minMoveLabel = new Label("Minimum moves: " + ((int) Math.pow(2, numDisks) - 1));
                mainPane.getChildren().add(minMoveLabel);
                minMoveLabel.setFont(new Font(20));
                minMoveLabel.setLayoutY(10);
                minMoveLabel.setLayoutX(10);
                Label currentMoveLabel = new Label("Your moves: " + moves);
                moveCounter = currentMoveLabel;
                mainPane.getChildren().add(currentMoveLabel);
                currentMoveLabel.setFont(new Font(20));
                currentMoveLabel.setLayoutX(10);
                currentMoveLabel.setLayoutY(40);

                for (int j = 0; j < 3; j++) {
                    Rectangle peg = new Rectangle(50, 500);
                    towerShapes[j] = peg;
                    mainPane.getChildren().add(peg);
                    peg.setFill(Color.DARKGRAY);
                    peg.setStroke(Color.BLACK);
                    peg.setStrokeWidth(2.5);
                    peg.setLayoutX(250 + 500 * j);
                    peg.setLayoutY(300);
                }

                mainPane.getChildren().add(diskPane);

                drawDisks();
                selectTower(0);
                break;
            }
        }
    }

    /**
     * Assists in choosing the starting button for the amount of disks using keys.
     * @param index the index of a Button in the Button array
     */
    private void selectDiskButton(int index) {
        buttons[selectedIndex].setStyle("");
        selectedIndex = index;
        buttons[selectedIndex].setStyle("-fx-base: #9ccbff;");
        buttons[selectedIndex].requestFocus();
    }

    /**
     * Draws the visual disk representation of the pegs based on the state of each peg (Stack).
     */
    private void drawDisks() {
        diskPane.getChildren().clear();
        int xPos = 275;
        int yPos = 750;

        for (int i = 0; i < 3; i++) {
            for (Disk disk : pegs.get(i)) {
                Rectangle rectangle = new Rectangle(disk.getLength(), disk.getHeight());
                rectangle.setArcHeight(20);
                rectangle.setArcWidth(25);
                rectangle.setStroke(Color.BLACK);
                rectangle.setStrokeWidth(2.5);
                rectangle.setFill(disk.getColor());
                rectangle.setLayoutX(xPos - (double) disk.getLength() / 2);
                rectangle.setLayoutY(yPos);
                diskPane.getChildren().add(rectangle);
                yPos -= disk.getHeight();
            }
            xPos += 500;
            yPos = 750;
        }

        if (heldDisk != null) {
            Rectangle disk = new Rectangle(
                    heldDisk.getLength(), heldDisk.getHeight(), heldDisk.getColor());
            disk.setArcHeight(20);
            disk.setArcWidth(25);
            disk.setStroke(Color.BLACK);
            disk.setStrokeWidth(2.5);

            Rectangle tower = towerShapes[selectedTower];
            double centerX = tower.getLayoutX() + tower.getWidth() / 2.0;
            disk.setLayoutX(centerX - heldDisk.getLength() / 2.0);
            disk.setLayoutY(tower.getLayoutY() - heldDisk.getHeight() - 15);

            diskPane.getChildren().add(disk);
        }
    }

    /** Checks whether all disks are legally stacked on the right most peg
    * @return true if the puzzle is solved
    */
    private boolean gameCompleted() {
        return pegs.get(2).size() == numDisks;
    }

    /**
    * Handles the arrow keys for selecting a tower and the spacebar for picking up or dropping a disk during an active game.
    * @param event the key press to handle
    */
    private void handleTowerKey(KeyEvent event) {
        if (gameCompleted()) {
            return;
        }

        switch (event.getCode()) {
            case LEFT:
                selectTower(Math.floorMod(selectedTower - 1, pegs.size()));
                drawDisks();
                break;
            case RIGHT:
                selectTower((selectedTower + 1) % pegs.size());
                drawDisks();
                break;
            case SPACE:
                if (!spaceHeld && !gameCompleted()) {
                    spaceHeld = true;
                    pickUpOrDropDisk();
                }
                break;
            default:
                return;
        }
        event.consume();
    }

    /**
     * Resets the previous tower's color and starts the flashing highlight on the selected tower.
     * @param index the zero-based index of the tower to select
     */
    private void selectTower(int index) {
        towerFlash.stop();
        towerShapes[selectedTower].setFill(Color.DARKGRAY);

        selectedTower = index;
        towerFlash.setShape(towerShapes[selectedTower]);
        towerFlash.setCycleCount(Animation.INDEFINITE);
        towerFlash.setAutoReverse(true);
        towerFlash.playFromStart();
    }

    /**
     * Picks up the top disk from the selected tower or places the held disk.
     * An illegal placement displays a message and stops user from placing disk. Solving the puzzle displays a win message.
     */
    private void pickUpOrDropDisk() {
        Stack<Disk> tower = pegs.get(selectedTower);

        if (heldDisk == null) {
            if (tower.isEmpty()) {
                return;
            }

            heldDisk = tower.pop();
            pickupTower = selectedTower;
            illegalMoveMessage.setText("");

        } else {
            if (!tower.isEmpty() && heldDisk.compareTo(tower.peek()) > 0) {
                illegalMoveMessage.setText("Illegal Move!");
                return;
            }

            tower.push(heldDisk);
            heldDisk = null;
            illegalMoveMessage.setText("");

            if (selectedTower != pickupTower) {
                moves++;
                moveCounter.setText("Your moves: " + moves);
            }

            if (gameCompleted()) {
                towerFlash.stop();
                towerShapes[selectedTower].setFill(Color.DARKGRAY);
                moveCounter.setText("You won in " + moves + " moves!");
                Label completionMessage = new Label("Congrats, you won!");
                completionMessage.setFont(new Font(50));
                completionMessage.setLayoutX(575);
                completionMessage.setLayoutY(150);
                mainPane.getChildren().add(completionMessage);
            }
        }

        drawDisks();
    }

    /**
     * The main method that runs the game.
     * @param args the arguments passed to the main method
     */
    public static void main(String[] args) {
        launch(args);
    }
}