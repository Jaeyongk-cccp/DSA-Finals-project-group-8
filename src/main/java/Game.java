import java.util.ArrayList;
import java.util.Stack;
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
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Game extends Application implements EventHandler<ActionEvent> {
    ArrayList<Stack<Disk>> towers = new ArrayList<>(3);
    Button[] buttons = new Button[9];
    int difference = 0;
    int minimumMoves;
    private int selectedIndex = 0;
    private boolean gameStarted = false;
    static final Color[] COLORS = {Color.RED, Color.BLUE, Color.YELLOW, Color.GREEN, Color.ORANGE, Color.CYAN,
            Color.PINK, Color.MAGENTA, Color.GRAY, Color.BLACK};

    @Override
    public void start(Stage stage) {
        Label label = new Label("Choose an amount of disks.");
        label.setFont(new Font(35));
        label.setLayoutX(300);
        label.setLayoutY(50);
        Pane pane = new Pane(label);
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
    public static void main(String[] args) {
        launch(args);
    }
}
