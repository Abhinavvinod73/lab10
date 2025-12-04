
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.IOException;

public class Task4 {
    public static void main(String[] args) {
        String inputFile = "studentsGroup3.txt";       // input file (in project root)
        String outputFile = "studentsWith5.txt";   // output file (will be created)

        try (
                FileReader fr = new FileReader(inputFile);
                BufferedReader br = new BufferedReader(fr);
                FileWriter fw = new FileWriter(outputFile);
        ) {
            String line;
            while ((line = br.readLine()) != null) {
                // Split by spaces; assume last token is the grade
                String[] parts = line.trim().split("\\s+");
                String grade = parts[parts.length - 1];

                if (grade.equals("5")) {
                    fw.write(line + System.lineSeparator());
                }
            }
            System.out.println("Done. Created: " + outputFile);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}