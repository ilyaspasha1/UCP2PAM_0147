package com.ilyas.ternakku

import com.ilyas.ternakku.utils.ValidationUtils
import org.junit.Test
import org.junit.Assert.*

class ValidationUtilsTest {

    @Test
    fun `isValidPassword returns true for 8 or more characters`() {
        assertTrue(ValidationUtils.isValidPassword("password123"))
        assertTrue(ValidationUtils.isValidPassword("12345678"))
    }

    @Test
    fun `isValidPassword returns false for less than 8 characters`() {
        assertFalse(ValidationUtils.isValidPassword("short"))
        assertFalse(ValidationUtils.isValidPassword("1234567"))
    }

    @Test
    fun `isNotEmpty returns true for valid strings`() {
        assertTrue(ValidationUtils.isNotEmpty("test"))
        assertTrue(ValidationUtils.isNotEmpty("   test   "))
    }

    @Test
    fun `isNotEmpty returns false for blank strings`() {
        assertFalse(ValidationUtils.isNotEmpty(""))
        assertFalse(ValidationUtils.isNotEmpty("    "))
    }
}
