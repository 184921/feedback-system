
import com.example.feedback.util.DBUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class DBUtilTest {

    @Test
    void testDatabaseConnection() {
         assertDoesNotThrow(() -> DBUtil.getConnection());
    }
}