import java.io.*;
import java.util.ArrayList;

/**
 * Milestone 3
 * Creates a list of LRCParser objects, by iterating through an LRCFile
 * @author Lucas Parke
 * @version 11/29/26
 */
public class LyricList {


    public ArrayList<LRCParser> getLRC(File file) {
        ArrayList<LRCParser> list = new ArrayList<>();


        try {
            BufferedReader lrcFileRead = new BufferedReader
                    (new InputStreamReader
                            (new FileInputStream(file)));
            String line = lrcFileRead.readLine();
            while (line != null) {
                if (line.indexOf("]") == line.length() - 1 || !line.contains("]")) {
                    line = lrcFileRead.readLine();
                    continue;
                }
                line = line.substring(1);
                String[] tempLine = new String[2];
                //will break if brackets in lyrics for some reason
                tempLine = line.split("]");

                double tempTS = convertTStoDouble(tempLine[0]);
                String tempLyr = tempLine[1];

                list.add(new LRCParser(tempTS, tempLyr));
                line = lrcFileRead.readLine();
            }


        } catch (FileNotFoundException e) {
            list.add(new LRCParser(-1, "FNF Err"));
            return list;
        } catch (IOException i) {
            list.add(new LRCParser(-1, "IO Err"));
            return list;
        }

        return list;
    }

    /**
     *
     * @param ts
     * @return total in seconds for storing timestamp in list.
     */
    public double convertTStoDouble(String ts) {
        double total = 0.0;
        String minutes = ts.substring(0, ts.indexOf(":"));
        String seconds = ts.substring(ts.indexOf(":") + 1);

        total = (Double.parseDouble(minutes) * 60) + Double.parseDouble(seconds);

        return total;
    }
}
