package org.telegram.messenger.ygram;

import org.junit.Test;

import static org.junit.Assert.*;

public class StarRefTest {
    @Test public void isolatesAccountsAndPeersWithSameMessageId() {
        String key = StarRef.key(51, -99, 1);
        assertNotEquals(key, StarRef.key(51, 99, 1));
        assertNotEquals(key, StarRef.key(51, -98, 1));
        assertNull(StarRef.parse(5, key, "42:Test"));
        assertNull(StarRef.parse(0, key, "42:Test"));
        assertNotNull(StarRef.parse(51, key, "42:Test"));
    }

    @Test public void categoryChangesPreserveIdentityAndSortTime() {
        for (String name : new String[]{"", "Read later", "📘 : notes", "旅行"}) {
            StarRef original = new StarRef(-12345678901L, 85, 1760000000000L, name);
            StarRef parsed = StarRef.parse(42, StarRef.key(42, original.dialog, original.message), original.value());
            assertNotNull(parsed);
            assertEquals(original.message, parsed.message);
            assertEquals(original.dialog, parsed.dialog);
            assertEquals(original.added, parsed.added);
            assertEquals(name, parsed.category);
        }
    }

    @Test public void ignoresDamagedReferencesAndOtherPreferences() {
        String key = StarRef.key(1, 2, 3);
        assertNull(StarRef.parse(1, key, 17));
        assertNull(StarRef.parse(1, key, "bad:notes"));
        assertNull(StarRef.parse(1, key, "42"));
        assertNull(StarRef.parse(1, key + ":id", "42:"));
        assertNull(StarRef.parse(1, StarRef.key(1, 0, 3), "42:"));
        assertNull(StarRef.parse(1, StarRef.key(1, 2, -1), "42:"));
        assertNull(StarRef.parse(1, "user", "42:"));
    }
}
