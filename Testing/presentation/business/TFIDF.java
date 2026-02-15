package business;

import static org.junit.Assert.*;
import org.junit.Test;
// Import your TF-IDF class here

public class TFIDFTest {

    @Test
    public void testTFIDFCalculation() {
        // Setup: Use a simple known string or document object
        String sampleText = "arabic text analysis arabic";
        
        // Replace with your actual TF-IDF logic/class
        double result = TFIDFCalculator.calculate(sampleText, "arabic");
        
        // Expected value should be based on your manual calculation 
        double expectedValue = 0.66; // Example value
        
        // Delta of 0.01 allows for small floating-point differences 
        assertEquals("TF-IDF score should match manual calculation", expectedValue, result, 0.01);
    }
}