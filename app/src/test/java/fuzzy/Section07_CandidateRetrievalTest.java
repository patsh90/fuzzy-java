package fuzzy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

/*
 * ─── Section 7 ──────────────────── Candidate Retrieval
 *
 * Now we have an index.  Given a query, tokenize it, look up each n-gram
 * in the index, and count how many n-grams each corpus term shares with
 * the query.  Sort candidates by overlap count descending.
 *
 * CandidateFinder.find(index, query, n) → Stream&lt;Candidate&gt;
 *
 *   - Terms sharing no n-grams with the query are excluded entirely.
 *   - Ties on overlap count keep insertion order (stable sort).
 *
 * This gives us a much smaller list to run edit-distance verification
 * against (Sections 8–9).
 */

class Section07_CandidateRetrievalTest {

    @Test
    @DisplayName("candidates sorted by overlap count descending")
    void sortedByOverlap() {
        var index = IndexBuilder.build(
                List.of("hello", "help", "world", "held", "heap"), 2);

        var candidates = CandidateFinder.find(index, "helo", 2)
                .collect(Collectors.toList());

        assertThat(candidates).isNotEmpty();
        assertThat(candidates.get(0).overlapCount())
                .isGreaterThanOrEqualTo(candidates.get(1).overlapCount());

        assertThat(candidates).extracting(Candidate::term)
                .contains("hello", "help", "held", "heap");
    }

    @Test
    @DisplayName("query with no overlapping n-grams returns empty stream")
    void noOverlap() {
        var index = IndexBuilder.build(List.of("cat", "dog", "bat"), 2);
        var candidates = CandidateFinder.find(index, "zzz", 2)
                .collect(Collectors.toList());

        assertThat(candidates).isEmpty();
    }

    @Test
    @DisplayName("all corpus terms share at least one n-gram with query")
    void allTermsMatch() {
        var index = IndexBuilder.build(List.of("cat", "car", "cab"), 2);
        var candidates = CandidateFinder.find(index, "ca", 2)
                .map(Candidate::term)
                .collect(Collectors.toList());

        assertThat(candidates).containsExactlyInAnyOrder("cat", "car", "cab");
    }

    @Test
    @DisplayName("tied overlap counts preserve stable ordering")
    void tiedOverlapStable() {
        var index = IndexBuilder.build(List.of("bat", "cat", "rat"), 2);

        var candidates = CandidateFinder.find(index, "mat", 2)
                .collect(Collectors.toList());

        assertThat(candidates).allMatch(c -> c.overlapCount() == 1);
        assertThat(candidates).extracting(Candidate::term)
                .containsExactly("bat", "cat", "rat");
    }
}
