import java.io.*;

public class AppState {
    private static final String FILE_NAME = "nav.ser";

    public static void save(File folder){
        if(folder == null){
            return;
        }
        try(ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            output.writeObject(folder);
        }catch (IOException error){
            System.out.println("Error : " + error.getMessage());
        }
    }

    public static File load(){
        File saveFile = new File(FILE_NAME);

        if(saveFile.exists()){
            try(ObjectInputStream input = new ObjectInputStream(new FileInputStream(saveFile))) {
                File savedFolder = (File) input.readObject();
                if(savedFolder != null && savedFolder.exists() && savedFolder.isDirectory()){
                    return savedFolder;
                }
            }catch (Exception error){
                System.out.println("Load error: " + error.getMessage());
            }
        }

        return new File(System.getProperty("user.dir")).getAbsoluteFile();
    }
}
