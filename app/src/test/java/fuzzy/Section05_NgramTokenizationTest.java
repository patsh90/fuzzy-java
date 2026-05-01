package fuzzy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

/*
 * ─── Section 5 ─────────────────────── N-gram Tokenization
 *
 * Levenshtein distance on every term in a 100 000-word corpus is far too
 * slow.  We need a way to rapidly narrow the candidates — that's where
 * n-grams come in.
 *
 * An n-gram is a sliding window of n consecutive characters.  Two
 * strings that are "close" to each other share many n-grams.  Tokenizing
 * both the query and every corpus term into n-grams lets us build an
 * inverted index (Section 6) for fast candidate retrieval (Section 7).
 *
 * NgramTokenizer.tokenize(text, n) → Stream&lt;Ngram&gt;
 *
 *   - "hello", n=2 → ["he","el","ll","lo"]
 *   - "hello", n=3 → ["hel","ell","llo"]
 *   - text shorter than n → empty stream
 *   - n=1 → individual characters
 *   - duplicate n-grams ARE preserved (deduplication happens in the index)
 *
 * No null anywhere — null input is rejected with NullPointerException
 * at the boundary (a programming error, not a recoverable failure).
 */

class Section05_NgramTokenizationTest {

    @Test
    @DisplayName("bigrams from hello")
    void bigrams() {
        var ngrams = NgramTokenizer.tokenize("hello", 2)
                .map(Ngram::value)
                .collect(Collectors.toList());

        assertThat(ngrams).containsExactly("he", "el", "ll", "lo");
    }

    @Test
    @DisplayName("trigrams from hello")
    void trigrams() {
        var ngrams = NgramTokenizer.tokenize("hello", 3)
                .map(Ngram::value)
                .collect(Collectors.toList());

        assertThat(ngrams).containsExactly("hel", "ell", "llo");
    }

    @Test
    @DisplayName("text shorter than n produces empty stream")
    void textShorterThanN() {
        var ngrams = NgramTokenizer.tokenize("ab", 3)
                .collect(Collectors.toList());

        assertThat(ngrams).isEmpty();
    }

    @Test
    @DisplayName("text equal to n produces one n-gram")
    void textEqualToN() {
        var ngrams = NgramTokenizer.tokenize("abc", 3)
                .map(Ngram::value)
                .collect(Collectors.toList());

        assertThat(ngrams).containsExactly("abc");
    }

    @Test
    @DisplayName("unigrams are individual characters")
    void unigrams() {
        var ngrams = NgramTokenizer.tokenize("abc", 1)
                .map(Ngram::value)
                .collect(Collectors.toList());

        assertThat(ngrams).containsExactly("a", "b", "c");
    }

    @Test
    @DisplayName("duplicate n-grams are preserved in the stream")
    void duplicateNgrams() {
        var ngrams = NgramTokenizer.tokenize("loll", 2)
                .map(Ngram::value)
                .collect(Collectors.toList());

        assertThat(ngrams).containsExactly("lo", "ol", "ll");
    }
}
