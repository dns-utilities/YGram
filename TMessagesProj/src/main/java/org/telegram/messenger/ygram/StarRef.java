package org.telegram.messenger.ygram;

/** A reference only. Never serialize message bodies, sender names or attachment paths. */
public final class StarRef {
    public final long dialog, added;
    public final int message;
    public final String category;
    private static final String PREFIX = "ygram_star:";

    public StarRef(long dialog, int message, long added, String category) {
        this.dialog = dialog;
        this.message = message;
        this.added = added;
        this.category = category;
    }

    public static String key(long owner, long dialog, int message) {
        return PREFIX + owner + ":" + dialog + ":" + message;
    }

    public String value() {
        return added + ":" + category;
    }

    public static StarRef parse(long owner, String key, Object value) {
        if (owner <= 0 || !(value instanceof String) || !key.startsWith(PREFIX + owner + ":")) return null;
        String[] ids = key.split(":");
        String[] fields = ((String) value).split(":", 2);
        if (ids.length != 4 || fields.length != 2) return null;
        try {
            StarRef ref = new StarRef(Long.parseLong(ids[2]), Integer.parseInt(ids[3]),
                    Long.parseLong(fields[0]), fields[1]);
            return ref.dialog == 0 || ref.message <= 0 || ref.added <= 0 ? null : ref;
        } catch (NumberFormatException invalid) {
            return null;
        }
    }
}
