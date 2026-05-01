package fuzzy;

/**
 * A match result from a fuzzy search, ranked by edit distance (ascending).
 *
 * @param term     the matched term from the corpus
 * @param distance the Levenshtein distance from the query
 * @param rank     rank within this search result set (0 = best match)
 */
public record RankedMatch(String term, int distance, int rank) {}
