import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;

/**
 * Class that opens the window for LbK
 * @author Lucas Parke
 * @version 10/29/26
 *
 */

public class Main extends Application {

    @Override
    public void start(Stage s) {
        StackPane sp = new StackPane();
        Scene scene = new Scene(sp);
        s.setScene(scene);
        s.setTitle("LearnByKaraoke");
        s.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
