package com.example

import com.example.data.USGeographyData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun testUSGeographyData_statesCoverage() {
        // Must contain all 50 states + DC
        assertTrue(USGeographyData.states.size >= 50)
        val stateIds = USGeographyData.states.map { it.id }.toSet()
        assertTrue(stateIds.contains("CA"))
        assertTrue(stateIds.contains("NY"))
        assertTrue(stateIds.contains("TX"))
        assertTrue(stateIds.contains("ID"))
        assertTrue(stateIds.contains("IL"))
    }

    @Test
    fun testTrickyCities_hasFamousPicks() {
        val trickyNames = USGeographyData.trickyCities.map { it.name }.toSet()
        assertTrue(trickyNames.contains("Boise"))
        assertTrue(trickyNames.contains("Louisville"))
        assertTrue(trickyNames.contains("Worcester"))
        assertTrue(trickyNames.contains("Spokane"))
        assertTrue(trickyNames.contains("Des Moines"))
    }

    @Test
    fun testQuizBank_isConfigured() {
        assertTrue(USGeographyData.quizQuestions.isNotEmpty())
        USGeographyData.quizQuestions.forEach { question ->
            assertTrue(question.options.isNotEmpty())
            assertTrue(question.correctIndex in 0 until question.options.size)
            assertNotNull(question.spokenText)
        }
    }

    @Test
    fun testIpaGeographyRegistry_storesCitiesAndStatesWithIpa() {
        val allLocations = com.example.data.IpaGeographyRegistry.allLocationsWithIpa
        assertTrue(allLocations.isNotEmpty())

        // Test state lookup with IPA
        val california = com.example.data.IpaGeographyRegistry.findLocation("California")
        assertNotNull(california)
        assertEquals("/ˌkælɪˈfɔːrnjə/", california?.ipaPronunciation?.slashed)
        assertTrue(california!!.nameWithIpa.contains("California"))
        assertTrue(california.nameWithIpa.contains("/ˌkælɪˈfɔːrnjə/"))

        // Test tricky city lookup with IPA
        val worcester = com.example.data.IpaGeographyRegistry.findLocation("Worcester", "MA")
        assertNotNull(worcester)
        assertEquals("/ˈwʊstər/", worcester?.ipaPronunciation?.slashed)
        assertEquals("Worcester, MA /ˈwʊstər/", worcester?.fullLocationWithIpa)

        // Test Boise soft s IPA
        val boise = com.example.data.IpaGeographyRegistry.findLocation("Boise", "ID")
        assertNotNull(boise)
        assertEquals("/ˈbɔɪsi/", boise?.ipaPronunciation?.slashed)
    }

    @Test
    fun testIpaSymbolKey_isPopulated() {
        val symbols = com.example.data.IpaGeographyRegistry.ipaSymbolKey
        assertTrue(symbols.size >= 10)
        assertTrue(symbols.any { it.symbol == "ˈ" })
        assertTrue(symbols.any { it.symbol == "ə" })
    }
}
