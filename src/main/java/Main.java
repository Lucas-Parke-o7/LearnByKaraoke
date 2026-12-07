import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;

/**
 * Final MileStone for now
 * Main creates a window with two upload buttons (one for an mp4, one for an LRC file).
 * Once both files are chosen and valid, the video plays with the lyrics synced underneath.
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
    private File videoFile;
    private File lrcFile;

    @Override
    public void start(Stage s) {

        Button videoButton = new Button("Upload MP4");
        Button lrcButton = new Button("Upload LRC");
        Label statusLabel = new Label("Choose an MP4 and an LRC file to begin");

        VBox box = new VBox(10, videoButton, lrcButton, statusLabel);
        Scene scene = new Scene(box, 700, 600);

        videoButton.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Choose an MP4 video");
            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("MP4 files", "*.mp4"));
            File chosen = chooser.showOpenDialog(s);

            // chosen is null if the user closes the window without picking
            if (chosen == null) {
                return;
            }
            if (!chosen.getName().toLowerCase().endsWith(".mp4")) {
                statusLabel.setText("That is not an MP4 file");
                return;
            }
            videoFile = chosen;
            videoButton.setText("Video: " + chosen.getName());
            tryStartKaraoke(box, statusLabel, videoButton, lrcButton);
        });

        lrcButton.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Choose an LRC file");
            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("LRC files", "*.lrc"));
            File chosen = chooser.showOpenDialog(s);

            if (chosen == null) {
                return;
            }
            if (!chosen.getName().toLowerCase().endsWith(".lrc")) {
                statusLabel.setText("That is not an LRC file");
                return;
            }
            lrcFile = chosen;
            lrcButton.setText("LRC: " + chosen.getName());
            tryStartKaraoke(box, statusLabel, videoButton, lrcButton);
        });

        s.setScene(scene);
        s.setTitle("LearnByKaraoke");
        s.show();
    }

    /**
     * Does nothing until both files are chosen. Once they are, checks the LRC parses,
     * then builds the video + lyric display and starts playing.
     */
    private void tryStartKaraoke(VBox box, Label statusLabel, Button videoButton, Button lrcButton) {
        if (videoFile == null || lrcFile == null) {
            return;
        }

        LyricList lyricList = new LyricList();
        lyrics = lyricList.getLRC(lrcFile);

        // getLRC returns a single entry with timestamp -1 when it hits a file error
        if (lyrics.isEmpty() || lyrics.get(0).getTS() < 0) {
            statusLabel.setText("Invalid LRC file, choose another");
            lrcFile = null;
            lrcButton.setText("Upload LRC");
            return;
        }

        // buttons are done once the karaoke starts
        videoButton.setDisable(true);
        lrcButton.setDisable(true);
        statusLabel.setText("");
        lyricIndex = 0;

        Media video = new Media(videoFile.toURI().toString());
        MediaPlayer player = new MediaPlayer(video);

        // Media errors (like a corrupt mp4) show up here, not as exceptions
        player.setOnError(() -> statusLabel.setText("Could not play this video file"));

        MediaView videoView = new MediaView(player);
        videoView.setFitWidth(700);

        Label lyricLabel = new Label("");
        lyricLabel.setStyle("-fx-font-size: 24px;");

        box.getChildren().addAll(videoView, lyricLabel);

        // constantly reads time of videoPlayer for lyric sync comparison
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