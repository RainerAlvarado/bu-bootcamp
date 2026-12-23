import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

public class GradeAnalyzerTest
{
    @Test
    void calculateAverage_emptyList_returnsZero()
    {
        ArrayList<Integer> scores = new ArrayList<>();

        assertEquals(0.0, GradeAnalyzer.calculateAverage(scores), 0.001);
    }

    @Test
    void calculateAverage_singleScore_returnsThatScore()
    {
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(85));

        assertEquals(85.0, GradeAnalyzer.calculateAverage(scores), 0.001);
    }

    @Test
    void calculateAverage_multipleScores_returnsCorrectAverage()
    {
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(80, 90, 100));

        assertEquals(90.0, GradeAnalyzer.calculateAverage(scores), 0.001);
    }

    @Test
    void calculateAverage_allSameScores_returnsThatScore()
    {
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(70, 70, 70, 70));

        assertEquals(70.0, GradeAnalyzer.calculateAverage(scores), 0.001);
    }

    @Test
    void calculateAverage_resultHasDecimal_isNotTruncated()
    {
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(90, 85));

        assertEquals(87.5, GradeAnalyzer.calculateAverage(scores), 0.001);
    }

    @Test
    void calculateAverage_tenScores_returnsExactAverage()
    {
        ArrayList<Integer> scores = new ArrayList<>(
                Arrays.asList(91, 84, 77, 52, 100, 68, 89, 59, 95, 73));

        assertEquals(78.8, GradeAnalyzer.calculateAverage(scores), 0.001);
    }

    @Test
    void calculateAverage_lowestAndHighestPossibleScores_returnsFifty()
    {
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(0, 100));

        assertEquals(50.0, GradeAnalyzer.calculateAverage(scores), 0.001);
    }
}
