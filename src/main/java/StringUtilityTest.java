import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringUtilityTest {

    StringUtility utility = new StringUtility();

    @Test
    void testReverse() {
        assertEquals("olleh", utility.reverse("hello"));
    }

    @Test
    void testPalindrome() {
        assertTrue(utility.isPalindrome("madam"));
    }

    @Test
    void testNotPalindrome() {
        assertFalse(utility.isPalindrome("hello"));
    }

    @Test
    void testEmptyString() {
        assertTrue(utility.isEmpty(""));
    }

    @Test
    void testNullString() {
        assertThrows(
            NullPointerException.class,
            () -> utility.reverse(null)
        );
    }
}
