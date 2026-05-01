package fuzzy;

/**
 * Similarity scoring — converts edit distance into a normalised 0–1 score.
 *
 * Formula: score = 1.0 - (min(distance, maxDistance) / max(a.length(), b.length()))
 *
 * - Identical strings => 1.0
 * - Distance capped at maxDistance means a string that is too far away
 *   still gets a non-negative score based on the cap
 * - maxDistance == 0 means only exact matches score 1.0
 *
 * All errors (invalid input, nulls) are surfaced via Result<InvalidInput, Score>.
 */
public final class Similarity {

    private Similarity() {}

    /**
     * Score the similarity of two strings given a maximum edit distance.
     *
     * @param a           first string
     * @param b           second string
     * @param maxDistance maximum edit distance to consider for scoring
     * @return Success(Score) with a value in [0.0, 1.0], or Failure(InvalidInput)
     */
    public static Result<InvalidInput, Score> score(String a, String b, int maxDistance) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
