// milestone 1 imports
import javafx.application.Application;
import javafx.scene.media.Media;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;

// milestone 2 imports
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import java.io.File;
import java.net.URI;

/**
 * Class that opens the window for LbK
 * @author Lucas Parke
 * @version 10/29/26
 *
 */

public class Main extends Application {

    /**
     * creates a window using javafx.*
     * @param s the primary stage for this application, onto which
     * the application scene can be set.
     * Applications may create other stages, if needed, but they will not be
     * primary stages.
     */
    @Override
    public void start(Stage s) {

        //Sets to set files for testing
        // Changes file pathway to URI for Media to be able to read it
        File videoFile = new File("/Users/lucas_07/Desktop/UnravelMusicVideoMP4.mp4");

        URI videoURI = videoFile.toURI();

        Media video = new Media(videoURI.toString());
        MediaPlayer videoPlayer = new MediaPlayer(video);

        //creates mediaView for drawing the video into the window
        MediaView videoView = new MediaView(videoPlayer);
        videoView.setFitWidth(500);
        videoView.setFitHeight(500);

        //creates the window, for setting size and display video
        StackPane sp = new StackPane();
        sp.getChildren().add(videoView);

        Scene scene = new Scene(sp, 500, 500);

        s.setScene(scene);
        s.setTitle("LearnByKaraoke");
        s.show();
        videoPlayer.play();
    }




    public static void main(String[] args) {

        //opens window
        launch(args);




    }
}
