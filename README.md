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

**Not built yet (planned for 1.0):**
- Hiragana reading under each line
- Play/pause controls
- File chooser to load any mp4 + LRC pair

**Current limitations:**
- The mp4 and LRC paths are hardcoded in `Main.java`, so they must be edited before running
- The LRC parser skips lines with no lyric text (such as blank lines), and lyrics that contain a `]` will not parse correctly
- If the LRC file can't be read, a single error entry is returned instead of lyrics

**Code overview:**
- `Main.java` - builds the window, plays the video, and updates the lyric label as playback time changes
- `LyricList.java` - reads the LRC file line by line and converts timestamps (`mm:ss.xx`) into seconds
- `LRCParser.java` - stores one lyric line as a timestamp (in seconds) and its text

![System diagram](MyArchitectDiagram.drawio.png)

## Roadmap

- [ ] Hiragana reading under each line (Kuromoji)
- [ ] Play/pause controls
- [ ] File chooser to load any mp4 + LRC pair
- [ ] Highlight the current line instead of showing a single line
- [ ] Click a word to see its English meaning (JMdict)
- [ ] Romaji display, with the option to hide it for kana you already know
- [ ] Tap-to-time editor for songs without an LRC file
- [ ] Kanji with furigana
- [ ] Override file for incorrect hiragana readings
- [ ] Save looked-up words to a vocab list / export to Anki

## Tech Stack

- **Language:** Java
- **Libraries:** JavaFX (video playback and GUI)
- **Build tool:** Maven
- **Planned libraries:** Kuromoji (word splitting and readings), Gson (V2, for reading the dictionary file)
- **External tools:** ffmpeg (to re-encode videos JavaFX can't play)
- **Storage:** plain local files, no database

## Setup

Setup steps will be added once the first working version exists, so everything listed here has been tested.

You will need to supply your own mp4 and LRC files. They aren't included in this repo.

## Documentation

- [Eisenhower Matrix](CS-19-Project-Doc.pdf)
- [System diagram source (draw.io)](MyArchitectDiaphram.drawio)
