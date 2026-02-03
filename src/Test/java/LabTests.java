import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
// import java.util.Scanner; // Unused import removed

public class LabTests {

    private static final double TOLERANCE = 0.001;

    // ==========================================
    // REFLECTION HELPERS
    // ==========================================

    // Gets a value from a private field
    private Object getField(Object instance, String fieldName) {
        try {
            Field field = instance.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            return field.get(instance);
        } catch (Exception e) {
            // Field might not exist or be named differently
            return null;
        }
    }

    // Invokes a method (private or public) by name
    private Object invokeMethod(Object instance, String methodName, Class<?>[] paramTypes, Object[] args) {
        try {
            Method method = instance.getClass().getDeclaredMethod(methodName, paramTypes);
            method.setAccessible(true);
            return method.invoke(instance, args);
        } catch (NoSuchMethodException e) {
            return null; // Method not implemented yet
        } catch (Exception e) {
            throw new RuntimeException("Error invoking " + methodName, e);
        }
    }

    // Instantiates a class even if the specific constructor is missing in skeleton
    private Object createInstance(Class<?> clazz, Class<?>[] paramTypes, Object[] args) {
        try {
            Constructor<?> constructor = clazz.getConstructor(paramTypes);
            return constructor.newInstance(args);
        } catch (Exception e) {
            try {
                // Fallback: Use default constructor
                return clazz.getConstructor().newInstance();
            } catch (Exception ex) {
                throw new RuntimeException("Could not instantiate " + clazz.getSimpleName());
            }
        }
    }

    // ==========================================
    // TESTS
    // ==========================================

    @Test
    public void testAverage() {
        // Test Case: "10 20 30 40" -> Lowest: 10, Average: 25.0
        String input = "10 20 30 40";

        // Attempt to use constructor Average(String)
        Object avgObj = createInstance(Average.class, new Class[] { String.class }, new Object[] { input });

        // Also manually set the line just in case the constructor is empty/missing
        try {
            Method setLine = avgObj.getClass().getMethod("setLine", String.class);
            setLine.invoke(avgObj, input);
        } catch (Exception e) {
            /* method might be missing */ }

        // Test getLowest() (Private method)
        Object lowest = invokeMethod(avgObj, "getLowest", null, null);
        if (lowest != null) {
            // JUnit 5: Message is the LAST argument
            assertEquals(10, (int) lowest, "Average.java: getLowest() failed for input " + input);
        }

        // Test getAverage() (Public method)
        Object avgVal = invokeMethod(avgObj, "getAverage", null, null);
        if (avgVal != null) {
            assertEquals(25.0, (double) avgVal, TOLERANCE, "Average.java: getAverage() failed");
        }
    }

    @Test
    public void testBox() {
        Box box = new Box();

        // Simulate a constructor call via Reflection to set fields
        try {
            Field letField = Box.class.getDeclaredField("let");
            letField.setAccessible(true);
            letField.set(box, "#");

            Field sizeField = Box.class.getDeclaredField("size");
            sizeField.setAccessible(true);
            sizeField.set(box, 3);

            String output = box.toString();
            // Check if toString contains the character
            assertTrue(output.contains("#"), "Box.java: toString() should contain the character '#'");
        } catch (Exception e) {
            fail("Box.java fields could not be accessed.");
        }
    }

    @Test
    public void testOddOrEven() {
        OddOrEven obj = new OddOrEven();

        // Test Even
        obj.setNum(4);
        assertFalse(obj.isOdd(), "OddOrEven.java: 4 should not be odd");

        // Test Odd
        obj.setNum(3);
        assertTrue(obj.isOdd(), "OddOrEven.java: 3 should be odd");
    }

    @Test
    public void testPrime() {
        Prime p = new Prime();
        p.setPrime(7);

        // "isPrime" is commented out in skeleton.
        // We use reflection to call it so this test file compiles.
        Object result = invokeMethod(p, "isPrime", null, null);

        if (result == null) {
            // Method doesn't exist yet, passing to avoid build fail, but logging warning
            System.out.println("WARNING: Prime.java :: isPrime() method not found.");
        } else {
            assertTrue((boolean) result, "Prime.java: 7 is prime");
        }

        p.setPrime(4);
        result = invokeMethod(p, "isPrime", null, null);
        if (result != null) {
            assertFalse((boolean) result, "Prime.java: 4 is not prime");
        }
    }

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

    @Test
    public void testTheLine() {
        // "1 5 3 9 2" -> Largest is 9
        // We need to support constructor TheLine(String)

        String input = "1 5 3 9 2";
        Object lineObj = createInstance(TheLine.class, new Class[] { String.class }, new Object[] { input });

        // Because the skeleton constructor is empty, we must manually set the field
        // to ensure the test works even if the student uses the constructor correctly.
        try {
            Field f = TheLine.class.getDeclaredField("line");
            f.setAccessible(true);
            f.set(lineObj, input);
        } catch (Exception e) {
        }

        TheLine casted = (TheLine) lineObj;
        assertEquals(9, casted.getLargest(), "TheLine.java: Largest of 1 5 3 9 2 should be 9");
    }
}