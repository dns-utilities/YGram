package org.telegram.ui.ygram;

import java.util.Collection;
import java.util.TreeMap;

/** Self-dialog IDs increase over time. Live arrivals must never move the older-page cursor. */
final class SavedHistory<T> {
    private final TreeMap<Integer, T> items = new TreeMap<>();
    private int offset;
    private boolean end, networkOnly;

    void put(int id, T item) {
        if (id > 0 && item != null) items.put(id, item);
    }

    boolean remove(int id) { return items.remove(id) != null; }
    boolean contains(int id) { return items.containsKey(id); }
    Collection<T> newestFirst() { return items.descendingMap().values(); }
    int offset() { return offset; }
    boolean fromCache() { return !networkOnly; }
    boolean atEnd() { return end; }

    void finishPage(int oldest, boolean cached, boolean last) {
        boolean advanced = oldest > 0 && (offset == 0 || oldest < offset);
        if (advanced) offset = oldest;
        // A local page can contain only pending uploads. Ask for confirmed history once.
        networkOnly = cached && !advanced && !last;
        end = last || !cached && !advanced;
    }

    void clear() {
        items.clear();
        end = true;
        offset = 0;
    }
}
