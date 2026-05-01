package fuzzy;

import java.util.stream.Stream;

/**
 * Candidate retrieval — given an NgramIndex and a query string, tokenize the
 * query into n-grams, look up each n-gram in the index, and return a stream
 * of Candidate objects sorted by n-gram overlap count (descending).
 *
 * Higher overlap means the term shares more n-grams with the query, making it
 * a better candidate for subsequent edit-distance verification.
 */
public final class CandidateFinder {

    private CandidateFinder() {}

    /**
     * Find candidate terms from the index that share n-grams with the query.
     *
     * @param index the pre-built n-gram index
     * @param query the search query string
     * @param n     the n-gram size used when the index was built
     * @return Stream of Candidates, sorted by overlapCount descending
     */
    public static Stream<Candidate> find(NgramIndex index, String query, int n) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
