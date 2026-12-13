import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.paint.Color;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Game extends Application {
    ArrayList<Stack<Disk>> towers = new ArrayList<>(3);
    static int difference = 0;
    static final Color[] COLORS = {Color.BLACK, Color.BLUE, Color.CYAN, Color.GRAY, Color.GREEN, Color.MAGENTA,
            Color.ORANGE, Color.PINK, Color.RED, Color.WHITE, Color.YELLOW};

    @Override
    public void start(Stage stage) {
        Label label = new Label("Enter a number (3 - 11) in the console for the amount of disks.");
        Scene scene = new Scene(new StackPane(label), 1000, 750);
        stage.setTitle("Towers of Hanoi in Java");
        stage.setScene(scene);
        stage.show();

        for (int i = 0; i < 3; i++) {
            towers.add(new Stack<>());
        }

        int colorIndex = 0;
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number for the amount of disks: ");
        int numDisks = in.nextInt();
        while (numDisks < 3 || numDisks > 11) {
            System.out.print("Not a valid number, try again: ");
            numDisks = in.nextInt();
        }
        in.close();
        for (int n = 0; n < numDisks; n++) {
            towers.getFirst().push(new Disk(500 - difference, COLORS[colorIndex]));
            difference += 40;
            colorIndex++;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}