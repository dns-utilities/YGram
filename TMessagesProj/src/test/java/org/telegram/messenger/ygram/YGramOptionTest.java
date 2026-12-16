package org.telegram.messenger.ygram;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.HashSet;

import static org.junit.Assert.*;

public class YGramOptionTest {
    @Before
    public void loadDefaults() {
        for (YGramOption option : YGramOption.values()) option.set(option.defaultValue);
        YGramOption.setAvailable(true);
    }

    @After
    public void reset() {
        YGramOption.setAvailable(false);
        for (YGramOption option : YGramOption.values()) option.set(false);
    }

    @Test
    public void disabledOverlayPreservesStockBehaviorEvenWithStoredOptions() {
        YGramOption.setAvailable(false);
        for (YGramOption option : YGramOption.values()) {
            option.set(true);
            assertFalse(option.enabled());
        }
        assertTrue(YGramOption.allowChannelPull(false));
        assertTrue(YGramOption.allowNextVoice(true, true));
    }

    @Test
    public void defaultsProtectAgainstAccidentalCallsAndGreetingSends() {
        assertTrue(YGramOption.MASK_PHONE.enabled());
        assertTrue(YGramOption.CONFIRM_CALL.enabled());
        assertTrue(YGramOption.DISABLE_GREETING_TAP.enabled());
        assertFalse(YGramOption.SHOW_SECONDS.enabled());
        assertTrue(YGramOption.allowChannelPull(false));
        assertTrue(YGramOption.allowNextVoice(true, true));
    }

    @Test
    public void eachSettingUsesAnIndependentKey() {
        HashSet<String> keys = new HashSet<>();
        for (YGramOption option : YGramOption.values()) {
            assertTrue(option.key.startsWith("ygram_"));
            assertTrue(keys.add(option.key));
            option.set(!option.defaultValue);
            for (YGramOption other : YGramOption.values()) {
                assertEquals(other == option ? !other.defaultValue : other.defaultValue, other.enabled());
            }
            option.set(option.defaultValue);
        }
    }

    @Test
    public void disablingChannelJumpPreservesForumNavigation() {
        YGramOption.STOP_CHANNEL_JUMP.set(true);
        assertFalse(YGramOption.allowChannelPull(false));
        assertTrue(YGramOption.allowChannelPull(true));
        YGramOption.STOP_CHANNEL_JUMP.set(false);
        assertTrue(YGramOption.allowChannelPull(false));
    }

    @Test
    public void stopVoiceAutoplayLeavesRoundVideoOnlyQueueAlone() {
        YGramOption.STOP_VOICE_AUTOPLAY.set(true);
        assertFalse(YGramOption.allowNextVoice(true, true));
        assertFalse(YGramOption.allowNextVoice(true, false));
        assertFalse(YGramOption.allowNextVoice(false, true));
        assertTrue(YGramOption.allowNextVoice(false, false));
        YGramOption.STOP_VOICE_AUTOPLAY.set(false);
        assertTrue(YGramOption.allowNextVoice(false, true));
    }
}
