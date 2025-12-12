package notes;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileEditor {
    public static void fileEditor(String fileName) {

        // Source - https://stackoverflow.com/a
        // Posted by Addicted, modified by community. See post 'Timeline' for change
        // history
        // Retrieved 2025-12-12, License - CC BY-SA 4.0

        BufferedWriter out = null;

        try {
            FileWriter fstream = new FileWriter(fileName, true); // true tells to append data.
            out = new BufferedWriter(fstream);
            out.write("\nsue");
        }

        catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }

        finally {
            try {
                if (out != null) {
                    out.close();
                }
            } catch (IOException e) {
                System.err.println("File write failed: " + e.toString());
            }

        }

    }

}
