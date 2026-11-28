package de.belkis.spyhound

import de.belkis.spyhound.ioc.IocStore
import de.belkis.spyhound.ioc.SourceException
import de.belkis.spyhound.ioc.UpdateFailure
import org.junit.Test
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import kotlin.test.assertEquals

class UpdateFailureTest {
    @Test
    fun networkTroubleIsAMissingConnection() {
        assertEquals(UpdateFailure.NO_CONNECTION, UpdateFailure.of(UnknownHostException("raw.githubusercontent.com")))
        assertEquals(UpdateFailure.NO_CONNECTION, UpdateFailure.of(SocketTimeoutException()))
        assertEquals(UpdateFailure.NO_CONNECTION, UpdateFailure.of(IOException(null as String?)))
    }

    @Test
    fun theReasonSurvivesTheMirrorWrapper() {
        val wrapped = runCatching {
            IocStore.withMirror("raw", "api") {
                if (it == "raw") throw UnknownHostException("raw") else throw SourceException(UpdateFailure.SERVER, "HTTP 403")
            }
        }.exceptionOrNull()!!
        assertEquals(UpdateFailure.SERVER, UpdateFailure.of(wrapped))
    }

    @Test
    fun aBadChecksumAndARefusedSourceAreInvalid() {
        assertEquals(UpdateFailure.INVALID, UpdateFailure.of(SourceException(UpdateFailure.INVALID, "checksum")))
        assertEquals(UpdateFailure.INVALID, UpdateFailure.of(IllegalArgumentException("nicht erlaubte Quelle")))
    }

    @Test
    fun aFailedWriteIsAStorageProblem() {
        val dir = java.nio.file.Files.createTempDirectory("upd").toFile()
        val error = runCatching {
            IocStore.replaceAtomically(java.io.File(dir, "missing/x.part"), java.io.File(dir, "x"), byteArrayOf(1))
        }.exceptionOrNull()!!
        assertEquals(UpdateFailure.STORAGE, UpdateFailure.of(error))
        dir.deleteRecursively()
    }

    @Test
    fun theMostSeriousReasonSortsLast() {
        // MainViewModel shows the maximum, so a rejected list is not hidden behind a dropped connection.
        assertEquals(UpdateFailure.INVALID, listOf(UpdateFailure.NO_CONNECTION, UpdateFailure.INVALID, UpdateFailure.SERVER).max())
    }

    @Test
    fun everyCuratedFileHasAChecksum() {
        assertEquals(IocStore.CURATED.toSet(), IocStore.CURATED_SHA256.keys)
    }
}
