package de.belkis.spyhound

import de.belkis.spyhound.collect.DebugSwitches
import org.junit.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LocalNetworkQueryTest {
    private val unreliable = DebugSwitches.UNRELIABLE_FROM_SDK

    @Test
    fun noLocalNetworkQueryWithoutADeepCheck() {
        assertFalse(DebugSwitches.mayAskLocalNetwork(unreliable, builtinPaired = false, shizukuInstalled = false))
    }

    @Test
    fun aSetUpDeepCheckMayAsk() {
        assertTrue(DebugSwitches.mayAskLocalNetwork(unreliable, builtinPaired = true, shizukuInstalled = false))
        assertTrue(DebugSwitches.mayAskLocalNetwork(unreliable, builtinPaired = false, shizukuInstalled = true))
    }

    @Test
    fun whereTheSettingCanBeReadNothingIsAsked() {
        assertFalse(DebugSwitches.mayAskLocalNetwork(unreliable - 1, builtinPaired = true, shizukuInstalled = true))
    }
}
