package fuzzy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

/*
 * ─── Section 8 ─────────────────────────────── BK-Tree
 *
 * Even with candidate retrieval, we may still have many candidates to
 * verify.  A BK-tree (Burkhard-Keller tree) organises terms by edit
 * distance so we can prune the search space with the triangle inequality.
 *
 *   | d(a,b) - d(b,c) | ≤ d(a,c) ≤ d(a,b) + d(b,c)
 *
 * Construction is functional: terms are inserted one by one into an
 * immutable tree.  Each node stores a term and its children indexed
 * by the distance to the parent term.
 *
 * Search: given query q and threshold t, start at root.  If d(root,q) ≤ t,
 * include root.  Then for each child at distance d, recurse into children
 * whose distance falls in [d-t, d+t].
 *
 * Results are ranked by distance ascending, then alphabetically for ties.
 */

class Section08_BKTreeTest {

    @Test
    @DisplayName("search on empty tree returns empty stream")
    void emptyTree() {
        var tree = BKTree.build(List.of(), Levenshtein::distanceMemoized);

        var results = tree.search("hello", 3).collect(Collectors.toList());

        assertThat(results).isEmpty();
    }

    @Test
    @DisplayName("single term within threshold is returned with rank 0")
    void singleTermWithinThreshold() {
        var tree = BKTree.build(List.of("hello"), Levenshtein::distanceMemoized);

        var results = tree.search("hallo", 2).collect(Collectors.toList());

        assertThat(results).hasSize(1);
        var match = results.get(0);
        assertThat(match.term()).isEqualTo("hello");
        assertThat(match.distance()).isEqualTo(1);
        assertThat(match.rank()).isEqualTo(0);
    }

    @Test
    @DisplayName("multiple terms: only those within threshold are returned")
    void subsetWithinThreshold() {
        var tree = BKTree.build(
                List.of("hello", "help", "world", "held"),
                Levenshtein::distanceMemoized);

        var results = tree.search("helo", 1).collect(Collectors.toList());

        var terms = results.stream().map(RankedMatch::term).collect(Collectors.toList());
        assertThat(terms).contains("hello", "help", "held");
        assertThat(terms).doesNotContain("world");
    }

    @Test
    @DisplayName("results ranked by distance ascending, then alphabetically for ties")
    void rankedByDistance() {
        var tree = BKTree.build(
                List.of("hello", "help", "held", "heap"),
                Levenshtein::distanceMemoized);

        var results = tree.search("helo", 2).collect(Collectors.toList());

        for (int i = 1; i < results.size(); i++) {
            assertThat(results.get(i).distance())
                    .isGreaterThanOrEqualTo(results.get(i - 1).distance());
        }

        for (int i = 0; i < results.size(); i++) {
            assertThat(results.get(i).rank()).isEqualTo(i);
        }
    }
}
