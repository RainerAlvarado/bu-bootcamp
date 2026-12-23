import java.io.*;
import java.util.ArrayList;

public class GradeAnalyzer
{
    // Lines that were blank or not a valid score
    static int invalidLines = 0;

    // Grade band counters
    static int countA = 0;
    static int countB = 0;
    static int countC = 0;
    static int countD = 0;
    static int countF = 0;

    public static void main(String[] args)
    {
        String inputFile = "scores.txt";
        String outputFile = "report.txt";

        // Step 1: read scores from file
        ArrayList<Integer> scores = readScores(inputFile);

        // Step 2: calculate statistics
        double avg = calculateAverage(scores);

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (int score : scores)
        {
            if (score > highest)
            {
                highest = score;
            }
            if (score < lowest)
            {
                lowest = score;
            }

            if (score >= 90)
            {
                countA++;
            }
            else if (score >= 80)
            {
                countB++;
            }
            else if (score >= 70)
            {
                countC++;
            }
            else if (score >= 60)
            {
                countD++;
            }
            else
            {
                countF++;
            }
        }

        // Step 3: write and print report
        writeReport(scores, avg, highest, lowest, outputFile);
    }

    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename)
    {
        ArrayList<Integer> scores = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename)))
        {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null)
            {
                lineNumber++;
                String trimmed = line.trim();

                if (trimmed.isEmpty())
                {
                    System.out.println("Warning: line " + lineNumber + " is blank, skipping.");
                    invalidLines++;
                    continue;
                }

                try
                {
                    int score = Integer.parseInt(trimmed);

                    if (score < 0 || score > 100)
                    {
                        System.out.println("Warning: line " + lineNumber + " is out of range (\""
                                + trimmed + "\"), skipping.");
                        invalidLines++;
                        continue;
                    }

                    scores.add(score);
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Warning: line " + lineNumber + " is not a number (\""
                            + trimmed + "\"), skipping.");
                    invalidLines++;
                }
            }
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Error: could not find " + filename + ".");
        }
        catch (IOException e)
        {
            System.out.println("Error: problem reading " + filename + ": " + e.getMessage());
        }

        return scores;
    }

    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores)
    {
        if (scores.isEmpty())
        {
            return 0.0;
        }

        double total = 0;

        for (int score : scores)
        {
            total += score;
        }

        return total / scores.size();
    }

    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile)
    {
        ArrayList<String> lines = new ArrayList<>();

        lines.add("=== Grade Analysis Report ===");
        lines.add(String.format("%-25s%4d", "Total scores processed:", scores.size()));
        lines.add(String.format("%-25s%4d", "Invalid lines skipped:", invalidLines));
        lines.add("");

        if (scores.isEmpty())
        {
            lines.add("No valid scores found. Nothing to analyze.");
        }
        else
        {
            lines.add(String.format("%-16s%7.2f", "Average score:", avg));
            lines.add(String.format("%-16s%4d", "Highest score:", high));
            lines.add(String.format("%-16s%4d", "Lowest score:", low));
            lines.add("");
            lines.add("Grade distribution:");
            lines.add(String.format("  %-13s%3d", "A (90-100):", countA));
            lines.add(String.format("  %-13s%3d", "B (80-89):", countB));
            lines.add(String.format("  %-13s%3d", "C (70-79):", countC));
            lines.add(String.format("  %-13s%3d", "D (60-69):", countD));
            lines.add(String.format("  %-13s%3d", "F (below 60):", countF));
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile)))
        {
            for (String line : lines)
            {
                writer.write(line);
                writer.newLine();
            }
        }
        catch (IOException e)
        {
            System.out.println("Error: could not write " + outputFile + ": " + e.getMessage());
        }

        System.out.println();
        for (String line : lines)
        {
            System.out.println(line);
        }
        System.out.println();
        System.out.println("Report saved to " + outputFile);
    }
}
