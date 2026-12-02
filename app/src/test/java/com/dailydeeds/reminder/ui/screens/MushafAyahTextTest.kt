package com.dailydeeds.reminder.ui.screens

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.isSpecified
import com.dailydeeds.reminder.data.FavoriteKey
import com.dailydeeds.reminder.model.Ayah
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** The favourite mark on a mushaf page has to be easy to find: a large star and a tinted ayah. */
class MushafAyahTextTest {

    private val marker = Color(0xFF00AA00)
    private val favoriteMarker = Color(0xFFC9A24B)
    private val highlightBackground = Color(0xFF0000AA)
    private val favoriteBackground = Color(0x33E2BF66)
    private val ayahs = listOf(Ayah(1, 1, "alpha"), Ayah(1, 2, "beta"))

    private fun text(favorites: Set<FavoriteKey>): AnnotatedString =
        ayahText(ayahs, favorites, null, marker, favoriteMarker, highlightBackground, favoriteBackground)

    @Test
    fun aFavouriteAyahIsTintedAndItsStarIsLargerThanTheText() {
        val t = text(setOf(FavoriteKey.Ayah(1, 2)))
        val beta = t.text.indexOf("beta")
        val star = t.text.indexOf("★")
        assertTrue(star > beta)

        val tint = t.spanStyles.single { it.item.background == favoriteBackground }
        assertTrue(tint.start <= beta && tint.end > star)

        val starStyle = t.spanStyles.single { it.start <= star && it.end > star && it.item.fontSize.isSpecified }
        assertTrue(starStyle.item.fontSize.value > 1f)
        assertEquals(favoriteMarker, starStyle.item.color)
    }

    @Test
    fun aPlainAyahHasNoTintAndNoStar() {
        val t = text(emptySet())
        assertTrue(t.spanStyles.none { it.item.background == favoriteBackground })
        assertTrue("★" !in t.text)
    }
}
