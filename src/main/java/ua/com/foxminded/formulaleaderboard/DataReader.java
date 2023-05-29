package ua.com.foxminded.formulaleaderboard;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataReader {

    private DataReader() {
        throw new IllegalStateException("Utility class");
      }
    
    public static Map<String, List<String>> readFile(String filePath) throws IOException {
        int dataStartIndex = 0;
        if ("txt".equals(filePath.substring(filePath.length() - 3))) {
            dataStartIndex = 4;
        } else if ("log".equals(filePath.substring(filePath.length() - 3))) {
            dataStartIndex = 3;
        }
        Map<String, List<String>> data = new HashMap<String, List<String>>();
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;
        while ((line = reader.readLine()) != null) {
            List<String> lineData = new ArrayList<String>();
            String abbreviation = line.substring(0, 3);
            line = line.substring(dataStartIndex);
            lineData.add(line.split("_")[0]);
            lineData.add(line.split("_")[1]);
            data.put(abbreviation, lineData);
        }
        reader.close();
        
        return data;
    }
    
}
