import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FileTest {
    @Test
    void testFilePath() {
        FileService service = new FileService();
        String result = service.getFilePath("data", "config.txt");
        assertEquals("data/config.txt", result.replace("\\", "/"));
    }
}