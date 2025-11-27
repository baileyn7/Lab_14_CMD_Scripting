import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import static java.nio.file.StandardOpenOption.CREATE;
import javax.swing.filechooser.FileSystemView;
public class FileInspector
{

    public static void main(String[] args)
    {
        JFileChooser chooser = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());
        File selectedFile;
        String rec = "";
        int numOfChar = 0;
        int numOfWords = 0;
        int numOfLines = 0;
        String nameOfFile = "";
        String[] words;

        try {

            File workingDirectory = new File(System.getProperty("user.dir"));


            chooser.setCurrentDirectory(workingDirectory);


            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();

                InputStream in =
                        new BufferedInputStream(Files.newInputStream(file, CREATE));
                BufferedReader reader =
                        new BufferedReader(new InputStreamReader(in));


                while (reader.ready()) {
                    rec = reader.readLine();
                    numOfLines++;
                    numOfChar += rec.length();
                    words = rec.split(" ");
                    numOfWords += words.length;
                    System.out.printf("\nLine %4d %-60s ", numOfLines, rec);
                }
                reader.close();
                System.out.println("\n\nData file read!");
                System.out.println("The filename is " + file.getFileName());
                System.out.println("Line total: " + numOfLines);
                System.out.println("Word total: " + numOfWords);
                System.out.println("Character total:  " + numOfChar);


            } else
            {
                System.out.println("No file selected!!! ... exiting.\nRun the program again and select a file.");
            }
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found!!!");
            e.printStackTrace();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }

}