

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



}
