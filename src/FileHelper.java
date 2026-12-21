import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

public class FileHelper {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static void sortFiles(File[] files){
        Arrays.sort(files, (first, second) -> {
            if(first.isDirectory() != second.isDirectory()){
                return first.isDirectory() ? -1 : 1;
            }
            return first.getName().compareToIgnoreCase(second.getName());
        });
    }

    public static String getFileInfo(File file){
        String date  = DATE_FORMAT.format(new Date(file.lastModified()));
        String name = file.getName().isEmpty() ? file.getAbsolutePath() : file.getName();

        if(file.isFile()){
            return "File: " + name + " | Size: " + file.length() + " B | Modified: " + date;
        }
        return "Folder: " + name + " | Modified: " + date;
    }
}
