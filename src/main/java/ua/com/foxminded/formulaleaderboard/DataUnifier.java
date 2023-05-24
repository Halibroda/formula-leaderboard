package ua.com.foxminded.formulaleaderboard;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class DataUnifier {
    
    public static Map<String, List<String>> unifyData(Map<String, List<String>> abbreviations, Map<String, List<String>> time) {
        return null;
        
    }
    
    public static Map<String, List<String>> calculateTime(Map<String, List<String>> startTime, Map<String, List<String>> endTime) {
        Map<String, List<String>> time = new HashMap<String, List<String>>(); 
        for (Entry<String, List<String>> entry : startTime.entrySet()) {
            String abbreviation = entry.getKey();
        }
        return time;
    }
}
