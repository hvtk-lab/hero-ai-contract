package io.github.hvtklab.heroai.contract

import java.io.File
import kotlin.test.assertEquals
import kotlin.test.assertTrue

internal object GoldenFixtureAssertions {
    private val fixturesV1Dir: File by lazy {
        val root = System.getProperty("fixturesDir")
            ?: error("fixturesDir system property is not set")
        File(root, "v1")
    }

    private val updateFixtures: Boolean
        get() = System.getProperty("updateFixtures") == "true"

    fun <T> assertMatchesGoldenFixture(
        fileName: String,
        actual: T,
        encode: (T) -> String,
        decode: (String) -> T,
    ) {
        val file = File(fixturesV1Dir, fileName)
        val serialized = encode(actual).replace("\r\n", "\n").trimEnd('\n') + "\n"

        if (updateFixtures) {
            file.parentFile.mkdirs()
            file.writeText(serialized, Charsets.UTF_8)
        }

        assertTrue(file.exists(), "Golden fixture missing: ${file.absolutePath}")
        val expected = file.readText(Charsets.UTF_8).replace("\r\n", "\n")
        assertEquals(expected, serialized, "Golden fixture mismatch for $fileName")
        assertEquals(actual, decode(expected), "Golden fixture round-trip mismatch for $fileName")
    }
}
