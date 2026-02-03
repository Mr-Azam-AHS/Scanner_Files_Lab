import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LabTests {

    private static final double TOLERANCE = 0.001;

    // ==========================================
    // AVERAGE TESTS
    // ==========================================
    @Test
    public void testAverage() {
        Average avg = new Average();

        // Test 1
        avg.setLine("10 20 30 40");
        assertEquals(10, avg.getLowest(), "Average.java: getLowest() failed for input 10 20 30 40");
        assertEquals(25.0, avg.getAverage(), TOLERANCE, "Average.java: getAverage() failed");

        // Test 2 (Edge case optional)
        avg.setLine("100 200");
        assertEquals(100, avg.getLowest(), "Average.java: getLowest() failed for input 100 200");
        assertEquals(150.0, avg.getAverage(), TOLERANCE, "Average.java: getAverage() failed");
    }

    // ==========================================
    // BOX TESTS
    // ==========================================
    @Test
    public void testBox() {
        Box box = new Box();

        // We check the setters instead of hacking private fields
        box.setWord("#");
        box.setSize(3);

        String output = box.toString();
        
        // Check content
        assertTrue(output.contains("#"), "Box.java: toString() should contain the character '#'");
        
        // Simple check for size (naive check: is the string long enough?)
        assertTrue(output.length() > 3, "Box.java: toString() output looks too short");
    }

    // ==========================================
    // ODD OR EVEN TESTS
    // ==========================================
    @Test
    public void testOddOrEven() {
        OddOrEven obj = new OddOrEven();

        // Test Even
        obj.setNum(4);
        assertFalse(obj.isOdd(), "OddOrEven.java: 4 is even, but isOdd() returned true");

        // Test Odd
        obj.setNum(3);
        assertTrue(obj.isOdd(), "OddOrEven.java: 3 is odd, but isOdd() returned false");
    }

    // ==========================================
    // PRIME TESTS
    // ==========================================
    @Test
    public void testPrime() {
        Prime p = new Prime();

        p.setPrime(7);
        assertTrue(p.isPrime(), "Prime.java: 7 is a prime number");

        p.setPrime(4);
        assertFalse(p.isPrime(), "Prime.java: 4 is NOT a prime number");
    }

    // ==========================================
    // SOCIAL TESTS
    // ==========================================
    @Test
    public void testSocial() {
        Social s = new Social();

        // Test "1-1-1" -> sum 3
        s.setSocial("1-1-1");
        assertEquals(3, s.getSum(), "Social.java: Sum of 1-1-1 should be 3");

        // Test "10-22-30" -> 1+0 + 2+2 + 3+0 = 8
        s.setSocial("10-22-30");
        assertEquals(8, s.getSum(), "Social.java: Sum of 10-22-30 should be 8");
    }

    // ==========================================
    // THE LINE TESTS
    // ==========================================
    @Test
    public void testTheLine() {
        // We use the constructor as the entry point
        TheLine lineObj = new TheLine("1 5 3 9 2");
        
        assertEquals(9, lineObj.getLargest(), "TheLine.java: Largest of '1 5 3 9 2' should be 9");

        // Test another case
        TheLine lineObj2 = new TheLine("50 2 10");
        assertEquals(50, lineObj2.getLargest(), "TheLine.java: Largest of '50 2 10' should be 50");
    }
}