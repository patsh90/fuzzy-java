package fuzzy;

/**
 * Bounded edit distance — computes Levenshtein distance but short-circuits
 * when the distance exceeds a given threshold.
 *
 * Returns Result(ExceedsThreshold, Distance) rather than throwing.
 * This is a performance optimization: for large thresholds, avoid computing
 * the full edit distance once we know it will exceed the bound.
 */
public final class BoundedEditDistance {

    private BoundedEditDistance() {}

    /**
     * Compute the edit distance between {@code a} and {@code b}, but stop
     * early if the distance exceeds {@code threshold}.
     *
     * @param a         first string
     * @param b         second string
     * @param threshold maximum allowed edit distance
     * @return Success(Distance) if within threshold, Failure(ExceedsThreshold) otherwise
     */
    public static Result<ExceedsThreshold, Distance> compute(String a, String b, int threshold) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
