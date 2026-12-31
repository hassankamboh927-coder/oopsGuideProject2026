package services;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Reads and writes simple text files inside the "data" folder.
public class FileHelper {
    private static final String FOLDER = "data";

    public static boolean fileExists(String fileName) {
        File file = new File(FOLDER, fileName);
        return file.exists();
    }

    // reads the file and returns every line in a list
    public static List<String> readLines(String fileName) {
        List<String> lines = new ArrayList<String>();
        File file = new File(FOLDER, fileName);
        if (!file.exists()) {
            return lines;
        }
        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
            scanner.close();
        } catch (Exception e) {
            System.out.println("Could not read " + fileName + ": " + e.getMessage());
        }
        return lines;
    }

    // writes all the lines into the file (the old content is replaced)
    public static void writeLines(String fileName, List<String> lines) {
        File folder = new File(FOLDER);
        if (!folder.exists()) {
            folder.mkdirs();
        }
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(new File(folder, fileName)));
            for (int i = 0; i < lines.size(); i++) {
                writer.println(lines.get(i));
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Could not save " + fileName + ": " + e.getMessage());
        }
    }
}
