package fuzzy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

/*
 * ─── Section 9 ──────────────────── FuzzySearch.search
 *
 * We now have all the building blocks.  FuzzySearch.search wires them
 * together into a single entry point:
 *
 *   1. Build an n-gram index from the corpus (n=2 by default)
 *   2. Tokenize the query and retrieve candidates sorted by n-gram overlap
 *   3. Build a BK-tree from the candidate terms
 *   4. Search the BK-tree within maxDistance
 *   5. Return results ranked by edit distance, then alphabetically
 *
 * The entire pipeline is pure — no side effects, no mutable state,
 * all internal computations use Result for error propagation.
 *
 * FuzzySearch.search(query, corpus, maxDistance) → Stream&lt;RankedMatch&gt;
 * Rank 0 is the best match (lowest edit distance).
 */

class Section09_FuzzySearchTest {

    @Test
    @DisplayName("basic search returns matches ranked by edit distance")
    void basicSearch() {
        var corpus = List.of("hello", "help", "world", "heap");

        var results = FuzzySearch.search("helo", corpus, 2)
                .collect(Collectors.toList());

        assertThat(results).isNotEmpty();

        for (int i = 1; i < results.size(); i++) {
            assertThat(results.get(i).distance())
                    .isGreaterThanOrEqualTo(results.get(i - 1).distance());
        }

        for (int i = 0; i < results.size(); i++) {
            assertThat(results.get(i).rank()).isEqualTo(i);
        }
    }

    @Test
    @DisplayName("no matches within maxDistance returns empty stream")
    void noMatches() {
        var corpus = List.of("xyz", "abc");

        var results = FuzzySearch.search("hello", corpus, 1)
                .collect(Collectors.toList());

        assertThat(results).isEmpty();
    }

    @Test
    @DisplayName("exact match returns distance 0 and rank 0")
    void exactMatch() {
        var corpus = List.of("world", "hello", "help");

        var results = FuzzySearch.search("hello", corpus, 2)
                .collect(Collectors.toList());

        assertThat(results).isNotEmpty();
        assertThat(results.get(0).term()).isEqualTo("hello");
        assertThat(results.get(0).distance()).isEqualTo(0);
        assertThat(results.get(0).rank()).isEqualTo(0);
    }

    @Test
    @DisplayName("larger maxDistance includes more results")
    void largerMaxDistanceIncludesMoreResults() {
        var corpus = List.of("cat", "car", "cart", "dog");

        var tight = FuzzySearch.search("cat", corpus, 0)
                .collect(Collectors.toList());
        var wide = FuzzySearch.search("cat", corpus, 3)
                .collect(Collectors.toList());

        assertThat(wide.size()).isGreaterThanOrEqualTo(tight.size());
    }
}
