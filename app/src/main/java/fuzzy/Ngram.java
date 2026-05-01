package fuzzy;

/**
 * An n-gram is a contiguous sequence of n characters extracted from a string.
 * Immutable and suitable for use as a map key.
 */
public record Ngram(String value) {}
