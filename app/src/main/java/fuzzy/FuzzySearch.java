package fuzzy;

import java.util.List;
import java.util.stream.Stream;

/**
 * FuzzySearch orchestrates the full pipeline:
 *
 *   1. Build an n-gram index from the corpus
 *   2. Tokenize the query and retrieve candidates via n-gram overlap
 *   3. Build a BK-tree from the candidate terms (or full corpus for small corpora)
 *   4. Search the BK-tree within maxDistance
 *   5. Rank results by edit distance, returning a Stream<RankedMatch>
 *
 * All errors (null inputs, invalid thresholds) are surfaced via Result.
 * No nulls, no exceptions for control flow, no mutable state.
 */
public final class FuzzySearch {

    private FuzzySearch() {}

    /**
     * Search a corpus for terms similar to the query within maxDistance.
     *
     * @param query       the search query
     * @param corpus      the list of terms to search within
     * @param maxDistance maximum edit distance (inclusive)
     * @return Stream of RankedMatch ordered by distance (ascending)
     */
    public static Stream<RankedMatch> search(String query, List<String> corpus, int maxDistance) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
