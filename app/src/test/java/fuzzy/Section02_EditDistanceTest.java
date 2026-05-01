package fuzzy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/*
 * ─── Section 2 ───────────────────── Edit Distance (Levenshtein)
 *
 * Exact matching is not enough — users make typos.  We need to measure
 * how *far* two strings are from each other.
 *
 * Levenshtein distance counts the minimum number of single-character
 * edits (insertion, deletion, substitution) to turn string a into b.
 *
 * Naive recursive solution:
 *   If either string is empty, distance = length of the other.
 *   If first chars match, skip them.
 *   Otherwise, take the minimum of:
 *     - delete  first char of a  →  1 + distance(a.tail, b)
 *     - insert  first char of b  →  1 + distance(a, b.tail)
 *     - substitute              →  1 + distance(a.tail, b.tail)
 *
 * This is O(3^n) — unusable beyond ~10 chars.  The memoized version
 * builds a distance matrix bottom-up, O(m*n) time and space.
 *
 * Pure-helper memoization means no class-level mutable state — compute
 * the matrix inside distanceMemoized and return the bottom-right cell.
 */

class Section02_EditDistanceTest {

    @Test
    @DisplayName("identical strings have distance 0")
    void identicalStrings() {
        assertThat(Levenshtein.distance("abc", "abc")).isEqualTo(0);
        assertThat(Levenshtein.distanceMemoized("abc", "abc")).isEqualTo(0);
    }

    @Test
    @DisplayName("empty string vs non-empty: distance equals length")
    void emptyString() {
        assertThat(Levenshtein.distance("", "hello")).isEqualTo(5);
        assertThat(Levenshtein.distance("hello", "")).isEqualTo(5);
        assertThat(Levenshtein.distance("", "")).isEqualTo(0);
    }

    @Test
    @DisplayName("single substitution costs 1")
    void substitution() {
        assertThat(Levenshtein.distance("cat", "car")).isEqualTo(1);
        assertThat(Levenshtein.distanceMemoized("cat", "car")).isEqualTo(1);
    }

    @Test
    @DisplayName("single insertion costs 1")
    void insertion() {
        assertThat(Levenshtein.distance("cat", "cats")).isEqualTo(1);
        assertThat(Levenshtein.distanceMemoized("cat", "cats")).isEqualTo(1);
    }

    @Test
    @DisplayName("single deletion costs 1")
    void deletion() {
        assertThat(Levenshtein.distance("cats", "cat")).isEqualTo(1);
        assertThat(Levenshtein.distanceMemoized("cats", "cat")).isEqualTo(1);
    }

    @Test
    @DisplayName("classic example: kitten -> sitting = 3")
    void kittenToSitting() {
        int d = Levenshtein.distance("kitten", "sitting");
        assertThat(d).isEqualTo(3);

        int dm = Levenshtein.distanceMemoized("kitten", "sitting");
        assertThat(dm).isEqualTo(3);
    }

    @Test
    @DisplayName("saturday -> sunday = 3")
    void saturdayToSunday() {
        assertThat(Levenshtein.distance("saturday", "sunday")).isEqualTo(3);
        assertThat(Levenshtein.distanceMemoized("saturday", "sunday")).isEqualTo(3);
    }

    @Test
    @DisplayName("distance is symmetric: d(a,b) == d(b,a)")
    void symmetry() {
        int ab = Levenshtein.distance("algorithm", "logarithm");
        int ba = Levenshtein.distance("logarithm", "algorithm");
        assertThat(ab).isEqualTo(ba);

        int abm = Levenshtein.distanceMemoized("algorithm", "logarithm");
        int bam = Levenshtein.distanceMemoized("logarithm", "algorithm");
        assertThat(abm).isEqualTo(bam);
    }

    @Test
    @DisplayName("memoized matches recursive for a non-trivial case")
    void memoizedMatchesRecursive() {
        String a = "exponential";
        String b = "polynomial";

        assertThat(Levenshtein.distanceMemoized(a, b))
                .isEqualTo(Levenshtein.distance(a, b));
    }
}
