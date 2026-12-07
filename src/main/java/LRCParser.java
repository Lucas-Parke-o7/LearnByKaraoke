/**
 * MileStone 3
 * Stores lyrics from an LRC as double timestamp and String Lyric
 * @author Lucas Parke
 * @version 11/29/26
 */
public class LRCParser {

    private String lyric;
    private double timestamp;

    public LRCParser(double t, String l) {
        this.timestamp = t;
        this.lyric = l;
    }

    public double getTS() {
        return timestamp;
    }

    public String getLyric() {
        return lyric;
    }

    @Override
    public String toString() {
        return timestamp + " : " + lyric;
    }
}
