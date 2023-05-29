package ua.com.foxminded.formulaleaderboard;

import java.io.IOException;
import static ua.com.foxminded.formulaleaderboard.DataReader.readFile;

public class Main {

    public static void main(String[] args) {
        try {
            System.out.println(readFile("src/main/resources/start.log").toString());
            System.out.println(readFile("src/main/resources/end.log").toString());
            System.out.println(readFile("src/main/resources/abbreviations.txt").toString());
            System.out.println(DataProcessor.calculateTime(readFile("src/main/resources/start.log"), readFile("src/main/resources/end.log")).toString());
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
