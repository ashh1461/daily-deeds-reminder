package com.dailydeeds.reminder.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/**
 * UI wording lives in string resources, so the English and Persian UIs never show leftover Arabic. Arabic text in the
 * UI code is allowed only where it is content that stays Arabic in every language (the basmala, the mushaf's own
 * surah banners and page numbers, reading ornaments), and each such file is counted here: a new Arabic literal or a
 * new Arabic-Indic number in UI code fails this test until it is moved to strings.xml or added below on purpose.
 */
class UiLanguageLeftoversTest {

    private val sourceRoot = File("src/main/java/com/dailydeeds/reminder")
    private val uiDirs = listOf("ui", "viewmodel").map { File(sourceRoot, it) }

    /** File name to the number of Arabic string literals it may hold, and why they are content. */
    private val allowedArabicLiterals = mapOf(
        // Fiqh text of Salat al-Ayat: translated only after a reviewed translation, like the deed texts.
        "AyatScreen.kt" to 17,
        // The mushaf page: basmala and the surah banner as the printed mushaf shows them.
        "QuranMushafScreen.kt" to 2,
        // Measures that same surah banner, so it must match it.
        "MushafFit.kt" to 1,
        // The surah reader's banner and basmala.
        "QuranReaderScreen.kt" to 2,
        // Reading ornaments around Arabic dhikr and dua text.
        "ReaderCounterContent.kt" to 1,
        "ReaderTextCard.kt" to 1,
        "WeekdayContentScreen.kt" to 1,
        // The basmala at the top of the Today tab.
        "TodayHeader.kt" to 1,
    )

    /** File name to the number of ArabicDigits.format calls it may hold: numbers printed on the mushaf page itself. */
    private val allowedArabicIndicNumbers = mapOf(
        // Page footer, ayah markers in the text, and the ayah marker in copied or shared text.
        "QuranMushafScreen.kt" to 3,
        "MushafFit.kt" to 1,
    )

    /** File name to the number of lines reading a model's Arabic name: only where the Arabic name is meant. */
    private val allowedArabicNames = mapOf(
        // The mushaf's and the reader's surah banners, and the measuring of the mushaf banner.
        "QuranMushafScreen.kt" to 1,
        "MushafFit.kt" to 1,
        "QuranReaderScreen.kt" to 1,
        // The surah list's second name: Arabic under the English heading.
        "QuranScreen.kt" to 1,
        // Fallback when the resume card has no surah model; the shown name is surahDisplayName.
        "TodayHeader.kt" to 1,
    )

    private val arabicName = Regex("""\.(nameArabic|arabicName)\b""")
    private val arabicScript = Regex("[؀-ۿ]")
    private val stringLiteral = Regex(""""((?:[^"\\\n]|\\.)*)"""")
    private val arabicIndicFormat = Regex("""ArabicDigits\.format\(""")

    private fun uiFiles(): List<File> = uiDirs.flatMap { dir ->
        assertTrue("missing ${dir.path}", dir.isDirectory)
        dir.walkTopDown().filter { it.isFile && it.extension == "kt" }.toList()
    }

    /** Code lines only: comment lines and KDoc are skipped, so Arabic in comments is fine. */
    private fun codeLines(file: File): List<String> = file.readLines().filterNot {
        val line = it.trimStart()
        line.startsWith("//") || line.startsWith("*") || line.startsWith("/*")
    }

    private fun countPerFile(count: (List<String>) -> Int): Map<String, Int> =
        uiFiles().associate { it.name to count(codeLines(it)) }.filterValues { it > 0 }

    @Test
    fun arabicLiteralsInUiCodeAreOnlyTheAllowedContent() {
        val found = countPerFile { lines ->
            lines.sumOf { line -> stringLiteral.findAll(line).count { arabicScript.containsMatchIn(it.groupValues[1]) } }
        }
        assertEquals("Arabic string literals per UI file: move UI wording to strings.xml", allowedArabicLiterals, found)
    }

    @Test
    fun uiNumbersUseTheAppLanguageDigits() {
        val found = countPerFile { lines -> lines.sumOf { arabicIndicFormat.findAll(it).count() } }
        assertEquals("ArabicDigits.format per UI file: use localNumber or ArabicDigits.forLanguage", allowedArabicIndicNumbers, found)
    }

    @Test
    fun modelsArabicNamesAreReadOnlyWhereMeant() {
        // Prayer, revelation type and surah names have labelRes or surahDisplayName for the UI.
        val found = countPerFile { lines -> lines.count { arabicName.containsMatchIn(it) } }
        assertEquals("UI files reading nameArabic or arabicName", allowedArabicNames, found)
    }

    @Test
    fun uiCodeNeverShowsTheModelsArabicLabels() {
        // The models keep an Arabic label for their own tests and data; the UI reads labelRes from Labels.kt instead.
        val found = countPerFile { lines -> lines.count { it.contains(".titleArabic") } }
        assertEquals("UI files reading a model's titleArabic", emptyMap<String, Int>(), found)
    }
}
