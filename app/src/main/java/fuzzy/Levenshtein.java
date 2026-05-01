package fuzzy;

/**
 * Levenshtein edit distance — the minimum number of single-character edits
 * (insertions, deletions, substitutions) required to change one string into
 * another.
 *
 * Two implementations are required:
 *   distance(a, b)        — naive recursive (no memoization)
 *   distanceMemoized(a, b) — uses a pure helper to populate a memo table
 *
 * Both must be pure functions with no side effects and no mutable shared state.
 */
public final class Levenshtein {

    private Levenshtein() {}

    /**
     * Compute the Levenshtein distance recursively (no memoization).
     *
     * @param a first string
     * @param b second string
     * @return edit distance between a and b
     */
    public static int distance(String a, String b) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    /**
     * Compute the Levenshtein distance using memoization for efficiency.
     *
     * @param a first string
     * @param b second string
     * @return edit distance between a and b
     */
    public static int distanceMemoized(String a, String b) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
