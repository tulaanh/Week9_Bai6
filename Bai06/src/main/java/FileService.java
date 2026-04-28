public class FileService {
    public String getFilePath(String folder, String filename) {
        return folder + java.io.File.separator + filename;
    }
}