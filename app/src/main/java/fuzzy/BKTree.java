package fuzzy;

import java.util.List;
import java.util.function.ToIntBiFunction;
import java.util.stream.Stream;

/**
 * A BK-tree (Burkhard-Keller tree) is a metric tree that supports efficient
 * range queries for edit distance. It is built once from a set of terms using
 * a distance function and then queried repeatedly.
 *
 * Construction is functional: nodes are created bottom-up without mutation.
 * Search returns results within the given threshold, ranked by distance.
 *
 * The distance function must satisfy the triangle inequality for correct
 * results (Levenshtein distance does).
 */
public final class BKTree {

    /**
     * Build a BK-tree from a list of terms using the given distance function.
     *
     * @param terms      the terms to insert into the tree
     * @param distanceFn a function computing edit distance between two strings
     * @return a new immutable BKTree
     */
    public static BKTree build(List<String> terms, ToIntBiFunction<String, String> distanceFn) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /**
     * Search the tree for terms within {@code threshold} edit distance of
     * {@code query}. Results are ranked by distance (ascending), then
     * alphabetically by term for ties.
     *
     * @param query     the search query
     * @param threshold maximum edit distance (inclusive)
     * @return Stream of RankedMatch, rank 0 = best match
     */
    public Stream<RankedMatch> search(String query, int threshold) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
