package com.example.baismcw2

import org.junit.Assert.assertEquals
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun trimsSpacesAroundName() {
        assertEquals("Cześć, Ada!", greetingMessage(" Ada "))
    }
}