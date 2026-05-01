package fuzzy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/*
 * ─── Section 6 ──────────────────────── N-gram Index
 *
 * Given a corpus, we tokenize every term into n-grams and build an
 * inverted index: Map&lt;Ngram, Set&lt;String&gt;&gt; mapping each n-gram to the
 * set of terms that contain it.
 *
 * IndexBuilder.build(corpus, n) → NgramIndex
 *
 * The index is immutable — once built, inserting new terms would require
 * a whole new index.
 *
 * Build it with streams and Collectors — no mutable intermediate
 * collections.  The resulting Map must be unmodifiable.
 */

class Section06_NgramIndexTest {

    @Test
    @DisplayName("empty corpus produces an empty index")
    void emptyCorpus() {
        var index = IndexBuilder.build(List.of(), 2);

        assertThat(index.index()).isEmpty();
    }

    @Test
    @DisplayName("single term: each bigram maps to the term")
    void singleTerm() {
        var index = IndexBuilder.build(List.of("cat"), 2);

        assertThat(index.index()).containsOnlyKeys(
                new Ngram("ca"), new Ngram("at"));

        assertThat(index.index().get(new Ngram("ca"))).containsExactly("cat");
        assertThat(index.index().get(new Ngram("at"))).containsExactly("cat");
    }

    @Test
    @DisplayName("shared bigrams across terms produce a set of both terms")
    void sharedBigrams() {
        var index = IndexBuilder.build(List.of("cat", "car"), 2);

        assertThat(index.index().get(new Ngram("ca"))).containsExactlyInAnyOrder("cat", "car");
        assertThat(index.index().get(new Ngram("at"))).containsExactly("cat");
        assertThat(index.index().get(new Ngram("ar"))).containsExactly("car");
    }

    @Test
    @DisplayName("termsFor returns empty set for unknown n-gram")
    void termsForMissing() {
        var index = IndexBuilder.build(List.of("dog"), 2);

        assertThat(index.termsFor(new Ngram("zz"))).isEmpty();
    }

    @Test
    @DisplayName("index is immutable — returned map cannot be modified")
    void indexIsImmutable() {
        var index = IndexBuilder.build(List.of("abc"), 2);

        assertThat(index.index()).isUnmodifiable();
        assertThat(index.index().get(new Ngram("ab"))).isUnmodifiable();
    }
}
