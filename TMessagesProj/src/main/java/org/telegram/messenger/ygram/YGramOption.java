package org.telegram.messenger.ygram;

/** Device preferences. Initialized once by SharedConfig so drawing and scrolling never read preferences. */
public enum YGramOption {
    MASK_PHONE("mask_phone", true),
    CONFIRM_CALL("confirm_call", true),
    SHOW_SECONDS("show_seconds", false),
    STOP_CHANNEL_JUMP("stop_channel_jump", false),
    STOP_VOICE_AUTOPLAY("stop_voice_autoplay", false),
    DISABLE_GREETING_TAP("disable_greeting_tap", true);

    public final String key;
    public final boolean defaultValue;
    private volatile boolean enabled;
    private static volatile boolean available;

    YGramOption(String key, boolean defaultValue) {
        this.key = "ygram_" + key;
        this.defaultValue = defaultValue;
    }

    public static boolean available() {
        return available;
    }

    public static void setAvailable(boolean value) {
        available = value;
    }

    public void set(boolean value) {
        enabled = value;
    }

    public boolean enabled() {
        return available && enabled;
    }

    public static boolean allowChannelPull(boolean isTopic) {
        return isTopic || !STOP_CHANNEL_JUMP.enabled();
    }

    public static boolean allowNextVoice(boolean currentIsVoice, boolean nextIsVoice) {
        return !STOP_VOICE_AUTOPLAY.enabled() || !(currentIsVoice || nextIsVoice);
    }
}
