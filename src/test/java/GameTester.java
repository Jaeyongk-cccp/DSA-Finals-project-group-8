import static org.junit.jupiter.api.Assertions.*;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
public class GameTester {

    @Test
    public void gameStarts() {
        Game game = new Game();
        game.start(new Stage());
    }
}