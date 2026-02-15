package business;

import static org.junit.Assert.*;
import org.junit.Test;
// Import your Command classes

public class CommandTest {

    @Test
    public void testImportCommandExecution() {
        // Initialize the command with necessary parameters
        ImportCommand importCmd = new ImportCommand("testfile.txt");
        
        // Execute the command 
        boolean result = importCmd.execute();
        
        // Assert that the command performed its action successfully
        assertTrue("ImportCommand should return true on successful execution", result);
    }
}