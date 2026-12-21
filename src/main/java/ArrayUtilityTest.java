import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArrayUtilityTest {

    ArrayUtility utility = new ArrayUtility();

    @Test
    void testMaximum() {
        assertEquals(10,
            utility.findMax(new int[]{2, 10, 5}));
    }

    @Test
    void testSum() {
        assertEquals(17,
            utility.sum(new int[]{2, 10, 5}));
    }

    @Test
    void testSingleElement() {
        assertEquals(5,
            utility.findMax(new int[]{5}));
    }

    @Test
    void testEmptyArray() {
        assertThrows(
            ArrayIndexOutOfBoundsException.class,
            () -> utility.findMax(new int[]{})
        );
    }
}
