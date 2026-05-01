package fuzzy;

/**
 * A successful exact match result.
 *
 * @param text     the matched substring
 * @param position the 0-based index where the match starts in the haystack
 */
public record Match(String text, int position) {}
