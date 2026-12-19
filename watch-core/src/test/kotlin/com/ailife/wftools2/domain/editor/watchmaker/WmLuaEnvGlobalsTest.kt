package com.ailife.wftools2.domain.editor.watchmaker

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Regression: LuaJ 1.0.3 dropped global writes whose name is constant #256+ in the
 * chunk (third_party/luaj). Face scripts with a big table near the top lost every
 * later global (JB HUD PRO 7.3: "attempt to call nil", blank preview).
 */
class WmLuaEnvGlobalsTest {
    @Test
    fun globalsDefinedAfterManyConstantsAreWritten() {
        val g = WmLuaEnv.newGlobals()
        val big = (0 until 300).joinToString(",") { "'s$it'" }
        WmLuaEnv.bounded(g) {
            g.load(
                "local t = {$big}\n" +
                    "late_value = 42\n" +
                    "function late_fn() return 7 end\n" +
                    "result = late_fn() + late_value\n",
                "@test"
            ).call()
        }
        assertEquals(42, g.get("late_value").toint())
        assertEquals(49, g.get("result").toint())
    }
}
