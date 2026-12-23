package com.example.data

import com.example.data.model.GeoLocationType
import com.example.data.model.GeoLocationWithIpa
import com.example.data.model.IpaPronunciation
import com.example.data.model.IpaSymbolGuide

/**
 * Registry storing all US cities and states along with their IPA representations.
 */
object IpaGeographyRegistry {

    // Common IPA symbols used in US geography names with pronunciation keys
    val ipaSymbolKey: List<IpaSymbolGuide> = listOf(
        IpaSymbolGuide("ˈ", "Primary Stress", "about [əˈbaʊt]", "Boise [ˈbɔɪsi], Dallas [ˈdæləs]"),
        IpaSymbolGuide("ˌ", "Secondary Stress", "photographic [ˌfoʊtəˈɡræfɪk]", "California [ˌkælɪˈfɔːrnjə]"),
        IpaSymbolGuide("ə", "Schwa (neutral vowel)", "comma, ago", "Nevada [nəˈvædə], Helena [ˈhɛlɪnə]"),
        IpaSymbolGuide("æ", "Short A", "cat, trap", "Spokane [spoʊˈkæn], Dallas [ˈdæləs]"),
        IpaSymbolGuide("ɔː", "Broad O / AW", "thought, law", "Arkansas [ˈɑːrkənsɔː], Mackinac [ˈmækɪnɔː]"),
        IpaSymbolGuide("ʊ", "Short OO", "book, foot", "Worcester [ˈwʊstər]"),
        IpaSymbolGuide("uː", "Long OO", "goose, tool", "Tucson [ˈtuːsɒn], Honolulu [ˌhɒnəˈluːluː]"),
        IpaSymbolGuide("ɪ", "Short I", "bit, pin", "Kissimmee [kɪˈsɪmiː], Illinois [ˌɪlɪˈnɔɪ]"),
        IpaSymbolGuide("iː", "Long E", "fleece, see", "Pierre [pɪər], Boise [ˈbɔɪsi]"),
        IpaSymbolGuide("ʃ", "SH sound", "ship, wish", "Cheyenne [ʃaɪˈæn], Michigan [ˈmɪʃɪɡən]"),
        IpaSymbolGuide("ʒ", "ZH sound", "vision, measure", "Baton Rouge [ˌbætən ˈruːʒ]"),
        IpaSymbolGuide("ŋ", "NG sound", "sing, ring", "Washington [ˈwɒʃɪŋtən], Lansing [ˈlænsɪŋ]")
    )

    // Cached collection of all US locations mapped with their IPA structures
    val allLocationsWithIpa: List<GeoLocationWithIpa> by lazy {
        val list = mutableListOf<GeoLocationWithIpa>()

        // 1. States
        USGeographyData.states.forEach { state ->
            list.add(
                GeoLocationWithIpa(
                    id = "state_${state.id}",
                    name = state.name,
                    type = GeoLocationType.STATE,
                    stateCode = state.postalCode,
                    stateName = state.name,
                    ipaPronunciation = IpaPronunciation(
                        ipa = state.ipa,
                        respelling = state.phonetic,
                        primaryStressIndex = state.stressIndex,
                        note = state.pronunciationTips
                    ),
                    syllables = state.syllables,
                    stressIndex = state.stressIndex,
                    nicknameOrSubtitle = state.nickname,
                    funFactOrTip = state.funFact,
                    isTricky = false,
                    commonMispronunciation = null
                )
            )

            // 2. State Capital
            list.add(
                GeoLocationWithIpa(
                    id = "capital_${state.capital.name}_${state.id}",
                    name = state.capital.name,
                    type = GeoLocationType.CAPITAL_CITY,
                    stateCode = state.postalCode,
                    stateName = state.name,
                    ipaPronunciation = IpaPronunciation(
                        ipa = state.capital.ipa,
                        respelling = state.capital.phonetic,
                        primaryStressIndex = state.capital.stressIndex,
                        note = state.capital.pronunciationTip
                    ),
                    syllables = state.capital.syllables,
                    stressIndex = state.capital.stressIndex,
                    nicknameOrSubtitle = "Capital of ${state.name}",
                    funFactOrTip = state.capital.pronunciationTip,
                    isTricky = state.capital.isTricky,
                    commonMispronunciation = state.capital.commonMispronunciation
                )
            )

            // 3. Famous Cities
            state.famousCities.forEach { city ->
                list.add(
                    GeoLocationWithIpa(
                        id = "city_${city.name}_${city.stateCode}",
                        name = city.name,
                        type = GeoLocationType.CITY,
                        stateCode = city.stateCode,
                        stateName = city.stateName,
                        ipaPronunciation = IpaPronunciation(
                            ipa = city.ipa,
                            respelling = city.phonetic,
                            primaryStressIndex = city.stressIndex,
                            note = city.pronunciationTip
                        ),
                        syllables = city.syllables,
                        stressIndex = city.stressIndex,
                        nicknameOrSubtitle = "City in ${state.name}",
                        funFactOrTip = city.pronunciationTip,
                        isTricky = city.isTricky,
                        commonMispronunciation = city.commonMispronunciation
                    )
                )
            }
        }

        list.distinctBy { it.id }
    }

    /**
     * Look up location with its IPA representation by exact or case-insensitive name.
     */
    fun findLocation(name: String, stateCode: String? = null): GeoLocationWithIpa? {
        val trimmed = name.trim()
        return allLocationsWithIpa.firstOrNull { loc ->
            val nameMatch = loc.name.equals(trimmed, ignoreCase = true)
            if (stateCode != null) {
                nameMatch && loc.stateCode.equals(stateCode.trim(), ignoreCase = true)
            } else {
                nameMatch
            }
        }
    }

    /**
     * Get a formatted display string with name directly alongside its IPA.
     * E.g. "Worcester /ˈwʊstər/" or "Worcester, MA /ˈwʊstər/"
     */
    fun getDisplayNameWithIpa(name: String, stateCode: String? = null): String {
        val loc = findLocation(name, stateCode)
        return loc?.fullLocationWithIpa ?: name
    }
}
