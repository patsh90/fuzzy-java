package fuzzy;

/**
 * Exact string matching. Searches for a needle in a haystack and returns
 * a Result containing either a Match (with position) or a MatchError.
 *
 * Design constraints:
 * - No null anywhere — if either parameter is null, the result is Failure(EMPTY_NEEDLE)
 *   or equivalent (validate at boundary)
 * - No exceptions for control flow — all outcomes are propagated via Result
 * - Pure function — no side effects, no mutable state
 */
public final class Matcher {

    private Matcher() {}

    /**
     * Find the first occurrence of {@code needle} in {@code haystack}.
     *
     * @param needle   the substring to search for
     * @param haystack the text to search within
     * @return Success(Match) with the first occurrence, or Failure(MatchError) if not found
     */
    public static Result<MatchError, Match> exact(String needle, String haystack) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
