package my.lspmi.usk

import my.lspmi.usk.ui.components.extractInitials
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidationTest {
    @Test
    fun usernameRegex_acceptsValidUsernames() {
        assertTrue("mike_123".matches(USERNAME_REGEX))
        assertTrue("user-name".matches(USERNAME_REGEX))
        assertTrue("abc".matches(USERNAME_REGEX))
    }

    @Test
    fun usernameRegex_rejectsInvalidUsernames() {
        assertFalse("ab".matches(USERNAME_REGEX))
        assertFalse("User123".matches(USERNAME_REGEX))
        assertFalse("user name".matches(USERNAME_REGEX))
        assertFalse("abcdefghijklmnop".matches(USERNAME_REGEX))
    }

    @Test
    fun phoneRegex_acceptsCommonDomesticAndInternationalNumbers() {
        assertTrue("0812345678".matches(PHONE_REGEX))
        assertTrue("081234567890".matches(PHONE_REGEX))
        assertTrue("0812345678901".matches(PHONE_REGEX))
        assertTrue("0812-3456-7890".matches(PHONE_REGEX))
        assertTrue("+6281234567890".matches(PHONE_REGEX))
    }

    @Test
    fun phoneRegex_rejectsInvalidNumbers() {
        assertFalse("12345".matches(PHONE_REGEX))
        assertFalse("abcdefghij".matches(PHONE_REGEX))
        assertFalse("".matches(PHONE_REGEX))
    }

    @Test
    fun extractInitials_handlesSingleMultiAndBlankNames() {
        assertEquals("U", extractInitials(null))
        assertEquals("U", extractInitials("   "))
        assertEquals("BU", extractInitials("Budi"))
        assertEquals("BS", extractInitials("Budi Santoso"))
        assertEquals("AP", extractInitials("Andi Wijaya Putra"))
    }
}
