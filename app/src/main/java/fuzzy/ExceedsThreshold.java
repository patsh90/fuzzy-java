package fuzzy;

/**
 * Indicates that an edit distance computation exceeded the allowed threshold.
 *
 * @param threshold the maximum allowed distance
 * @param actual    the computed distance that exceeded the threshold
 */
public record ExceedsThreshold(int threshold, int actual) {}
