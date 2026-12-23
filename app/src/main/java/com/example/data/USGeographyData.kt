package com.example.data

import com.example.data.model.CityItem
import com.example.data.model.QuizQuestion
import com.example.data.model.USRegion
import com.example.data.model.USState

object USGeographyData {

    val states: List<USState> = listOf(
        USState(
            id = "AL",
            name = "Alabama",
            capital = CityItem(
                name = "Montgomery",
                stateCode = "AL",
                stateName = "Alabama",
                phonetic = "muhnt-GUM-er-ee",
                ipa = "/məntˈɡʌməri/",
                syllables = listOf("Mont", "GOM", "er", "y"),
                stressIndex = 1,
                pronunciationTip = "Stress is on 'GUM', not Mont.",
                isCapital = true
            ),
            phonetic = "al-uh-BAM-uh",
            ipa = "/ˌæləˈbæmə/",
            syllables = listOf("Al", "a", "BAM", "a"),
            stressIndex = 2,
            nickname = "Yellowhammer State",
            region = USRegion.SOUTH,
            postalCode = "AL",
            yearAdmitted = 1819,
            funFact = "Alabama was the first state to declare Christmas a legal holiday in 1836.",
            pronunciationTips = "Emphasis on BAM. All 'a' vowels are short except the unstressed final schwa.",
            famousCities = listOf(
                CityItem("Birmingham", "AL", "Alabama", "BER-ming-ham", "/ˈbɜːrmɪŋhæm/", listOf("Bir", "ming", "ham"), 0, "Unlike UK's 'Brum', Americans pronounce the full '-ham'."),
                CityItem("Mobile", "AL", "Alabama", "moh-BEEL", "/moʊˈbiːl/", listOf("Mo", "BILE"), 1, "Stress is heavily on 'BEEL', not 'moh-buhl'.", isTricky = true, commonMispronunciation = "Don't say MOH-buhl (like mobile phone); it is moh-BEEL.")
            )
        ),
        USState(
            id = "AK",
            name = "Alaska",
            capital = CityItem(
                name = "Juneau",
                stateCode = "AK",
                stateName = "Alaska",
                phonetic = "JOO-noh",
                ipa = "/ˈdʒuːnoʊ/",
                syllables = listOf("Ju", "neau"),
                stressIndex = 0,
                pronunciationTip = "Sounds like the name Juneau/Juno.",
                isCapital = true
            ),
            phonetic = "uh-LAS-kuh",
            ipa = "/əˈlæskə/",
            syllables = listOf("A", "LAS", "ka"),
            stressIndex = 1,
            nickname = "The Last Frontier",
            region = USRegion.WEST,
            postalCode = "AK",
            yearAdmitted = 1959,
            funFact = "Alaska is larger than Texas, California, and Montana combined.",
            pronunciationTips = "Stress is on the middle syllable 'LAS'.",
            famousCities = listOf(
                CityItem("Anchorage", "AK", "Alaska", "ANG-kur-ij", "/ˈæŋkərɪdʒ/", listOf("An", "chor", "age"), 0, "First syllable 'ANG' is stressed, ending like 'ridge'.")
            )
        ),
        USState(
            id = "AZ",
            name = "Arizona",
            capital = CityItem(
                name = "Phoenix",
                stateCode = "AZ",
                stateName = "Arizona",
                phonetic = "FEE-niks",
                ipa = "/ˈfiːnɪks/",
                syllables = listOf("Phoe", "nix"),
                stressIndex = 0,
                pronunciationTip = "Starts with 'FEE', named after the mythical bird.",
                isCapital = true
            ),
            phonetic = "air-uh-ZOH-nuh",
            ipa = "/ˌærɪˈzoʊnə/",
            syllables = listOf("Ar", "i", "ZOH", "na"),
            stressIndex = 2,
            nickname = "The Grand Canyon State",
            region = USRegion.WEST,
            postalCode = "AZ",
            yearAdmitted = 1912,
            funFact = "Home to the Grand Canyon and does not observe Daylight Saving Time.",
            pronunciationTips = "Primary stress on ZOH. Third syllable is strong and long.",
            famousCities = listOf(
                CityItem("Tucson", "AZ", "Arizona", "TOO-sahn", "/ˈtuːsɒn/", listOf("Tuc", "son"), 0, "The first 'c' is completely silent! Never say Tuk-son.", isTricky = true, commonMispronunciation = "Never say TUK-sahn; say TOO-sahn.")
            )
        ),
        USState(
            id = "AR",
            name = "Arkansas",
            capital = CityItem(
                name = "Little Rock",
                stateCode = "AR",
                stateName = "Arkansas",
                phonetic = "LIT-uhl RAHK",
                ipa = "/ˈlɪtəl rɒk/",
                syllables = listOf("Lit", "tle", "Rock"),
                stressIndex = 0,
                pronunciationTip = "Two clear words, stress on LIT.",
                isCapital = true
            ),
            phonetic = "AHR-kuhn-saw",
            ipa = "/ˈɑːrkənsɔː/",
            syllables = listOf("AR", "kan", "sas"),
            stressIndex = 0,
            nickname = "The Natural State",
            region = USRegion.SOUTH,
            postalCode = "AR",
            yearAdmitted = 1836,
            funFact = "By state law passed in 1881, the official pronunciation must end in 'saw'!",
            pronunciationTips = "The final 's' is silent! Pronounce AHR-kuhn-saw, unlike Kansas (KAN-zuhs).",
            famousCities = listOf(
                CityItem("Fayetteville", "AR", "Arkansas", "FAY-it-vil", "/ˈfeɪɪtvɪl/", listOf("Fay", "ette", "ville"), 0, "First syllable rhymes with 'say'.")
            )
        ),
        USState(
            id = "CA",
            name = "California",
            capital = CityItem(
                name = "Sacramento",
                stateCode = "CA",
                stateName = "California",
                phonetic = "sak-ruh-MEN-toh",
                ipa = "/ˌsækrəˈmɛntoʊ/",
                syllables = listOf("Sac", "ra", "MEN", "to"),
                stressIndex = 2,
                pronunciationTip = "Primary accent on 'MEN'.",
                isCapital = true
            ),
            phonetic = "kal-uh-FOR-nyuh",
            ipa = "/ˌkælɪˈfɔːrnjə/",
            syllables = listOf("Cal", "i", "FOR", "nia"),
            stressIndex = 2,
            nickname = "The Golden State",
            region = USRegion.WEST,
            postalCode = "CA",
            yearAdmitted = 1850,
            funFact = "Most populous state and 5th largest economy in the world.",
            pronunciationTips = "Four syllables, primary stress on 'FOR'.",
            famousCities = listOf(
                CityItem("Los Angeles", "CA", "California", "law-SAN-juh-luhs", "/lɔːs ˈændʒələs/", listOf("Los", "AN", "ge", "les"), 1, "In English, 'Angeles' uses a soft 'j' sound /dʒ/."),
                CityItem("San Jose", "CA", "California", "san hoh-ZAY", "/sæn hoʊˈzeɪ/", listOf("San", "ho", "ZAY"), 2, "Spanish 'J' is pronounced like an 'H'.", isTricky = true),
                CityItem("La Jolla", "CA", "California", "luh HOY-uh", "/lə ˈhɔɪə/", listOf("La", "JO", "lla"), 1, "Double 'll' is pronounced like 'y' in yellow.", isTricky = true, commonMispronunciation = "Don't say La JOLL-uh; say luh HOY-uh.")
            )
        ),
        USState(
            id = "CO",
            name = "Colorado",
            capital = CityItem(
                name = "Denver",
                stateCode = "CO",
                stateName = "Colorado",
                phonetic = "DEN-vur",
                ipa = "/ˈdɛnvər/",
                syllables = listOf("Den", "ver"),
                stressIndex = 0,
                pronunciationTip = "Nicknamed the Mile High City.",
                isCapital = true
            ),
            phonetic = "kahl-uh-RAD-oh",
            ipa = "/ˌkɒləˈrædoʊ/",
            syllables = listOf("Col", "o", "RAD", "o"),
            stressIndex = 2,
            nickname = "The Centennial State",
            region = USRegion.WEST,
            postalCode = "CO",
            yearAdmitted = 1876,
            funFact = "Has the highest average elevation of any US state at 6,800 feet.",
            pronunciationTips = "Locals pronounce the third syllable like 'RAD' (rhymes with dad), not 'RAH-doh'.",
            famousCities = listOf(
                CityItem("Buena Vista", "CO", "Colorado", "BYOO-nuh VIS-tuh", "/ˌbjuːnə ˈvɪstə/", listOf("Bue", "na", "Vis", "ta"), 0, "Coloradans pronounce 'Buena' as BYOO-nuh!", isTricky = true, commonMispronunciation = "Locals say BYOO-nuh, not BWAY-nuh.")
            )
        ),
        USState(
            id = "CT",
            name = "Connecticut",
            capital = CityItem(
                name = "Hartford",
                stateCode = "CT",
                stateName = "Connecticut",
                phonetic = "HAHRT-furd",
                ipa = "/ˈhɑːrtfərd/",
                syllables = listOf("Hart", "ford"),
                stressIndex = 0,
                pronunciationTip = "Rhymes with 'dart-ford'.",
                isCapital = true
            ),
            phonetic = "kuh-NET-ih-kut",
            ipa = "/kəˈnɛtɪkət/",
            syllables = listOf("Con", "NET", "i", "cut"),
            stressIndex = 1,
            nickname = "The Constitution State",
            region = USRegion.NORTHEAST,
            postalCode = "CT",
            yearAdmitted = 1788,
            funFact = "First written constitution in history was created here in 1639.",
            pronunciationTips = "The middle 'c' is totally silent! Say kuh-NET-ih-kut, never connect-i-cut.",
            famousCities = listOf(
                CityItem("Greenwich", "CT", "Connecticut", "GREN-itch", "/ˈɡrɛnɪtʃ/", listOf("Green", "wich"), 0, "Pronounced GREN-itch, the 'w' is silent.", isTricky = true)
            )
        ),
        USState(
            id = "DE",
            name = "Delaware",
            capital = CityItem(
                name = "Dover",
                stateCode = "DE",
                stateName = "Delaware",
                phonetic = "DOH-vur",
                ipa = "/ˈdoʊvər/",
                syllables = listOf("Do", "ver"),
                stressIndex = 0,
                pronunciationTip = "Long 'O' sound.",
                isCapital = true
            ),
            phonetic = "DEL-uh-wair",
            ipa = "/ˈdɛləwɛər/",
            syllables = listOf("Del", "a", "ware"),
            stressIndex = 0,
            nickname = "The First State",
            region = USRegion.NORTHEAST,
            postalCode = "DE",
            yearAdmitted = 1787,
            funFact = "First state to ratify the US Constitution on December 7, 1787.",
            pronunciationTips = "Stress on the first syllable 'DEL'.",
            famousCities = listOf(
                CityItem("Wilmington", "DE", "Delaware", "WIL-ming-tuhn", "/ˈwɪlmɪŋtən/", listOf("Wil", "ming", "ton"), 0, "First syllable 'WIL' is stressed.")
            )
        ),
        USState(
            id = "FL",
            name = "Florida",
            capital = CityItem(
                name = "Tallahassee",
                stateCode = "FL",
                stateName = "Florida",
                phonetic = "tal-uh-HAS-ee",
                ipa = "/ˌtæləˈhæsi/",
                syllables = listOf("Tal", "la", "HAS", "see"),
                stressIndex = 2,
                pronunciationTip = "Stress on HAS with short 'a'.",
                isCapital = true
            ),
            phonetic = "FLOR-ih-duh",
            ipa = "/ˈflɔːrɪdə/",
            syllables = listOf("Flor", "i", "da"),
            stressIndex = 0,
            nickname = "The Sunshine State",
            region = USRegion.SOUTH,
            postalCode = "FL",
            yearAdmitted = 1845,
            funFact = "No point in Florida is more than 60 miles from the ocean.",
            pronunciationTips = "First syllable 'FLOR' is stressed.",
            famousCities = listOf(
                CityItem("Kissimmee", "FL", "Florida", "kih-SIM-ee", "/kɪˈsɪmiː/", listOf("Kis", "SIM", "mee"), 1, "Stress is strictly on the middle 'SIM'!", isTricky = true, commonMispronunciation = "Don't say KISS-ih-mee; say kih-SIM-ee."),
                CityItem("Miami", "FL", "Florida", "mye-AM-ee", "/maɪˈæmi/", listOf("Mi", "AM", "i"), 1, "Starts with 'my', stress on 'AM'."),
                CityItem("Dunedin", "FL", "Florida", "duh-NEE-din", "/dəˈniːdɪn/", listOf("Dun", "EE", "din"), 1, "Named after Edinburgh, Scotland (Dùn Èideann).", isTricky = true)
            )
        ),
        USState(
            id = "GA",
            name = "Georgia",
            capital = CityItem(
                name = "Atlanta",
                stateCode = "GA",
                stateName = "Georgia",
                phonetic = "at-LAN-tuh",
                ipa = "/ætˈlæntə/",
                syllables = listOf("At", "LAN", "ta"),
                stressIndex = 1,
                pronunciationTip = "Locals often drop the second 't' into 'At-lan-uh'.",
                isCapital = true
            ),
            phonetic = "JOR-juh",
            ipa = "/ˈdʒɔːrdʒə/",
            syllables = listOf("Geor", "gia"),
            stressIndex = 0,
            nickname = "The Peach State",
            region = USRegion.SOUTH,
            postalCode = "GA",
            yearAdmitted = 1788,
            funFact = "Named in honor of King George II of Great Britain.",
            pronunciationTips = "Two smooth syllables: JOR-juh.",
            famousCities = listOf(
                CityItem("Savannah", "GA", "Georgia", "suh-VAN-uh", "/səˈvænə/", listOf("Sa", "VAN", "nah"), 1, "Rhymes with banana.")
            )
        ),
        USState(
            id = "HI",
            name = "Hawaii",
            capital = CityItem(
                name = "Honolulu",
                stateCode = "HI",
                stateName = "Hawaii",
                phonetic = "hahn-uh-LOO-loo",
                ipa = "/ˌhɒnəˈluːluː/",
                syllables = listOf("Hon", "o", "LU", "lu"),
                stressIndex = 2,
                pronunciationTip = "Primary stress on 'LU'.",
                isCapital = true
            ),
            phonetic = "huh-WYE-ee",
            ipa = "/həˈwaɪ.i/",
            syllables = listOf("Ha", "WAI", "i"),
            stressIndex = 1,
            nickname = "The Aloha State",
            region = USRegion.WEST,
            postalCode = "HI",
            yearAdmitted = 1959,
            funFact = "Only US state made entirely of islands and the only state with a royal palace.",
            pronunciationTips = "In Hawaiian, pronounced [həˈvɐjʔi] with an 'okina' glottal stop. Standard US English is huh-WYE-ee.",
            famousCities = listOf(
                CityItem("Hilo", "HI", "Hawaii", "HEE-loh", "/ˈhiːloʊ/", listOf("Hi", "lo"), 0, "Pronounced HEE-loh, not high-loh.")
            )
        ),
        USState(
            id = "ID",
            name = "Idaho",
            capital = CityItem(
                name = "Boise",
                stateCode = "ID",
                stateName = "Idaho",
                phonetic = "BOY-see",
                ipa = "/ˈbɔɪsi/",
                syllables = listOf("Boi", "se"),
                stressIndex = 0,
                pronunciationTip = "Locals insist on the soft 's' sound: BOY-see, NEVER Boy-zee!",
                isCapital = true,
                isTricky = true,
                commonMispronunciation = "Never say BOY-zee! Locals will instantly correct you to BOY-see."
            ),
            phonetic = "EYE-duh-hoh",
            ipa = "/ˈaɪdəhoʊ/",
            syllables = listOf("I", "da", "ho"),
            stressIndex = 0,
            nickname = "The Gem State",
            region = USRegion.WEST,
            postalCode = "ID",
            yearAdmitted = 1890,
            funFact = "Produces about one-third of all potatoes grown in the United States.",
            pronunciationTips = "First syllable EYE is stressed.",
            famousCities = listOf(
                CityItem("Coeur d'Alene", "ID", "Idaho", "kor duh-LANE", "/ˌkɜːr dəˈleɪn/", listOf("Coeur", "d'A", "lene"), 2, "French name meaning 'heart of an awl'. Say kor-duh-LANE.", isTricky = true, commonMispronunciation = "Say kor duh-LANE.")
            )
        ),
        USState(
            id = "IL",
            name = "Illinois",
            capital = CityItem(
                name = "Springfield",
                stateCode = "IL",
                stateName = "Illinois",
                phonetic = "SPRING-feeld",
                ipa = "/ˈsprɪŋfiːld/",
                syllables = listOf("Spring", "field"),
                stressIndex = 0,
                pronunciationTip = "Capital home of Abraham Lincoln.",
                isCapital = true
            ),
            phonetic = "il-uh-NOY",
            ipa = "/ˌɪlɪˈnɔɪ/",
            syllables = listOf("Il", "li", "NOIS"),
            stressIndex = 2,
            nickname = "The Prairie State",
            region = USRegion.MIDWEST,
            postalCode = "IL",
            yearAdmitted = 1818,
            funFact = "The final 's' in Illinois is completely silent; saying 'Illinoise' is a faux pas.",
            pronunciationTips = "Silence the 's'! Say il-uh-NOY.",
            famousCities = listOf(
                CityItem("Chicago", "IL", "Illinois", "shih-KAH-goh", "/ʃɪˈkɑːɡoʊ/", listOf("Chi", "CA", "go"), 1, "Starts with 'sh' sound, not 'ch'."),
                CityItem("Cairo", "IL", "Illinois", "KAY-roh", "/ˈkeɪroʊ/", listOf("Cai", "ro"), 0, "Unlike Cairo Egypt, the Illinois city is pronounced KAY-roh!", isTricky = true, commonMispronunciation = "In Illinois, it's KAY-roh, not KYE-roh.")
            )
        ),
        USState(
            id = "IN",
            name = "Indiana",
            capital = CityItem(
                name = "Indianapolis",
                stateCode = "IN",
                stateName = "Indiana",
                phonetic = "in-dee-uh-NAP-uh-lis",
                ipa = "/ˌɪndiəˈnæpəlɪs/",
                syllables = listOf("In", "di", "a", "NAP", "o", "lis"),
                stressIndex = 3,
                pronunciationTip = "Primary stress on 'NAP'.",
                isCapital = true
            ),
            phonetic = "in-dee-AN-uh",
            ipa = "/ˌɪndiˈænə/",
            syllables = listOf("In", "di", "AN", "a"),
            stressIndex = 2,
            nickname = "The Hoosier State",
            region = USRegion.MIDWEST,
            postalCode = "IN",
            yearAdmitted = 1816,
            funFact = "Home of the Indianapolis 500, the greatest spectacle in racing.",
            pronunciationTips = "Four syllables with primary stress on 'AN'.",
            famousCities = listOf(
                CityItem("Fort Wayne", "IN", "Indiana", "fort WAYN", "/fɔːrt weɪn/", listOf("Fort", "Wayne"), 1, "Two clear words.")
            )
        ),
        USState(
            id = "IA",
            name = "Iowa",
            capital = CityItem(
                name = "Des Moines",
                stateCode = "IA",
                stateName = "Iowa",
                phonetic = "duh MOYN",
                ipa = "/də ˈmɔɪn/",
                syllables = listOf("Des", "Moines"),
                stressIndex = 1,
                pronunciationTip = "Both 's' letters are completely silent! Say duh MOYN.",
                isCapital = true,
                isTricky = true,
                commonMispronunciation = "Never say dez-MOYNZ! Both 's' letters are silent: duh MOYN."
            ),
            phonetic = "EYE-oh-wuh",
            ipa = "/ˈaɪoʊwə/",
            syllables = listOf("I", "o", "wa"),
            stressIndex = 0,
            nickname = "The Hawkeye State",
            region = USRegion.MIDWEST,
            postalCode = "IA",
            yearAdmitted = 1846,
            funFact = "Produces more corn and soybeans than any other state.",
            pronunciationTips = "First syllable EYE is strongly stressed.",
            famousCities = listOf(
                CityItem("Dubuque", "IA", "Iowa", "duh-BYOOK", "/dəˈbjuːk/", listOf("Du", "buque"), 1, "Ends like 'byook', rhyming with fluke.", isTricky = true)
            )
        ),
        USState(
            id = "KS",
            name = "Kansas",
            capital = CityItem(
                name = "Topeka",
                stateCode = "KS",
                stateName = "Kansas",
                phonetic = "tuh-PEE-kuh",
                ipa = "/təˈpiːkə/",
                syllables = listOf("To", "PEE", "ka"),
                stressIndex = 1,
                pronunciationTip = "Middle syllable PEE has long 'e'.",
                isCapital = true
            ),
            phonetic = "KAN-zuhs",
            ipa = "/ˈkænzəs/",
            syllables = listOf("Kan", "sas"),
            stressIndex = 0,
            nickname = "The Sunflower State",
            region = USRegion.MIDWEST,
            postalCode = "KS",
            yearAdmitted = 1861,
            funFact = "Geographic center of the 48 contiguous United States.",
            pronunciationTips = "Notice the 's' is sounded here, unlike in Arkansas!",
            famousCities = listOf(
                CityItem("Wichita", "KS", "Kansas", "WICH-ih-taw", "/ˈwɪtʃɪtɔː/", listOf("Wich", "i", "ta"), 0, "First syllable rhymes with 'rich'.")
            )
        ),
        USState(
            id = "KY",
            name = "Kentucky",
            capital = CityItem(
                name = "Frankfort",
                stateCode = "KY",
                stateName = "Kentucky",
                phonetic = "FRANK-furt",
                ipa = "/ˈfræŋkfərt/",
                syllables = listOf("Frank", "fort"),
                stressIndex = 0,
                pronunciationTip = "Stress on FRANK.",
                isCapital = true
            ),
            phonetic = "ken-TUK-ee",
            ipa = "/kɛnˈtʌki/",
            syllables = listOf("Ken", "TUCK", "y"),
            stressIndex = 1,
            nickname = "The Bluegrass State",
            region = USRegion.SOUTH,
            postalCode = "KY",
            yearAdmitted = 1792,
            funFact = "Home to Mammoth Cave, the world's longest known cave system.",
            pronunciationTips = "Middle syllable TUK is stressed.",
            famousCities = listOf(
                CityItem("Louisville", "KY", "Kentucky", "LOO-ee-vuhl", "/ˈluːivəl/", listOf("Lou", "is", "ville"), 0, "Locals say LOO-ee-vuhl or LOO-uh-vuhl. Never LEWIS-ville!", isTricky = true, commonMispronunciation = "Never say LEWIS-ville! Pronounce LOO-ee-vuhl or LUHV-uhl."),
                CityItem("Versailles", "KY", "Kentucky", "ver-SAYLZ", "/vərˈseɪlz/", listOf("Ver", "sailles"), 1, "Unlike France, Kentuckians pronounce it ver-SAYLZ!", isTricky = true, commonMispronunciation = "In Kentucky it is ver-SAYLZ, not French ver-SY.")
            )
        ),
        USState(
            id = "LA",
            name = "Louisiana",
            capital = CityItem(
                name = "Baton Rouge",
                stateCode = "LA",
                stateName = "Louisiana",
                phonetic = "BAT-uhn ROOZH",
                ipa = "/ˌbætən ˈruːʒ/",
                syllables = listOf("Ba", "ton", "Rouge"),
                stressIndex = 2,
                pronunciationTip = "French for 'Red Stick'. ROOZH has soft zh sound.",
                isCapital = true
            ),
            phonetic = "loo-EE-zee-an-uh",
            ipa = "/luˌiːziˈænə/",
            syllables = listOf("Lou", "i", "si", "AN", "a"),
            stressIndex = 3,
            nickname = "The Pelican State",
            region = USRegion.SOUTH,
            postalCode = "LA",
            yearAdmitted = 1812,
            funFact = "The only state divided into parishes rather than counties.",
            pronunciationTips = "Often shortened in the South to loo-ZEE-an-uh.",
            famousCities = listOf(
                CityItem("New Orleans", "LA", "Louisiana", "new OR-leenz", "/nuː ˈɔːrliːnz/", listOf("New", "Or", "leans"), 1, "Locals say new OR-leenz or new OR-luhnz, never new or-LEENZ.", isTricky = true),
                CityItem("Natchitoches", "LA", "Louisiana", "NAK-uh-tush", "/ˈnækətəʃ/", listOf("Natch", "i", "to", "ches"), 0, "Famous Louisiana city pronounced NAK-uh-tush!", isTricky = true, commonMispronunciation = "Don't say natch-ih-TOH-chez; say NAK-uh-tush.")
            )
        ),
        USState(
            id = "ME",
            name = "Maine",
            capital = CityItem(
                name = "Augusta",
                stateCode = "ME",
                stateName = "Maine",
                phonetic = "aw-GUS-tuh",
                ipa = "/ɔːˈɡʌstə/",
                syllables = listOf("Au", "GUS", "ta"),
                stressIndex = 1,
                pronunciationTip = "Stress on GUS.",
                isCapital = true
            ),
            phonetic = "MAYN",
            ipa = "/meɪn/",
            syllables = listOf("Maine"),
            stressIndex = 0,
            nickname = "The Pine Tree State",
            region = USRegion.NORTHEAST,
            postalCode = "ME",
            yearAdmitted = 1820,
            funFact = "The only state whose name consists of just one syllable.",
            pronunciationTips = "Single syllable rhyming with train.",
            famousCities = listOf(
                CityItem("Bangor", "ME", "Maine", "BANG-gor", "/ˈbæŋɡɔːr/", listOf("Ban", "gor"), 0, "Say BANG-gor, not ban-GORE.")
            )
        ),
        USState(
            id = "MD",
            name = "Maryland",
            capital = CityItem(
                name = "Annapolis",
                stateCode = "MD",
                stateName = "Maryland",
                phonetic = "uh-NAP-uh-lis",
                ipa = "/əˈnæpəlɪs/",
                syllables = listOf("An", "NAP", "o", "lis"),
                stressIndex = 1,
                pronunciationTip = "Home of the US Naval Academy.",
                isCapital = true
            ),
            phonetic = "MAIR-uh-luhnd",
            ipa = "/ˈmɛrələnd/",
            syllables = listOf("Ma", "ry", "land"),
            stressIndex = 0,
            nickname = "The Old Line State",
            region = USRegion.SOUTH,
            postalCode = "MD",
            yearAdmitted = 1788,
            funFact = "Francis Scott Key wrote 'The Star-Spangled Banner' at Fort McHenry.",
            pronunciationTips = "Locals blend into MAIR-luhnd or MUR-lind.",
            famousCities = listOf(
                CityItem("Baltimore", "MD", "Maryland", "BAWL-tih-mor", "/ˈbɔːltɪmɔːr/", listOf("Bal", "ti", "more"), 0, "Locals often pronounce it 'Bawl-mer'.")
            )
        ),
        USState(
            id = "MA",
            name = "Massachusetts",
            capital = CityItem(
                name = "Boston",
                stateCode = "MA",
                stateName = "Massachusetts",
                phonetic = "BAW-stuhn",
                ipa = "/ˈbɔːstən/",
                syllables = listOf("Bos", "ton"),
                stressIndex = 0,
                pronunciationTip = "First syllable 'BAW' is broad.",
                isCapital = true
            ),
            phonetic = "mas-uh-CHOO-sits",
            ipa = "/ˌmæsəˈtʃuːsɪts/",
            syllables = listOf("Mass", "a", "CHOO", "setts"),
            stressIndex = 2,
            nickname = "The Bay State",
            region = USRegion.NORTHEAST,
            postalCode = "MA",
            yearAdmitted = 1788,
            funFact = "Basketball and volleyball were both invented in Massachusetts.",
            pronunciationTips = "Primary stress on CHOO.",
            famousCities = listOf(
                CityItem("Worcester", "MA", "Massachusetts", "WOOS-ter", "/ˈwʊstər/", listOf("Wor", "ces", "ter"), 0, "Classic test of local knowledge! Say WOOS-ter, rhyming with rooster's foot.", isTricky = true, commonMispronunciation = "Never say WAR-chester or WOR-cess-ter! It is WOOS-ter."),
                CityItem("Gloucester", "MA", "Massachusetts", "GLAW-ster", "/ˈɡlɔːstər/", listOf("Glou", "ces", "ter"), 0, "Say GLAW-ster, not glow-chester.", isTricky = true),
                CityItem("Quincy", "MA", "Massachusetts", "KWIN-zee", "/ˈkwɪnzi/", listOf("Quin", "cy"), 0, "Locals pronounce with a 'z': KWIN-zee, not kwin-see.", isTricky = true)
            )
        ),
        USState(
            id = "MI",
            name = "Michigan",
            capital = CityItem(
                name = "Lansing",
                stateCode = "MI",
                stateName = "Michigan",
                phonetic = "LAN-sing",
                ipa = "/ˈlænsɪŋ/",
                syllables = listOf("Lan", "sing"),
                stressIndex = 0,
                pronunciationTip = "Stress on LAN.",
                isCapital = true
            ),
            phonetic = "MISH-ih-guhn",
            ipa = "/ˈmɪʃɪɡən/",
            syllables = listOf("Mich", "i", "gan"),
            stressIndex = 0,
            nickname = "The Great Lakes State",
            region = USRegion.MIDWEST,
            postalCode = "MI",
            yearAdmitted = 1837,
            funFact = "The only state divided into two large peninsulas (Lower and Upper).",
            pronunciationTips = "Starts with 'MISH' (like wish), not Mitch.",
            famousCities = listOf(
                CityItem("Detroit", "MI", "Michigan", "dee-TROYT", "/dɪˈtrɔɪt/", listOf("De", "TROIT"), 1, "Stress on TROIT."),
                CityItem("Mackinac Island", "MI", "Michigan", "MAK-in-aw EYE-luhnd", "/ˈmækɪnɔː/", listOf("Mack", "i", "nac"), 0, "Spelled with a 'c' but pronounced MAK-in-aw!", isTricky = true, commonMispronunciation = "Never pronounce the 'c' at the end; say MAK-in-aw.")
            )
        ),
        USState(
            id = "MN",
            name = "Minnesota",
            capital = CityItem(
                name = "Saint Paul",
                stateCode = "MN",
                stateName = "Minnesota",
                phonetic = "saynt PAWL",
                ipa = "/seɪnt pɔːl/",
                syllables = listOf("Saint", "Paul"),
                stressIndex = 1,
                pronunciationTip = "Forms the Twin Cities with Minneapolis.",
                isCapital = true
            ),
            phonetic = "min-uh-SOH-tuh",
            ipa = "/ˌmɪnɪˈsoʊtə/",
            syllables = listOf("Min", "ne", "SO", "ta"),
            stressIndex = 2,
            nickname = "The North Star State",
            region = USRegion.MIDWEST,
            postalCode = "MN",
            yearAdmitted = 1858,
            funFact = "Known as the Land of 10,000 Lakes (actually has 11,842).",
            pronunciationTips = "Stress on SOH with a round 'o'.",
            famousCities = listOf(
                CityItem("Minneapolis", "MN", "Minnesota", "min-ee-AP-uh-lis", "/ˌmɪniˈæpəlɪs/", listOf("Min", "ne", "AP", "o", "lis"), 2, "Stress on 'AP'.")
            )
        ),
        USState(
            id = "MS",
            name = "Mississippi",
            capital = CityItem(
                name = "Jackson",
                stateCode = "MS",
                stateName = "Mississippi",
                phonetic = "JAK-suhn",
                ipa = "/ˈdʒæksən/",
                syllables = listOf("Jack", "son"),
                stressIndex = 0,
                pronunciationTip = "Named for Andrew Jackson.",
                isCapital = true
            ),
            phonetic = "mis-uh-SIP-ee",
            ipa = "/ˌmɪsɪˈsɪpi/",
            syllables = listOf("Mis", "sis", "SIP", "pi"),
            stressIndex = 2,
            nickname = "The Magnolia State",
            region = USRegion.SOUTH,
            postalCode = "MS",
            yearAdmitted = 1817,
            funFact = "Famous spelling mnemonic: M-I-S-S-I-S-S-I-P-P-I.",
            pronunciationTips = "Stress on SIP.",
            famousCities = listOf(
                CityItem("Biloxi", "MS", "Mississippi", "buh-LUK-see", "/bəˈlʌksi/", listOf("Bi", "LOX", "i"), 1, "Locals pronounce it buh-LUK-see.", isTricky = true)
            )
        ),
        USState(
            id = "MO",
            name = "Missouri",
            capital = CityItem(
                name = "Jefferson City",
                stateCode = "MO",
                stateName = "Missouri",
                phonetic = "JEF-er-suhn SIT-ee",
                ipa = "/ˈdʒɛfərsən ˈsɪti/",
                syllables = listOf("Jef", "fer", "son", "Cit", "y"),
                stressIndex = 0,
                pronunciationTip = "Often called Jeff City.",
                isCapital = true
            ),
            phonetic = "mih-ZUR-ee",
            ipa = "/mɪˈzʊəri/",
            syllables = listOf("Mis", "SOUR", "i"),
            stressIndex = 1,
            nickname = "The Show-Me State",
            region = USRegion.MIDWEST,
            postalCode = "MO",
            yearAdmitted = 1821,
            funFact = "The Gateway Arch in St. Louis is the tallest man-made monument in the US.",
            pronunciationTips = "Some locals say mih-ZUR-uh, while others say mih-ZUR-ee.",
            famousCities = listOf(
                CityItem("Saint Louis", "MO", "Missouri", "saynt LOO-is", "/seɪnt ˈluːɪs/", listOf("Saint", "Lou", "is"), 1, "Unlike Louisville, the 's' in St. Louis IS pronounced!"),
                CityItem("Kansas City", "MO", "Missouri", "KAN-zuhs SIT-ee", "/ˈkænzəs ˈsɪti/", listOf("Kan", "sas", "Cit", "y"), 0, "Spans across the Missouri-Kansas border.")
            )
        ),
        USState(
            id = "MT",
            name = "Montana",
            capital = CityItem(
                name = "Helena",
                stateCode = "MT",
                stateName = "Montana",
                phonetic = "HEL-uh-nuh",
                ipa = "/ˈhɛlɪnə/",
                syllables = listOf("Hel", "e", "na"),
                stressIndex = 0,
                pronunciationTip = "Stress is on the FIRST syllable: HEL-uh-nuh, never huh-LEE-nuh!",
                isCapital = true,
                isTricky = true,
                commonMispronunciation = "Never say huh-LEE-nuh; always say HEL-uh-nuh."
            ),
            phonetic = "mahn-TAN-uh",
            ipa = "/mɒnˈtænə/",
            syllables = listOf("Mon", "TAN", "a"),
            stressIndex = 1,
            nickname = "The Treasure State",
            region = USRegion.WEST,
            postalCode = "MT",
            yearAdmitted = 1889,
            funFact = "Has more cattle than people and contains parts of Yellowstone and Glacier National Parks.",
            pronunciationTips = "Middle syllable TAN is stressed.",
            famousCities = listOf(
                CityItem("Bozeman", "MT", "Montana", "BOHZ-muhn", "/ˈboʊzmən/", listOf("Boze", "man"), 0, "Say BOHZ-muhn, rhyming with nose."),
                CityItem("Missoula", "MT", "Montana", "mih-ZOO-luh", "/mɪˈzuːlə/", listOf("Mis", "SOU", "la"), 1, "Stress on ZOO.")
            )
        ),
        USState(
            id = "NE",
            name = "Nebraska",
            capital = CityItem(
                name = "Lincoln",
                stateCode = "NE",
                stateName = "Nebraska",
                phonetic = "LING-kuhn",
                ipa = "/ˈlɪŋkən/",
                syllables = listOf("Lin", "coln"),
                stressIndex = 0,
                pronunciationTip = "The 'l' in coln is silent.",
                isCapital = true
            ),
            phonetic = "nuh-BRAS-kuh",
            ipa = "/nəˈbræskə/",
            syllables = listOf("Ne", "BRAS", "ka"),
            stressIndex = 1,
            nickname = "The Cornhusker State",
            region = USRegion.MIDWEST,
            postalCode = "NE",
            yearAdmitted = 1867,
            funFact = "Has the only unicameral (single-chamber) state legislature in the US.",
            pronunciationTips = "Stress on BRAS.",
            famousCities = listOf(
                CityItem("Omaha", "NE", "Nebraska", "OH-muh-hah", "/ˈoʊməhɔː/", listOf("O", "ma", "ha"), 0, "First syllable OH is stressed.")
            )
        ),
        USState(
            id = "NV",
            name = "Nevada",
            capital = CityItem(
                name = "Carson City",
                stateCode = "NV",
                stateName = "Nevada",
                phonetic = "KAHR-suhn SIT-ee",
                ipa = "/ˈkɑːrsən ˈsɪti/",
                syllables = listOf("Car", "son", "Cit", "y"),
                stressIndex = 0,
                pronunciationTip = "Named after frontiersman Kit Carson.",
                isCapital = true
            ),
            phonetic = "nuh-VAD-uh",
            ipa = "/nəˈvædə/",
            syllables = listOf("Ne", "VAD", "a"),
            stressIndex = 1,
            nickname = "The Silver State",
            region = USRegion.WEST,
            postalCode = "NV",
            yearAdmitted = 1864,
            funFact = "Locals are very particular about the 'a' sound in the middle syllable.",
            pronunciationTips = "Pronounce the middle syllable 'VAD' with a short 'a' (like 'apple'), NEVER nuh-VAH-duh!",
            famousCities = listOf(
                CityItem("Las Vegas", "NV", "Nevada", "lahs VAY-guhs", "/lɑːs ˈveɪɡəs/", listOf("Las", "Ve", "gas"), 1, "Stress on VAY."),
                CityItem("Reno", "NV", "Nevada", "REE-noh", "/ˈriːnoʊ/", listOf("Re", "no"), 0, "Known as The Biggest Little City in the World.")
            )
        ),
        USState(
            id = "NH",
            name = "New Hampshire",
            capital = CityItem(
                name = "Concord",
                stateCode = "NH",
                stateName = "New Hampshire",
                phonetic = "KAHN-kord",
                ipa = "/ˈkɒŋkərd/",
                syllables = listOf("Con", "cord"),
                stressIndex = 0,
                pronunciationTip = "Locals say KAHN-kurd.",
                isCapital = true
            ),
            phonetic = "noo HAMP-shur",
            ipa = "/nuː ˈhæmpʃər/",
            syllables = listOf("New", "HAMP", "shire"),
            stressIndex = 1,
            nickname = "The Granite State",
            region = USRegion.NORTHEAST,
            postalCode = "NH",
            yearAdmitted = 1788,
            funFact = "State motto is 'Live Free or Die', written by General John Stark.",
            pronunciationTips = "Ending is 'shur' or 'sheer', rarely -shire.",
            famousCities = listOf(
                CityItem("Manchester", "NH", "New Hampshire", "MAN-ches-ter", "/ˈmæntʃɛstər/", listOf("Man", "ches", "ter"), 0, "Largest city in New Hampshire.")
            )
        ),
        USState(
            id = "NJ",
            name = "New Jersey",
            capital = CityItem(
                name = "Trenton",
                stateCode = "NJ",
                stateName = "New Jersey",
                phonetic = "TREN-tuhn",
                ipa = "/ˈtrɛntən/",
                syllables = listOf("Tren", "ton"),
                stressIndex = 0,
                pronunciationTip = "Historic site of George Washington's Delaware crossing.",
                isCapital = true
            ),
            phonetic = "noo JUR-zee",
            ipa = "/nuː ˈdʒɜːrzi/",
            syllables = listOf("New", "JER", "sey"),
            stressIndex = 1,
            nickname = "The Garden State",
            region = USRegion.NORTHEAST,
            postalCode = "NJ",
            yearAdmitted = 1787,
            funFact = "Most densely populated state in the nation.",
            pronunciationTips = "Stress on JUR.",
            famousCities = listOf(
                CityItem("Newark", "NJ", "New Jersey", "NOO-urk", "/ˈnuːərk/", listOf("New", "ark"), 0, "Locals pronounce it in one smooth syllable 'NOO-urk' or 'NORK'.")
            )
        ),
        USState(
            id = "NM",
            name = "New Mexico",
            capital = CityItem(
                name = "Santa Fe",
                stateCode = "NM",
                stateName = "New Mexico",
                phonetic = "SAN-tuh FAY",
                ipa = "/ˌsæntə ˈfeɪ/",
                syllables = listOf("San", "ta", "Fe"),
                stressIndex = 2,
                pronunciationTip = "Oldest state capital in the United States (founded 1610).",
                isCapital = true
            ),
            phonetic = "noo MEK-sih-koh",
            ipa = "/nuː ˈmɛksɪkoʊ/",
            syllables = listOf("New", "MEX", "i", "co"),
            stressIndex = 1,
            nickname = "Land of Enchantment",
            region = USRegion.WEST,
            postalCode = "NM",
            yearAdmitted = 1912,
            funFact = "Santa Fe at 7,199 feet is the highest elevation state capital in the US.",
            pronunciationTips = "Stress on MEK.",
            famousCities = listOf(
                CityItem("Albuquerque", "NM", "New Mexico", "AL-buh-kur-kee", "/ˈælbəkɜːrki/", listOf("Al", "bu", "quer", "que"), 0, "Four distinct syllables: AL-buh-kur-kee.", isTricky = true)
            )
        ),
        USState(
            id = "NY",
            name = "New York",
            capital = CityItem(
                name = "Albany",
                stateCode = "NY",
                stateName = "New York",
                phonetic = "AWL-buh-nee",
                ipa = "/ˈɔːlbəni/",
                syllables = listOf("Al", "ba", "ny"),
                stressIndex = 0,
                pronunciationTip = "First syllable AWL rhymes with ball.",
                isCapital = true
            ),
            phonetic = "noo YORK",
            ipa = "/nuː ˈjɔːrk/",
            syllables = listOf("New", "YORK"),
            stressIndex = 1,
            nickname = "The Empire State",
            region = USRegion.NORTHEAST,
            postalCode = "NY",
            yearAdmitted = 1788,
            funFact = "New York City was the first capital of the United States under the Constitution in 1789.",
            pronunciationTips = "Strong emphasis on YORK.",
            famousCities = listOf(
                CityItem("Schenectady", "NY", "New York", "skuh-NEK-tuh-dee", "/skəˈnɛktədi/", listOf("Sche", "nec", "ta", "dy"), 1, "Mohawk name meaning 'beyond the pines'.", isTricky = true),
                CityItem("Poughkeepsie", "NY", "New York", "puh-KIP-see", "/pəˈkɪpsi/", listOf("Pough", "keep", "sie"), 1, "Stress on KIP: puh-KIP-see.", isTricky = true),
                CityItem("Chili", "NY", "New York", "CHYE-lye", "/ˈtʃaɪlaɪ/", listOf("Chi", "li"), 0, "Unlike the soup chili, this town is pronounced CHYE-lye!", isTricky = true, commonMispronunciation = "Locals say CHYE-lye, not chilly.")
            )
        ),
        USState(
            id = "NC",
            name = "North Carolina",
            capital = CityItem(
                name = "Raleigh",
                stateCode = "NC",
                stateName = "North Carolina",
                phonetic = "RAH-lee",
                ipa = "/ˈrɑːli/",
                syllables = listOf("Ra", "leigh"),
                stressIndex = 0,
                pronunciationTip = "Say RAH-lee, named for Sir Walter Raleigh. Never ray-lee!",
                isCapital = true,
                isTricky = true,
                commonMispronunciation = "Say RAH-lee, not RAY-lee."
            ),
            phonetic = "north kair-uh-LYE-nuh",
            ipa = "/nɔːrθ ˌkærəˈlaɪnə/",
            syllables = listOf("North", "Car", "o", "LI", "na"),
            stressIndex = 3,
            nickname = "The Tar Heel State",
            region = USRegion.SOUTH,
            postalCode = "NC",
            yearAdmitted = 1789,
            funFact = "First in Flight: Wright brothers made the first powered airplane flight at Kitty Hawk.",
            pronunciationTips = "Stress on LYE.",
            famousCities = listOf(
                CityItem("Charlotte", "NC", "North Carolina", "SHAHR-luht", "/ˈʃɑːrlət/", listOf("Char", "lotte"), 0, "Starts with 'sh' sound, not 'ch'.")
            )
        ),
        USState(
            id = "ND",
            name = "North Dakota",
            capital = CityItem(
                name = "Bismarck",
                stateCode = "ND",
                stateName = "North Dakota",
                phonetic = "BIZ-mahrk",
                ipa = "/ˈbɪzmɑːrk/",
                syllables = listOf("Bis", "marck"),
                stressIndex = 0,
                pronunciationTip = "Named in honor of German Chancellor Otto von Bismarck.",
                isCapital = true
            ),
            phonetic = "north duh-KOH-tuh",
            ipa = "/nɔːrθ dəˈkoʊtə/",
            syllables = listOf("North", "Da", "KO", "ta"),
            stressIndex = 2,
            nickname = "The Peace Garden State",
            region = USRegion.MIDWEST,
            postalCode = "ND",
            yearAdmitted = 1889,
            funFact = "Produces more sunflower seeds and honey than any other state.",
            pronunciationTips = "Stress on KOH.",
            famousCities = listOf(
                CityItem("Fargo", "ND", "North Dakota", "FAHR-goh", "/ˈfɑːrɡoʊ/", listOf("Far", "go"), 0, "Largest city in North Dakota.")
            )
        ),
        USState(
            id = "OH",
            name = "Ohio",
            capital = CityItem(
                name = "Columbus",
                stateCode = "OH",
                stateName = "Ohio",
                phonetic = "kuh-LUM-buhs",
                ipa = "/kəˈlʌmbəs/",
                syllables = listOf("Co", "LUM", "bus"),
                stressIndex = 1,
                pronunciationTip = "Stress on LUM.",
                isCapital = true
            ),
            phonetic = "oh-HYE-oh",
            ipa = "/oʊˈhaɪoʊ/",
            syllables = listOf("O", "HI", "o"),
            stressIndex = 1,
            nickname = "The Buckeye State",
            region = USRegion.MIDWEST,
            postalCode = "OH",
            yearAdmitted = 1803,
            funFact = "Known as the Mother of Modern Presidents, 7 US presidents were born here.",
            pronunciationTips = "Three syllables: oh-HYE-oh. Middle syllable is high and clear.",
            famousCities = listOf(
                CityItem("Cincinnati", "OH", "Ohio", "sin-sih-NAT-ee", "/ˌsɪnsɪˈnæti/", listOf("Cin", "cin", "NAT", "i"), 2, "Stress on NAT: sin-sih-NAT-ee."),
                CityItem("Cleveland", "OH", "Ohio", "KLEEV-luhnd", "/ˈkliːvlənd/", listOf("Cleve", "land"), 0, "Stress on KLEEV.")
            )
        ),
        USState(
            id = "OK",
            name = "Oklahoma",
            capital = CityItem(
                name = "Oklahoma City",
                stateCode = "OK",
                stateName = "Oklahoma",
                phonetic = "oh-kluh-HOH-muh SIT-ee",
                ipa = "/ˌoʊkləˈhoʊmə ˈsɪti/",
                syllables = listOf("Ok", "la", "HO", "ma", "Cit", "y"),
                stressIndex = 2,
                pronunciationTip = "Often referred to as OKC.",
                isCapital = true
            ),
            phonetic = "oh-kluh-HOH-muh",
            ipa = "/ˌoʊkləˈhoʊmə/",
            syllables = listOf("Ok", "la", "HO", "ma"),
            stressIndex = 2,
            nickname = "The Sooner State",
            region = USRegion.SOUTH,
            postalCode = "OK",
            yearAdmitted = 1907,
            funFact = "Name comes from Choctaw words 'okla' and 'humma', meaning 'red people'.",
            pronunciationTips = "Third syllable HOH carries the primary stress.",
            famousCities = listOf(
                CityItem("Tulsa", "OK", "Oklahoma", "TUL-suh", "/ˈtʌlsə/", listOf("Tul", "sa"), 0, "Short 'u' sound.")
            )
        ),
        USState(
            id = "OR",
            name = "Oregon",
            capital = CityItem(
                name = "Salem",
                stateCode = "OR",
                stateName = "Oregon",
                phonetic = "SAY-luhm",
                ipa = "/ˈseɪləm/",
                syllables = listOf("Sa", "lem"),
                stressIndex = 0,
                pronunciationTip = "Derived from Hebrew shalom (peace).",
                isCapital = true
            ),
            phonetic = "OR-ih-gun",
            ipa = "/ˈɔːrɪɡən/",
            syllables = listOf("Or", "e", "gon"),
            stressIndex = 0,
            nickname = "The Beaver State",
            region = USRegion.WEST,
            postalCode = "OR",
            yearAdmitted = 1859,
            funFact = "Has Crater Lake, the deepest lake in the US at 1,943 feet.",
            pronunciationTips = "Locals emphasize: it ends in '-gun', NEVER '-gone'! Say OR-ih-gun.",
            famousCities = listOf(
                CityItem("Portland", "OR", "Oregon", "PORT-luhnd", "/ˈpɔːrtlənd/", listOf("Port", "land"), 0, "Named after Portland, Maine by a coin toss in 1845."),
                CityItem("Willamette", "OR", "Oregon", "wih-LAM-it", "/wɪˈlæmɪt/", listOf("Wil", "LAM", "ette"), 1, "Famous mnemonic: 'It's Willamette, dammit!'", isTricky = true, commonMispronunciation = "Say wih-LAM-it, never will-uh-MET.")
            )
        ),
        USState(
            id = "PA",
            name = "Pennsylvania",
            capital = CityItem(
                name = "Harrisburg",
                stateCode = "PA",
                stateName = "Pennsylvania",
                phonetic = "HAIR-is-burg",
                ipa = "/ˈhærɪsbɜːrɡ/",
                syllables = listOf("Har", "ris", "burg"),
                stressIndex = 0,
                pronunciationTip = "Located on the Susquehanna River.",
                isCapital = true
            ),
            phonetic = "pen-suhl-VAY-nyuh",
            ipa = "/ˌpɛnsəlˈveɪnjə/",
            syllables = listOf("Penn", "syl", "VA", "nia"),
            stressIndex = 2,
            nickname = "The Keystone State",
            region = USRegion.NORTHEAST,
            postalCode = "PA",
            yearAdmitted = 1787,
            funFact = "Both the Declaration of Independence and Constitution were signed in Philadelphia.",
            pronunciationTips = "Stress on VAY.",
            famousCities = listOf(
                CityItem("Philadelphia", "PA", "Pennsylvania", "fil-uh-DEL-fee-uh", "/ˌfɪləˈdɛlfiə/", listOf("Phil", "a", "DEL", "phi", "a"), 2, "City of Brotherly Love."),
                CityItem("Wilkes-Barre", "PA", "Pennsylvania", "WILKS-bear-ee", "/ˈwɪlksˌbɛri/", listOf("Wilkes", "Bar", "re"), 0, "Pronounced WILKS-bear-ee or WILKS-bar.", isTricky = true),
                CityItem("Lancaster", "PA", "Pennsylvania", "LANG-kis-ter", "/ˈlæŋkɪstər/", listOf("Lan", "cas", "ter"), 0, "Locals say LANG-kis-ter, not lan-CAS-ter.", isTricky = true)
            )
        ),
        USState(
            id = "RI",
            name = "Rhode Island",
            capital = CityItem(
                name = "Providence",
                stateCode = "RI",
                stateName = "Rhode Island",
                phonetic = "PRAHV-ih-duhns",
                ipa = "/ˈprɒvɪdəns/",
                syllables = listOf("Prov", "i", "dence"),
                stressIndex = 0,
                pronunciationTip = "Stress on PRAHV.",
                isCapital = true
            ),
            phonetic = "rohd EYE-luhnd",
            ipa = "/roʊd ˈaɪlənd/",
            syllables = listOf("Rhode", "Is", "land"),
            stressIndex = 0,
            nickname = "The Ocean State",
            region = USRegion.NORTHEAST,
            postalCode = "RI",
            yearAdmitted = 1790,
            funFact = "Smallest state by area, but has over 400 miles of coastline.",
            pronunciationTips = "The 's' in island is silent: rohd EYE-luhnd.",
            famousCities = listOf(
                CityItem("Newport", "RI", "Rhode Island", "NOO-port", "/ˈnuːpɔːrt/", listOf("New", "port"), 0, "Famous for historic Gilded Age mansions.")
            )
        ),
        USState(
            id = "SC",
            name = "South Carolina",
            capital = CityItem(
                name = "Columbia",
                stateCode = "SC",
                stateName = "South Carolina",
                phonetic = "kuh-LUM-bee-uh",
                ipa = "/kəˈlʌmbiə/",
                syllables = listOf("Co", "LUM", "bi", "a"),
                stressIndex = 1,
                pronunciationTip = "Stress on LUM.",
                isCapital = true
            ),
            phonetic = "sowth kair-uh-LYE-nuh",
            ipa = "/saʊθ ˌkærəˈlaɪnə/",
            syllables = listOf("South", "Car", "o", "LI", "na"),
            stressIndex = 3,
            nickname = "The Palmetto State",
            region = USRegion.SOUTH,
            postalCode = "SC",
            yearAdmitted = 1788,
            funFact = "First state to secede from the Union prior to the Civil War in 1860.",
            pronunciationTips = "Stress on LYE in Carolina.",
            famousCities = listOf(
                CityItem("Charleston", "SC", "South Carolina", "CHAHR-uhl-stuhn", "/ˈtʃɑːrlstən/", listOf("Charles", "ton"), 0, "First syllable 'CHAHR' is stressed.")
            )
        ),
        USState(
            id = "SD",
            name = "South Dakota",
            capital = CityItem(
                name = "Pierre",
                stateCode = "SD",
                stateName = "South Dakota",
                phonetic = "PEER",
                ipa = "/pɪər/",
                syllables = listOf("Pierre"),
                stressIndex = 0,
                pronunciationTip = "Despite French spelling, South Dakotans say PEER, like peer or pier!",
                isCapital = true,
                isTricky = true,
                commonMispronunciation = "Never say pee-AIR! The capital of South Dakota is pronounced PEER."
            ),
            phonetic = "sowth duh-KOH-tuh",
            ipa = "/saʊθ dəˈkoʊtə/",
            syllables = listOf("South", "Da", "KO", "ta"),
            stressIndex = 2,
            nickname = "The Mount Rushmore State",
            region = USRegion.MIDWEST,
            postalCode = "SD",
            yearAdmitted = 1889,
            funFact = "Home to Mount Rushmore National Memorial.",
            pronunciationTips = "Stress on KOH.",
            famousCities = listOf(
                CityItem("Sioux Falls", "SD", "South Dakota", "soo FAWLZ", "/suː fɔːlz/", listOf("Sioux", "Falls"), 0, "'Sioux' is pronounced like 'sue'.")
            )
        ),
        USState(
            id = "TN",
            name = "Tennessee",
            capital = CityItem(
                name = "Nashville",
                stateCode = "TN",
                stateName = "Tennessee",
                phonetic = "NASH-vil",
                ipa = "/ˈnæʃvɪl/",
                syllables = listOf("Nash", "ville"),
                stressIndex = 0,
                pronunciationTip = "Music City, home of country music.",
                isCapital = true
            ),
            phonetic = "ten-uh-SEE",
            ipa = "/ˌtɛnəˈsiː/",
            syllables = listOf("Ten", "nes", "SEE"),
            stressIndex = 2,
            nickname = "The Volunteer State",
            region = USRegion.SOUTH,
            postalCode = "TN",
            yearAdmitted = 1796,
            funFact = "Great Smoky Mountains National Park is the most visited national park in the US.",
            pronunciationTips = "Stress on the final syllable SEE.",
            famousCities = listOf(
                CityItem("Memphis", "TN", "Tennessee", "MEM-fis", "/ˈmɛmfɪs/", listOf("Mem", "phis"), 0, "Named after ancient capital of Egypt."),
                CityItem("Chattanooga", "TN", "Tennessee", "chat-uh-NOO-guh", "/ˌtʃætəˈnuːɡə/", listOf("Chat", "ta", "NOO", "ga"), 2, "Stress on NOO.")
            )
        ),
        USState(
            id = "TX",
            name = "Texas",
            capital = CityItem(
                name = "Austin",
                stateCode = "TX",
                stateName = "Texas",
                phonetic = "AW-stin",
                ipa = "/ˈɔːstɪn/",
                syllables = listOf("Aus", "tin"),
                stressIndex = 0,
                pronunciationTip = "Named for Stephen F. Austin.",
                isCapital = true
            ),
            phonetic = "TEK-suhs",
            ipa = "/ˈtɛksəs/",
            syllables = listOf("Tex", "as"),
            stressIndex = 0,
            nickname = "The Lone Star State",
            region = USRegion.SOUTH,
            postalCode = "TX",
            yearAdmitted = 1845,
            funFact = "Was an independent republic from 1836 to 1845 before joining the US.",
            pronunciationTips = "Two syllables: TEK-suhs.",
            famousCities = listOf(
                CityItem("Houston", "TX", "Texas", "HYOO-stuhn", "/ˈhjuːstən/", listOf("Hous", "ton"), 0, "Starts with 'hyoo'. (Unlike NYC's Houston Street which is HOW-stuhn)."),
                CityItem("Bexar", "TX", "Texas", "BEAR", "/bɛər/", listOf("Bex", "ar"), 0, "Famous Texas county/city pronounced simply BEAR!", isTricky = true),
                CityItem("San Antonio", "TX", "Texas", "san an-TOH-nee-oh", "/sæn ænˈtoʊnioʊ/", listOf("San", "An", "TO", "ni", "o"), 2, "Stress on TOH.")
            )
        ),
        USState(
            id = "UT",
            name = "Utah",
            capital = CityItem(
                name = "Salt Lake City",
                stateCode = "UT",
                stateName = "Utah",
                phonetic = "sawlt layk SIT-ee",
                ipa = "/sɔːlt leɪk ˈsɪti/",
                syllables = listOf("Salt", "Lake", "Cit", "y"),
                stressIndex = 0,
                pronunciationTip = "Founded by Brigham Young in 1847.",
                isCapital = true
            ),
            phonetic = "YOO-taw",
            ipa = "/ˈjuːtɔː/",
            syllables = listOf("U", "tah"),
            stressIndex = 0,
            nickname = "The Beehive State",
            region = USRegion.WEST,
            postalCode = "UT",
            yearAdmitted = 1896,
            funFact = "Home to the 'Mighty 5' national parks: Zion, Bryce Canyon, Arches, Capitol Reef, Canyonlands.",
            pronunciationTips = "First syllable YOO is stressed.",
            famousCities = listOf(
                CityItem("Provo", "UT", "Utah", "PROH-voh", "/ˈproʊvoʊ/", listOf("Pro", "vo"), 0, "Long 'o' in both syllables."),
                CityItem("Tooele", "UT", "Utah", "too-WIL-uh", "/tuːˈwɪlə/", listOf("Too", "el", "e"), 1, "Native American name pronounced too-WIL-uh!", isTricky = true)
            )
        ),
        USState(
            id = "VT",
            name = "Vermont",
            capital = CityItem(
                name = "Montpelier",
                stateCode = "VT",
                stateName = "Vermont",
                phonetic = "mahnt-PEEL-yer",
                ipa = "/mɒntˈpiːljər/",
                syllables = listOf("Mont", "pel", "ier"),
                stressIndex = 1,
                pronunciationTip = "Smallest state capital in the US by population (under 8,000).",
                isCapital = true
            ),
            phonetic = "ver-MAHNT",
            ipa = "/vərˈmɒnt/",
            syllables = listOf("Ver", "mont"),
            stressIndex = 1,
            nickname = "The Green Mountain State",
            region = USRegion.NORTHEAST,
            postalCode = "VT",
            yearAdmitted = 1791,
            funFact = "Leading producer of maple syrup in the United States.",
            pronunciationTips = "Stress on MAHNT, from French 'vert mont' (green mountain).",
            famousCities = listOf(
                CityItem("Burlington", "VT", "Vermont", "BER-ling-tuhn", "/ˈbɜːrlɪŋtən/", listOf("Bur", "ling", "ton"), 0, "Largest city in Vermont.")
            )
        ),
        USState(
            id = "VA",
            name = "Virginia",
            capital = CityItem(
                name = "Richmond",
                stateCode = "VA",
                stateName = "Virginia",
                phonetic = "RICH-muhnd",
                ipa = "/ˈrɪtʃmənd/",
                syllables = listOf("Rich", "mond"),
                stressIndex = 0,
                pronunciationTip = "Stress on RICH.",
                isCapital = true
            ),
            phonetic = "ver-JIN-yuh",
            ipa = "/vərˈdʒɪnjə/",
            syllables = listOf("Vir", "GIN", "ia"),
            stressIndex = 1,
            nickname = "Old Dominion",
            region = USRegion.SOUTH,
            postalCode = "VA",
            yearAdmitted = 1788,
            funFact = "Known as the Mother of Presidents because 8 US presidents were born here.",
            pronunciationTips = "Three syllables: ver-JIN-yuh.",
            famousCities = listOf(
                CityItem("Norfolk", "VA", "Virginia", "NAW-fuk", "/ˈnɔːrfʊk/", listOf("Nor", "folk"), 0, "Locals say NAW-fuk or NOR-fik. Never nor-FOLK!", isTricky = true, commonMispronunciation = "Locals say NAW-fuk or NOR-fik. Never pronounce the 'l' in folk."),
                CityItem("Staunton", "VA", "Virginia", "STAN-tuhn", "/ˈstæntən/", listOf("Staun", "ton"), 0, "Pronounced STAN-tuhn, like Stanton.", isTricky = true)
            )
        ),
        USState(
            id = "WA",
            name = "Washington",
            capital = CityItem(
                name = "Olympia",
                stateCode = "WA",
                stateName = "Washington",
                phonetic = "oh-LIM-pee-uh",
                ipa = "/oʊˈlɪmpiə/",
                syllables = listOf("O", "LYM", "pi", "a"),
                stressIndex = 1,
                pronunciationTip = "Stress on LIM.",
                isCapital = true
            ),
            phonetic = "WAH-shing-tuhn",
            ipa = "/ˈwɒʃɪŋtən/",
            syllables = listOf("Wash", "ing", "ton"),
            stressIndex = 0,
            nickname = "The Evergreen State",
            region = USRegion.WEST,
            postalCode = "WA",
            yearAdmitted = 1889,
            funFact = "The only state named after a US president (George Washington).",
            pronunciationTips = "First syllable WAH is stressed. Avoid inserting an 'r' ('War-shing-ton').",
            famousCities = listOf(
                CityItem("Spokane", "WA", "Washington", "spoh-KAN", "/spoʊˈkæn/", listOf("Spo", "kane"), 1, "Rhymes with 'can' or 'man', NEVER spoh-KAYN!", isTricky = true, commonMispronunciation = "Never say spoh-KAYN! It rhymes with man: spoh-KAN."),
                CityItem("Puyallup", "WA", "Washington", "pyoo-AL-up", "/pjuːˈæləp/", listOf("Puy", "AL", "lup"), 1, "Lushootseed Native American name meaning 'generous people'.", isTricky = true, commonMispronunciation = "Pronounce pyoo-AL-up."),
                CityItem("Sequim", "WA", "Washington", "SKWIM", "/skwɪm/", listOf("Sequim"), 0, "One syllable: SKWIM, rhymes with swim!", isTricky = true, commonMispronunciation = "Don't say see-KWIM; say SKWIM.")
            )
        ),
        USState(
            id = "WV",
            name = "West Virginia",
            capital = CityItem(
                name = "Charleston",
                stateCode = "WV",
                stateName = "West Virginia",
                phonetic = "CHAHR-uhl-stuhn",
                ipa = "/ˈtʃɑːrlstən/",
                syllables = listOf("Charles", "ton"),
                stressIndex = 0,
                pronunciationTip = "Stress on CHAR.",
                isCapital = true
            ),
            phonetic = "west ver-JIN-yuh",
            ipa = "/wɛst vərˈdʒɪnjə/",
            syllables = listOf("West", "Vir", "GIN", "ia"),
            stressIndex = 2,
            nickname = "The Mountain State",
            region = USRegion.SOUTH,
            postalCode = "WV",
            yearAdmitted = 1863,
            funFact = "Formed during the Civil War by separating from Virginia.",
            pronunciationTips = "Stress on JIN.",
            famousCities = listOf(
                CityItem("Morgantown", "WV", "West Virginia", "MOR-guhn-town", "/ˈmɔːrɡəntaʊn/", listOf("Mor", "gan", "town"), 0, "Home to West Virginia University.")
            )
        ),
        USState(
            id = "WI",
            name = "Wisconsin",
            capital = CityItem(
                name = "Madison",
                stateCode = "WI",
                stateName = "Wisconsin",
                phonetic = "MAD-ih-suhn",
                ipa = "/ˈmædɪsən/",
                syllables = listOf("Mad", "i", "son"),
                stressIndex = 0,
                pronunciationTip = "Named for James Madison.",
                isCapital = true
            ),
            phonetic = "wis-KAHN-sin",
            ipa = "/wɪsˈkɒnsɪn/",
            syllables = listOf("Wis", "CON", "sin"),
            stressIndex = 1,
            nickname = "The Badger State",
            region = USRegion.MIDWEST,
            postalCode = "WI",
            yearAdmitted = 1848,
            funFact = "America's Dairyland, produces over 25% of all cheese in the US.",
            pronunciationTips = "Middle syllable KAHN is stressed.",
            famousCities = listOf(
                CityItem("Milwaukee", "WI", "Wisconsin", "mil-WAW-kee", "/mɪlˈwɔːki/", listOf("Mil", "WAU", "kee"), 1, "Stress on WAW."),
                CityItem("Oconomowoc", "WI", "Wisconsin", "oh-KAHN-uh-moh-wahk", "/oʊˈkɒnəməwɒk/", listOf("O", "con", "o", "mo", "woc"), 1, "Legendary Wisconsin town name!", isTricky = true)
            )
        ),
        USState(
            id = "WY",
            name = "Wyoming",
            capital = CityItem(
                name = "Cheyenne",
                stateCode = "WY",
                stateName = "Wyoming",
                phonetic = "shye-AN",
                ipa = "/ʃaɪˈæn/",
                syllables = listOf("Chey", "enne"),
                stressIndex = 1,
                pronunciationTip = "Starts with 'sh' sound, stress on AN.",
                isCapital = true,
                isTricky = true
            ),
            phonetic = "wye-OH-ming",
            ipa = "/waɪˈoʊmɪŋ/",
            syllables = listOf("Wy", "O", "ming"),
            stressIndex = 1,
            nickname = "The Equality State",
            region = USRegion.WEST,
            postalCode = "WY",
            yearAdmitted = 1890,
            funFact = "First state to grant women the right to vote in 1869.",
            pronunciationTips = "Stress on the long OH in the middle.",
            famousCities = listOf(
                CityItem("Casper", "WY", "Wyoming", "KAS-per", "/ˈkæspər/", listOf("Cas", "per"), 0, "Named after Fort Caspar.")
            )
        ),
        USState(
            id = "DC",
            name = "Washington, D.C.",
            capital = CityItem(
                name = "Washington",
                stateCode = "DC",
                stateName = "District of Columbia",
                phonetic = "WAH-shing-tuhn",
                ipa = "/ˈwɒʃɪŋtən/",
                syllables = listOf("Wash", "ing", "ton"),
                stressIndex = 0,
                pronunciationTip = "Federal capital of the United States.",
                isCapital = true
            ),
            phonetic = "WAH-shing-tuhn DEE-SEE",
            ipa = "/ˈwɒʃɪŋtən diː siː/",
            syllables = listOf("Wash", "ing", "ton", "D", "C"),
            stressIndex = 0,
            nickname = "The Nation's Capital",
            region = USRegion.SOUTH,
            postalCode = "DC",
            yearAdmitted = 1790,
            funFact = "Created by the US Constitution as the permanent seat of the national government.",
            pronunciationTips = "Clear WAH syllable.",
            famousCities = listOf(
                CityItem("Georgetown", "DC", "Washington, D.C.", "JORJ-town", "/ˈdʒɔːrdʒtaʊn/", listOf("George", "town"), 0, "Historic waterfront neighborhood.")
            )
        )
    )

    // Curated notoriously tricky cities list
    val trickyCities: List<CityItem> = listOf(
        CityItem("Worcester", "MA", "Massachusetts", "WOOS-ter", "/ˈwʊstər/", listOf("Wor", "ces", "ter"), 0, "Say WOOS-ter, rhyming with booster/rooster without the 't'.", isTricky = true, commonMispronunciation = "Don't say WAR-chester! Say WOOS-ter."),
        CityItem("Louisville", "KY", "Kentucky", "LOO-ee-vuhl", "/ˈluːivəl/", listOf("Lou", "is", "ville"), 0, "Locals say LOO-ee-vuhl or LOO-uh-vuhl. Never pronounce 'Lewis'!", isTricky = true, commonMispronunciation = "Never say LEWIS-ville! Locals say LOO-ee-vuhl."),
        CityItem("Boise", "ID", "Idaho", "BOY-see", "/ˈbɔɪsi/", listOf("Boi", "se"), 0, "Locals insist on the 's' sound. Never say Boy-zee!", isTricky = true, commonMispronunciation = "Don't say BOY-zee; it is strictly BOY-see."),
        CityItem("Spokane", "WA", "Washington", "spoh-KAN", "/spoʊˈkæn/", listOf("Spo", "kane"), 1, "Rhymes with 'tin can', not Spokane candy!", isTricky = true, commonMispronunciation = "Never say spoh-KAYN! It rhymes with pan: spoh-KAN."),
        CityItem("Des Moines", "IA", "Iowa", "duh MOYN", "/də ˈmɔɪn/", listOf("Des", "Moines"), 1, "Both 's' letters are silent French derivations.", isTricky = true, commonMispronunciation = "Don't say dez-MOYNZ; it is duh MOYN."),
        CityItem("Kissimmee", "FL", "Florida", "kih-SIM-ee", "/kɪˈsɪmiː/", listOf("Kis", "SIM", "mee"), 1, "Stress is strictly on the middle 'SIM'.", isTricky = true, commonMispronunciation = "Don't say KISS-ih-mee; say kih-SIM-ee."),
        CityItem("Mackinac Island", "MI", "Michigan", "MAK-in-aw", "/ˈmækɪnɔː/", listOf("Mack", "i", "nac"), 0, "Final 'c' is pronounced 'aw'.", isTricky = true, commonMispronunciation = "Never pronounce the final 'c'; say MAK-in-aw."),
        CityItem("Puyallup", "WA", "Washington", "pyoo-AL-up", "/pjuːˈæləp/", listOf("Puy", "AL", "lup"), 1, "Starts with 'pyoo', stress on 'al'.", isTricky = true, commonMispronunciation = "Say pyoo-AL-up."),
        CityItem("Natchitoches", "LA", "Louisiana", "NAK-uh-tush", "/ˈnækətəʃ/", listOf("Natch", "i", "to", "ches"), 0, "Famous Louisiana city from Steel Magnolias.", isTricky = true, commonMispronunciation = "Say NAK-uh-tush."),
        CityItem("Tucson", "AZ", "Arizona", "TOO-sahn", "/ˈtuːsɒn/", listOf("Tuc", "son"), 0, "The 'c' is silent: TOO-sahn.", isTricky = true, commonMispronunciation = "Never say TUK-sahn."),
        CityItem("Pierre", "SD", "South Dakota", "PEER", "/pɪər/", listOf("Pierre"), 0, "Single syllable PEER, not French pee-AIR.", isTricky = true, commonMispronunciation = "Don't say pee-AIR; South Dakotans say PEER."),
        CityItem("Helena", "MT", "Montana", "HEL-uh-nuh", "/ˈhɛlɪnə/", listOf("Hel", "e", "na"), 0, "Stress on the FIRST syllable HEL.", isTricky = true, commonMispronunciation = "Never say huh-LEE-nuh; say HEL-uh-nuh."),
        CityItem("Norfolk", "VA", "Virginia", "NAW-fuk", "/ˈnɔːrfʊk/", listOf("Nor", "folk"), 0, "Locals say NAW-fuk or NOR-fik.", isTricky = true, commonMispronunciation = "Avoid pronouncing the 'l' in folk."),
        CityItem("Versailles", "KY", "Kentucky", "ver-SAYLZ", "/vərˈseɪlz/", listOf("Ver", "sailles"), 1, "Unlike Paris France, Kentucky says ver-SAYLZ.", isTricky = true, commonMispronunciation = "Say ver-SAYLZ."),
        CityItem("La Jolla", "CA", "California", "luh HOY-uh", "/lə ˈhɔɪə/", listOf("La", "Jol", "la"), 1, "Spanish 'll' sounds like 'y'.", isTricky = true, commonMispronunciation = "Don't say La JOLL-uh; say luh HOY-uh."),
        CityItem("Wilkes-Barre", "PA", "Pennsylvania", "WILKS-bear-ee", "/ˈwɪlksˌbɛri/", listOf("Wilkes", "Bar", "re"), 0, "Barre is pronounced bear-ee.", isTricky = true, commonMispronunciation = "Say WILKS-bear-ee."),
        CityItem("Coeur d'Alene", "ID", "Idaho", "kor duh-LANE", "/ˌkɜːr dəˈleɪn/", listOf("Coeur", "d'A", "lene"), 2, "French origin pronounced kor duh-LANE.", isTricky = true, commonMispronunciation = "Say kor duh-LANE."),
        CityItem("Schenectady", "NY", "New York", "skuh-NEK-tuh-dee", "/skəˈnɛktədi/", listOf("Sche", "nec", "ta", "dy"), 1, "Stress on NEK.", isTricky = true, commonMispronunciation = "Say skuh-NEK-tuh-dee."),
        CityItem("Sequim", "WA", "Washington", "SKWIM", "/skwɪm/", listOf("Sequim"), 0, "One syllable that rhymes with 'swim'.", isTricky = true, commonMispronunciation = "Don't say see-KWIM; say SKWIM."),
        CityItem("Cairo", "IL", "Illinois", "KAY-roh", "/ˈkeɪroʊ/", listOf("Cai", "ro"), 0, "Pronounced KAY-roh, like corn syrup.", isTricky = true, commonMispronunciation = "In Illinois say KAY-roh, not KYE-roh.")
    )

    // Curated quiz bank
    val quizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "q1",
            category = "Tricky Pronunciation",
            prompt = "Listen to the audio. How do you pronounce the capital of Idaho?",
            spokenText = "Boise, Idaho",
            options = listOf("BOY-see", "BOY-zee", "BWAH-zee", "BOY-say"),
            correctIndex = 0,
            phoneticGuide = "BOY-see (/ˈbɔɪsi/)",
            explanation = "Locals in Idaho strongly distinguish the soft 's' in Boise. It is always BOY-see, never Boy-zee!"
        ),
        QuizQuestion(
            id = "q2",
            category = "Tricky Pronunciation",
            prompt = "Listen to the audio. How is Louisville, Kentucky pronounced by locals?",
            spokenText = "Louisville, Kentucky",
            options = listOf("LEWIS-ville", "LOO-ee-vuhl", "LOW-iss-veel", "LOO-ee-town"),
            correctIndex = 1,
            phoneticGuide = "LOO-ee-vuhl or LOO-uh-vuhl (/ˈluːivəl/)",
            explanation = "Locals never pronounce the 's'. They say LOO-ee-vuhl or LUHV-uhl."
        ),
        QuizQuestion(
            id = "q3",
            category = "State Capitals",
            prompt = "Listen to the audio. Which city is the capital of South Dakota?",
            spokenText = "Pierre, South Dakota",
            options = listOf("Pierre (pronounced PEER)", "Pierre (pronounced pee-AIR)", "Sioux Falls", "Rapid City"),
            correctIndex = 0,
            phoneticGuide = "PEER (/pɪər/)",
            explanation = "South Dakota's capital is spelled like the French name Pierre, but pronounced simply PEER."
        ),
        QuizQuestion(
            id = "q4",
            category = "Geography & Sound",
            prompt = "Listen to the pronunciation. Which state is being pronounced?",
            spokenText = "Arkansas",
            options = listOf("Arkansas", "Kansas", "Alaska", "Arizona"),
            correctIndex = 0,
            phoneticGuide = "AHR-kuhn-saw (/ˈɑːrkənsɔː/)",
            explanation = "Arkansas ends in a silent 's' ('saw'), governed by an 1881 state statute, unlike Kansas."
        ),
        QuizQuestion(
            id = "q5",
            category = "Tricky Pronunciation",
            prompt = "Listen to the audio. Which famous Massachusetts city is this?",
            spokenText = "Worcester, Massachusetts",
            options = listOf("Worcester (WOOS-ter)", "Worcester (WAR-chester)", "Gloucester", "Dorchester"),
            correctIndex = 0,
            phoneticGuide = "WOOS-ter (/ˈwʊstər/)",
            explanation = "Worcester is notoriously pronounced WOOS-ter, dropping the middle syllable completely."
        ),
        QuizQuestion(
            id = "q6",
            category = "Tricky Pronunciation",
            prompt = "Listen to the audio. How do you pronounce Spokane, Washington?",
            spokenText = "Spokane, Washington",
            options = listOf("spoh-KAN (rhymes with can)", "spoh-KAYN (rhymes with cane)", "SPOH-ken", "spoo-KAHN"),
            correctIndex = 0,
            phoneticGuide = "spoh-KAN (/spoʊˈkæn/)",
            explanation = "In Washington state, Spokane rhymes with 'can' or 'man', not 'cane'."
        ),
        QuizQuestion(
            id = "q7",
            category = "State Capitals",
            prompt = "Listen to the audio. How is the capital of Iowa pronounced?",
            spokenText = "Des Moines, Iowa",
            options = listOf("duh MOYN", "dez MOYNZ", "des MOYN-es", "DAY mwahn"),
            correctIndex = 0,
            phoneticGuide = "duh MOYN (/də ˈmɔɪn/)",
            explanation = "Both 's' letters are completely silent: duh MOYN."
        ),
        QuizQuestion(
            id = "q8",
            category = "State Capitals",
            prompt = "Listen to the audio. Where does the stress fall in Helena, Montana?",
            spokenText = "Helena, Montana",
            options = listOf("HEL-uh-nuh (1st syllable)", "huh-LEE-nuh (2nd syllable)", "hel-uh-NAH (3rd syllable)", "hee-LAY-nuh"),
            correctIndex = 0,
            phoneticGuide = "HEL-uh-nuh (/ˈhɛlɪnə/)",
            explanation = "The stress is strictly on the FIRST syllable: HEL-uh-nuh."
        ),
        QuizQuestion(
            id = "q9",
            category = "Geography Practice",
            prompt = "Listen to the audio. What is the correct pronunciation of Oregon?",
            spokenText = "Oregon",
            options = listOf("OR-ih-gun", "or-uh-GAHN", "OH-ree-gahn", "or-ih-GONE"),
            correctIndex = 0,
            phoneticGuide = "OR-ih-gun (/ˈɔːrɪɡən/)",
            explanation = "Oregonians always emphasize that Oregon ends in '-gun', never '-gone'!"
        ),
        QuizQuestion(
            id = "q10",
            category = "Tricky Pronunciation",
            prompt = "Listen to the audio. How do you pronounce Kissimmee, Florida?",
            spokenText = "Kissimmee, Florida",
            options = listOf("kih-SIM-ee (stress on SIM)", "KISS-ih-mee (stress on KISS)", "kiss-ih-MAY", "kee-SEE-mee"),
            correctIndex = 0,
            phoneticGuide = "kih-SIM-ee (/kɪˈsɪmiː/)",
            explanation = "The stress is on the middle syllable 'SIM': kih-SIM-ee."
        )
    )

    fun getAllCapitals(): List<CityItem> {
        return states.map { it.capital }
    }

    fun getAllCities(): List<CityItem> {
        val list = mutableListOf<CityItem>()
        states.forEach { state ->
            list.add(state.capital)
            list.addAll(state.famousCities)
        }
        return list.distinctBy { "${it.name}_${it.stateCode}" }
    }
}
