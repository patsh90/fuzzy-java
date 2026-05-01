package fuzzy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/*
 * ─── Section 3 ────────────────────── Bounded Edit Distance
 *
 * Computing the full Levenshtein distance for every candidate in a large
 * corpus is wasteful — once the distance exceeds the user's tolerance,
 * the exact value stops mattering.
 *
 * BoundedEditDistance.compute(a, b, threshold) returns:
 *   Success(Distance)   if distance <= threshold
 *   Failure(ExceedsThreshold)  otherwise
 *
 * The ExceedsThreshold record carries both the threshold and the
 * actual distance (useful for debugging and for scoring in Section 4).
 *
 * Important: the implementation must short-circuit — continuing to
 * compute the full distance once the minimum in a row exceeds the
 * threshold is unnecessary work.
 */

class Section03_BoundedEditDistanceTest {

    @Test
    @DisplayName("distance within threshold returns Success")
    void withinThreshold() {
        var result = BoundedEditDistance.compute("kitten", "sitting", 5);

        result.fold(
                err -> { throw new AssertionError("expected within threshold, got " + err); },
                dist -> assertThat(dist.value()).isEqualTo(3));
    }

    @Test
    @DisplayName("distance exceeding threshold returns Failure")
    void exceedsThreshold() {
        var result = BoundedEditDistance.compute("kitten", "sitting", 2);

        result.fold(
                err -> {
                    assertThat(err.threshold()).isEqualTo(2);
                    assertThat(err.actual()).isEqualTo(3);
                    return null;
                },
                dist -> { throw new AssertionError("expected distance to exceed threshold"); });
    }

    @Test
    @DisplayName("distance exactly at threshold is Success")
    void atThreshold() {
        var result = BoundedEditDistance.compute("cat", "car", 1);

        result.fold(
                err -> { throw new AssertionError("expected within threshold"); },
                dist -> assertThat(dist.value()).isEqualTo(1));
    }

    @Test
    @DisplayName("threshold 0 requires an exact match")
    void thresholdZero() {
        var same = BoundedEditDistance.compute("abc", "abc", 0);
        same.fold(
                err -> { throw new AssertionError("identical strings should be within threshold 0"); },
                dist -> assertThat(dist.value()).isEqualTo(0));

        var diff = BoundedEditDistance.compute("abc", "abd", 0);
        diff.fold(
                err -> {
                    assertThat(err.threshold()).isEqualTo(0);
                    assertThat(err.actual()).isEqualTo(1);
                    return null;
                },
                dist -> { throw new AssertionError("different strings exceed threshold 0"); });
    }

    @Test
    @DisplayName("both strings empty: distance 0 is within any threshold")
    void bothEmpty() {
        var result = BoundedEditDistance.compute("", "", 0);

        result.fold(
                err -> { throw new AssertionError("empty vs empty should be distance 0"); },
                dist -> assertThat(dist.value()).isEqualTo(0));
    }
}
