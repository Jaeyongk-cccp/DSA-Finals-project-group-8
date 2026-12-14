import java.util.ArrayList;
import java.util.Stack;
import java.util.Iterator;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Game extends Application implements EventHandler<ActionEvent> {
    private Pane pane;
    private ArrayList<Stack<Disk>> towers = new ArrayList<>(3);
    private Button[] buttons = new Button[9];
    private int difference = 0;
    private int minimumMoves;
    private int moves;
    private int selectedIndex = 0;
    private boolean gameStarted = false;
    private static final Color[] COLORS = {Color.RED, Color.BLUE, Color.YELLOW, Color.GREEN, Color.ORANGE, Color.CYAN,
            Color.PINK, Color.MAGENTA, Color.GRAY, Color.BLACK};

    @Override
    public void start(Stage stage) {
        Label startingPrompt = new Label("Choose an amount of disks.");
        startingPrompt.setFont(new Font(35));
        startingPrompt.setLayoutX(300);
        startingPrompt.setLayoutY(50);
        pane = new Pane(startingPrompt);
        Scene scene = new Scene(pane, 1000, 750);
        stage.setTitle("Towers of Hanoi in Java");
        stage.setScene(scene);
        stage.show();

        for (int i = 0; i < 9; i++) {
            buttons[i] = new Button("" + (i + 2));
            Button button = buttons[i];
            button.setFont(new Font(25));
            button.setPrefSize(75, 75);
            button.setLayoutX(65 + 100 * i);
            button.setLayoutY(150);
            button.setOnAction(this);
            pane.getChildren().add(button);
        }

        for (int i = 0; i < 3; i++) {
            towers.add(new Stack<>());
        }

        Button startButton = new Button("Start");
        startButton.setFont(new Font(25));
        startButton.setPrefSize(150, 60);
        startButton.setLayoutX(425);
        startButton.setLayoutY(260);
        pane.getChildren().add(startButton);

        startButton.setOnAction(event -> {
            gameStarted = true;
            buttons[selectedIndex].fire();
            startButton.setVisible(false);
            startButton.setManaged(false);
            startingPrompt.setVisible(false);
        });

        scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (gameStarted) {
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

        selectDiskButton(0);
    }

    @Override
    public void handle(ActionEvent event) {
        for (int i = 0; i < 9; i++) { // Make this the else block in the if/else-if/else chain after adding keybinds
            Button button = buttons[i];
            if (button == event.getSource()) {
                if (!gameStarted) {
                    selectDiskButton(i);
                    break;
                }
                int numDisks = Integer.parseInt(button.getText());
                minimumMoves = (int) Math.pow(2, numDisks) - 1;

                for (int j = 0; j < numDisks; j++) {
                    towers.getFirst().push(new Disk(500 - difference, COLORS[j]));
                    difference += 40;
                }

                for (Button b : buttons) {
                    b.setVisible(false);
                    b.setManaged(false);
                }

                Label minMoveLabel = new Label("Minimum moves: " + minimumMoves);
                pane.getChildren().add(minMoveLabel);
                minMoveLabel.setFont(new Font(20));
                minMoveLabel.setLayoutX(10);
                Label currentMoveLabel = new Label("Your moves: " + moves);
                pane.getChildren().add(currentMoveLabel);
                currentMoveLabel.setFont(new Font(20));
                currentMoveLabel.setLayoutX(10);
                currentMoveLabel.setLayoutY(30);

                for (int j = 0; j < 3; j++) {
                    Rectangle peg = new Rectangle(50, 500);
                    pane.getChildren().add(peg);
                    peg.setFill(Color.DARKGRAY);
                    peg.setStroke(Color.BLACK);
                    peg.setStrokeWidth(2.5);
                    peg.setLayoutX(175 + 300 * j);
                    peg.setLayoutY(200);
                }
                break;
            }
        }
    }

    private void selectDiskButton(int index) {
        buttons[selectedIndex].setStyle("");
        selectedIndex = index;
        buttons[selectedIndex].setStyle("-fx-base: #9ccbff;");
        buttons[selectedIndex].requestFocus();
    }

    private void showDisks() {
        Iterator<Disk> leftPegIterator = towers.get(0).iterator();
        Iterator<Disk> middlePegIterator = towers.get(1).iterator();
        Iterator<Disk> rightPegIterator = towers.get(2).iterator();
    }

    public static void main(String[] args) {
        launch(args);
    }
}