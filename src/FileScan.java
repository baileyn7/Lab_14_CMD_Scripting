import javax.swing.*;
import java.io.*;

public class FileScan {
    public static void main(String[] args) {

        File fileToScan = null;

        if (args.length == 1) {
            fileToScan = new File(args[0]);

            if (!fileToScan.exists()) {
                System.out.println("Error: File not found: " + args[0]);
                return;
            }

        } else {

            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                fileToScan = chooser.getSelectedFile();
            } else {
                System.out.println("No file selected. Exiting.");
                return;
            }
        }

        System.out.println("Scanning: " + fileToScan.getAbsolutePath());

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(fileToScan))) {
            String line;

            while ((line = br.readLine()) != null) {
                lineCount++;
                charCount += line.length();

                String[] words = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) {
                    wordCount += words.length;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("===== Scan Results =====");
        System.out.println("Lines:       " + lineCount);
        System.out.println("Words:       " + wordCount);
        System.out.println("Characters:  " + charCount);
    }
}
