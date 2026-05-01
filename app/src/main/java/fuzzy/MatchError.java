package fuzzy;

/**
 * Errors that can occur during exact string matching.
 */
public enum MatchError {
    NOT_FOUND,
    EMPTY_NEEDLE,
    NEEDLE_LONGER_THAN_HAYSTACK
}
