
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;

/**
 * Final MileStone for now
 * Main creates a window that uses an mp4 and an LRC file to create a very simple karaoke
 * calls LyricList to parse through lrc file and create a list that stores timestamps and lyrics line by line
 * calls LRCParser to retrieve above info
 * Uses scene.media for playing mp4 and display it in window
 * Uses .scene.layout.VBox for layout to display video ONTOP of lyrics
 * @author Lucas Parke
 * @version 10/29/26
 */
public class Main extends Application {

    private int lyricIndex = 0;
    private ArrayList<LRCParser> lyrics;

    @Override
    public void start(Stage s) {

        File videoFile = new File("/Users/lucas_07/Desktop/UnravelMusicVideoMP4.mp4");

        File lrcFile = new File("/Users/lucas_07/Desktop/UnravelJapaneseLRC.lrc");

        LyricList lyricList = new LyricList();
        lyrics = lyricList.getLRC(lrcFile);

        Media video = new Media(videoFile.toURI().toString());
        MediaPlayer player = new MediaPlayer(video);

        MediaView videoView = new MediaView(player);
        videoView.setFitWidth(700);
        //videoView.setPreserveRatio(true);

        Label lyricLabel = new Label("");

        lyricLabel.setStyle("-fx-font-size: 24px;");

        VBox box = new VBox(videoView, lyricLabel);
        Scene scene = new Scene(box, 700, 550);

        s.setScene(scene);
        s.setTitle("LearnByKaraoke");
        s.show();

        // constantly reads time of videoPlayer for lyric sync comparison
        // add listener replays the body every time videoPlayer time updates, so all the time
        player.currentTimeProperty().addListener(
                (obs, oldTime, newTime) -> {

                    double seconds = newTime.toSeconds();
                    //converts the time into a double so its format matches getTS()

                    while (lyricIndex < lyrics.size() && seconds >= lyrics.get(lyricIndex).getTS()) {

                        lyricLabel.setText(lyrics.get(lyricIndex).getLyric());
                        lyricIndex++;
                    }
                }
        );

        player.play();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
