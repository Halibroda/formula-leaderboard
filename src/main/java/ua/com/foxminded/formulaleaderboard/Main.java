package ua.com.foxminded.formulaleaderboard;

import java.io.FileNotFoundException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {
        FileReader reader = new FileReader();
        RacerService racerService = new RacerService(reader);
        RacersLeaderboardFormatter formatter = new RacersLeaderboardFormatter();
        List<Racer> racers = racerService.getRacers("start.log", "end.log", "abbreviations.txt");
        System.out.println(racers.toString());
        System.out.println(formatter.format(racers, 15));
    }
}
