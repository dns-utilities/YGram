package org.telegram.ui.ygram;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.Assert.*;

public class SavedHistoryTest {
    private final SavedHistory<String> history = new SavedHistory<>();

    @Test public void sortedAndEditedOnceAcrossOverlappingPages() {
        history.put(45, "old");
        history.put(42, "earlier");
        history.put(45, "edited");
        history.put(-1, "pending");
        history.put(0, "service");
        assertEquals(Arrays.asList("edited", "earlier"), new ArrayList<>(history.newestFirst()));
    }

    @Test public void arrivalsAndDeletesDoNotChangeTheOlderPageCursor() {
        history.put(20, "a");
        history.finishPage(20, true, false);
        history.put(25, "b");
        assertTrue(history.remove(20));
        assertFalse(history.remove(20));
        assertEquals(20, history.offset());
        assertTrue(history.contains(25));
        history.finishPage(10, false, false);
        assertEquals(10, history.offset());
    }

    @Test public void repeatedCursorFallsBackOnceThenStops() {
        history.finishPage(13, true, false);
        history.finishPage(13, true, false);
        assertFalse(history.atEnd());
        assertFalse(history.fromCache());
        history.finishPage(13, false, false);
        assertTrue(history.atEnd());
    }

    @Test public void emptyCacheCanStillHaveServerHistory() {
        history.finishPage(0, true, false);
        assertFalse(history.fromCache());
        history.finishPage(6, false, true);
        assertTrue(history.atEnd());
        assertEquals(6, history.offset());
    }

    @Test public void clearingIsIsolatedToOneFeed() {
        SavedHistory<String> other = new SavedHistory<>();
        other.put(9, "other");
        history.put(9, "saved");
        history.finishPage(9, true, false);
        history.clear();
        assertTrue(history.newestFirst().isEmpty());
        assertEquals(0, history.offset());
        assertTrue(history.atEnd());
        assertTrue(other.contains(9));
        assertFalse(other.atEnd());
    }
}
