package fr.lachemoilagrappe.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class PhoneNumberHelperTest {

    private lateinit var helper: PhoneNumberHelper

    @Before
    fun setup() {
        helper = PhoneNumberHelper()
    }

    @Test
    fun `normalize formats French number to E164`() {
        assertEquals("+33612345678", helper.normalize("06 12 34 56 78"))
        assertEquals("+33145678900", helper.normalize("01.45.67.89.00"))
    }

    @Test
    fun `isFixedLine returns true for French landlines 01-05 and false for mobiles 06-07`() {
        assertTrue(helper.isFixedLine("0145678900"))
        assertTrue(helper.isFixedLine("+33473123456"))
        assertFalse(helper.isFixedLine("0612345678"))
        assertFalse(helper.isFixedLine("+33712345678"))
        assertFalse(helper.isFixedLine("0912345678"))
    }

    @Test
    fun `isMobileNumber returns true for 06 and 07 and false for 01`() {
        assertTrue(helper.isMobileNumber("0612345678"))
        assertTrue(helper.isMobileNumber("+33712345678"))
        assertFalse(helper.isMobileNumber("0145678900"))
    }

    @Test
    fun `isForeignNumber returns true for non French country codes`() {
        assertTrue(helper.isForeignNumber("+447911123456"))
        assertTrue(helper.isForeignNumber("00447911123456"))
        assertTrue(helper.isForeignNumber("+1 202 555 0123"))
        assertTrue(helper.isForeignNumber("+212612345678"))
    }

    @Test
    fun `isForeignNumber returns true for unknown international country code`() {
        assertTrue(helper.isForeignNumber("+999123456789"))
    }

    @Test
    fun `isForeignNumber returns false for French metropolitan numbers`() {
        assertFalse(helper.isForeignNumber("0612345678"))
        assertFalse(helper.isForeignNumber("+33612345678"))
        assertFalse(helper.isForeignNumber("0033145678900"))
        assertFalse(helper.isForeignNumber("3646"))
    }

    @Test
    fun `isForeignNumber returns false for French overseas territories`() {
        assertFalse(helper.isForeignNumber("+262692123456"))
        assertFalse(helper.isForeignNumber("+590690123456"))
        assertFalse(helper.isForeignNumber("+596696123456"))
        assertFalse(helper.isForeignNumber("+687751234"))
    }

    @Test
    fun `isForeignNumber returns false for blank or hidden numbers`() {
        assertFalse(helper.isForeignNumber(null))
        assertFalse(helper.isForeignNumber(""))
        assertFalse(helper.isForeignNumber("Numéro masqué"))
    }
}
