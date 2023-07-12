package ua.com.foxminded.formulaleaderboard;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        FileReader reader = new FileReader();
        RacerService racerService = new RacerService(reader);
        RacersLeaderboardFormatter formatter = new RacersLeaderboardFormatter();
        List<Racer> racers = racerService.getRacers("start.log", "end.log", "abbreviations.txt");
        System.out.println(formatter.format(racers, 1));
        System.out.println(formatter.format(racers));

    }
}
