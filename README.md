[Watch the project walkthrough on YouTube](https://youtu.be/TM9tQy2JD9g)

# LearnByKaraoke

A Java app that plays a music video with synced lyrics underneath, as a starting point for a tool that will show a hiragana reading under each line so you can practice reading Japanese while singing along.

## The Problem

I'm learning Japanese and can barely read it yet (around N5 level). I love japanese music and want to sing along, but lyrics sites only show kanji I can't read, or romaji that doesn't teach me anything (or are simply boring to use). I wanted a tool that plays the music video, follows the lyrics in time, and shows me the hiragana so I'm practicing real reading as I go.

## How It Works

The app loads an mp4 music video and a timestamped LRC lyrics file. The video plays in a window, and the lyric line for the current moment is displayed directly underneath it, in time with the video.

**Version 1.0 (current state):**
- Play a local mp4 in a JavaFX window (starts automatically)
- Parse an LRC file into (timestamp, lyric) pairs
- Display the current lyric line below the video, synced to the video's playback time
- Hiragana reading under each line
- File chooser to load any mp4 + LRC pair

- **Not built yet (planned for 1.0):**

- Play/pause controls


**Current limitations:**
- The LRC parser skips lines with no lyric text (such as blank lines), and lyrics that contain a `]` will not parse correctly
- If the LRC file can't be read, a single error entry is returned instead of lyrics

**Code overview:**
- `Main.java` - builds the window, plays the video, and updates the lyric label as playback time changes
- `LyricList.java` - reads the LRC file line by line and converts timestamps (`mm:ss.xx`) into seconds
- `LRCParser.java` - stores one lyric line as a timestamp (in seconds) and its text
- 'KanaConverter.java' - takes lyric lines to convert the Japanese kanji to katana then hiragana
![System diagram](MyArchitectDiagram.drawio.png)

## Roadmap
- [x] Play a local MP4 in a window
- [x] Parse an LRC file into timestamp/lyric pairs
- [x] Sync the current lyric line to the video time
- [x] Upload MP4 and LRC files from inside the app
- [x] Hiragana reading under each lyric line
- [ ] Pause/play controls
- [ ] Click a word for its English meaning
- [ ] Manual timing creator
- [ ] Romaji under hiragana

## Tech Stack

- **Language:** Java
- **Libraries:** JavaFX (video playback and GUI), Kuromoji (word splitting and readings)
- **Build tool:** Maven
- **Planned libraries:** Gson (V2, for reading the dictionary file)
- **External tools:** ffmpeg (to re-encode videos JavaFX can't play)
- **Storage:** plain local files, no database

## How to run
1. Install JDK 17+ and Maven.
2. Clone the repo: `git clone https://github.com/Lucas-Parke-o7/LearnByKaraoke.git`
3. `cd LearnByKaraoke`
4. Run: `mvn javafx:run`
5. Download your own (legally obtained) mp4 and matching LRC file
5. Click Upload MP4 and choose a video, then click Upload LRC and choose its lyric file.
6. The karaoke starts automatically once both files are loaded.
## Documentation

- [Eisenhower Matrix](CS-19-Project-Doc.pdf)
- [System diagram source (draw.io)](MyArchitectDiaphram.drawio)
