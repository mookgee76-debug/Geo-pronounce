package com.example.data.model

/**
 * Detailed International Phonetic Alphabet (IPA) representation data structure.
 */
data class IpaPronunciation(
    val ipa: String,                      // e.g. "/ˌkælɪˈfɔːrnjə/"
    val respelling: String,               // e.g. "kal-uh-FOR-nyuh"
    val ipaSyllables: List<String> = emptyList(), // e.g. ["ˌkæl", "ɪ", "ˈfɔːrn", "jə"]
    val primaryStressIndex: Int = 0,
    val note: String? = null
) {
    /**
     * Clean representation without slashes or brackets for inline badges.
     */
    val cleanIpa: String
        get() = ipa.removePrefix("/").removeSuffix("/").removePrefix("[").removeSuffix("]")

    /**
     * Standard bracketed display format: [ˈwʊstər]
     */
    val bracketed: String
        get() = "[$cleanIpa]"

    /**
     * Standard slashed phonemic format: /ˈwʊstər/
     */
    val slashed: String
        get() = "/$cleanIpa/"
}

enum class GeoLocationType(val label: String) {
    STATE("State"),
    CAPITAL_CITY("Capital"),
    CITY("City")
}

/**
 * Unified data structure storing a US city or state alongside its IPA representation.
 */
data class GeoLocationWithIpa(
    val id: String,
    val name: String,
    val type: GeoLocationType,
    val stateCode: String,
    val stateName: String,
    val ipaPronunciation: IpaPronunciation,
    val syllables: List<String>,
    val stressIndex: Int,
    val nicknameOrSubtitle: String = "",
    val funFactOrTip: String = "",
    val isTricky: Boolean = false,
    val commonMispronunciation: String? = null
) {
    /**
     * Formatted string showing name directly alongside its IPA representation.
     * Example: "Worcester /ˈwʊstər/" or "Illinois /ˌɪlɪˈnɔɪ/"
     */
    val nameWithIpa: String
        get() = "$name ${ipaPronunciation.slashed}"

    /**
     * Formatted string with full location and IPA.
     * Example: "Worcester, MA /ˈwʊstər/"
     */
    val fullLocationWithIpa: String
        get() = if (type == GeoLocationType.STATE) {
            "$name ${ipaPronunciation.slashed}"
        } else {
            "$name, $stateCode ${ipaPronunciation.slashed}"
        }

    /**
     * Short display with bracketed IPA.
     * Example: "Des Moines [də ˈmɔɪn]"
     */
    val nameWithBracketedIpa: String
        get() = "$name ${ipaPronunciation.bracketed}"
}

/**
 * Guide entry for understanding common IPA symbols used in US place names.
 */
data class IpaSymbolGuide(
    val symbol: String,
    val soundName: String,
    val exampleWord: String,
    val geoExample: String
)
