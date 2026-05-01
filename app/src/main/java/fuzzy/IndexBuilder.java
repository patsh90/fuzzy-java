package fuzzy;

import java.util.List;
import java.util.stream.Stream;

/**
 * Builds an NgramIndex from a corpus of terms using pure stream operations.
 * No mutable collections are passed around — the index is built immutably
 * via Collectors.
 */
public final class IndexBuilder {

    private IndexBuilder() {}

    /**
     * Build an NgramIndex from a list of terms.
     *
     * @param corpus the list of strings to index
     * @param n      the n-gram size
     * @return an immutable NgramIndex
     */
    public static NgramIndex build(List<String> corpus, int n) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
