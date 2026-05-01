package fuzzy;

import java.util.stream.Stream;

/**
 * N-gram tokenization — splits a string into contiguous character sequences of
 * length {@code n}.
 *
 * Examples:
 *   text = "hello", n = 2  →  Stream.of("he", "el", "ll", "lo")
 *   text = "hello", n = 3  →  Stream.of("hel", "ell", "llo")
 *
 * If the text is shorter than n, the stream is empty.
 * Tokenization is case-sensitive. No padding is applied.
 * The returned stream may contain duplicate Ngrams if the text has repeats.
 */
public final class NgramTokenizer {

    private NgramTokenizer() {}

    /**
     * Tokenize {@code text} into n-grams of length {@code n}.
     *
     * @param text the input string
     * @param n    the n-gram length (must be >= 1)
     * @return a sequential Stream of Ngram objects
     */
    public static Stream<Ngram> tokenize(String text, int n) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
