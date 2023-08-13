package ua.com.foxminded.formulaleaderboard;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class RacersLeaderboardFormatterTest {

    private RacersLeaderboardFormatter formatter = new RacersLeaderboardFormatter();

    @Test
    void format_listOfThreeRacers_lineWithCorrectData() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("KRF", "Kimi Raikkonen", "FERRARI", Duration.ofMinutes(12)));
        racers.add(new Racer("LKN", "Liade Kased", "Nano Super fast car", Duration.ofMinutes(10)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        StringBuilder expected = new StringBuilder();
        expected.append("1. Liade Kased     |Nano Super fast car      |10:00.00" + System.lineSeparator());
        expected.append("2. Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("-------------------------------------------------------" + System.lineSeparator());
        expected.append("3. Kimi Raikkonen  |FERRARI                  |12:00.00" + System.lineSeparator());

        assertEquals(expected.toString(), formatter.format(racers, 2));
    }

    @Test
    void format_noRacers_emptyLine() {
        List<Racer> racers = new ArrayList<>();
        StringBuilder expected = new StringBuilder();

        assertEquals(expected.toString(), formatter.format(racers, 10));
    }

    @Test
    void format_qualifiedRacersLineAfterFifteenthRacer_LineAfterFifteenthRacer() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("KRF", "Kimi Raikkonen", "FERRARI", Duration.ofMinutes(12)));
        racers.add(new Racer("LKN", "Liade Kased", "Nano Super fast car", Duration.ofMinutes(10)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        StringBuilder expected = new StringBuilder();
        expected.append("1 . Liade Kased     |Nano Super fast car      |10:00.00" + System.lineSeparator());
        expected.append("2 . Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("3 . Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("4 . Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("5 . Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("6 . Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("7 . Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("8 . Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("9 . Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("10. Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("11. Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("12. Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("13. Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("14. Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("15. Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("--------------------------------------------------------" + System.lineSeparator());
        expected.append("16. Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("17. Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("18. Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("19. Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("20. Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("21. Kimi Raikkonen  |FERRARI                  |12:00.00" + System.lineSeparator());

        assertEquals(expected.toString(), formatter.format(racers, 15));
    }

    @Test
    void format_qualifiedRacersLineAfterFirstRacer_LineAfterFirstRacer() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("KRF", "Kimi Raikkonen", "FERRARI", Duration.ofMinutes(12)));
        racers.add(new Racer("LKN", "Liade Kased", "Nano Super fast car", Duration.ofMinutes(10)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        StringBuilder expected = new StringBuilder();
        expected.append("1. Liade Kased     |Nano Super fast car      |10:00.00" + System.lineSeparator());
        expected.append("-------------------------------------------------------" + System.lineSeparator());
        expected.append("2. Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("3. Kimi Raikkonen  |FERRARI                  |12:00.00" + System.lineSeparator());

        assertEquals(expected.toString(), formatter.format(racers, 1));
    }

    @Test
    void format_qualifiedRacersLineAfterZeroRacer_LineAfterZeroRacer() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("KRF", "Kimi Raikkonen", "FERRARI", Duration.ofMinutes(12)));
        racers.add(new Racer("LKN", "Liade Kased", "Nano Super fast car", Duration.ofMinutes(10)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> formatter.format(racers, 0));

        String expectedErrorMessage = "dividingLineIndex must be greater than 0";
        String actualErrorMessage = exception.getMessage();
        assertEquals(expectedErrorMessage, actualErrorMessage);
    }
}
