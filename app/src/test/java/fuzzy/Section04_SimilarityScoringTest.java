package fuzzy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/*
 * ─── Section 4 ───────────────────── Similarity Scoring
 *
 * Edit distance is an absolute count — 2 edits may mean "close" for long
 * words but "unrelated" for short ones.  Normalising into a 0–1 score
 * makes comparison between terms of different lengths meaningful.
 *
 *   score = 1.0 - (min(distance, maxDistance) / max(a.length(), b.length()))
 *
 *   - Identical strings → 1.0
 *   - Distance capped by maxDistance prevents negative scores when
 *     distance exceeds the threshold (we floor at 0.0)
 *   - Both strings empty → 1.0 (they are identical)
 *   - maxDistance < 0 → InvalidInput (programmer error at the boundary)
 *
 * Everything the caller gets back is a Result — no raw exceptions, no
 * magic double values (e.g. NaN, -1) used as error sentinels.
 */

class Section04_SimilarityScoringTest {

    @Test
    @DisplayName("identical non-empty strings score 1.0")
    void identicalStrings() {
        var result = Similarity.score("hello", "hello", 3);

        result.fold(
                err -> { throw new AssertionError("unexpected error: " + err); },
                score -> assertThat(score.value()).isEqualTo(1.0));
    }

    @Test
    @DisplayName("both empty strings score 1.0")
    void bothEmpty() {
        var result = Similarity.score("", "", 0);

        result.fold(
                err -> { throw new AssertionError("unexpected error"); },
                score -> assertThat(score.value()).isEqualTo(1.0));
    }

    @Test
    @DisplayName("completely dissimilar strings score 0.0 when distance equals max length")
    void completelyDissimilar() {
        var result = Similarity.score("abc", "xyz", 10);

        result.fold(
                err -> { throw new AssertionError("unexpected error: " + err); },
                score -> assertThat(score.value()).isEqualTo(0.0));
    }

    @Test
    @DisplayName("kitten/sitting with maxDistance=5 scores ~0.571")
    void kittenSitting() {
        var result = Similarity.score("kitten", "sitting", 5);

        result.fold(
                err -> { throw new AssertionError("unexpected error: " + err); },
                score -> assertThat(score.value())
                        .isGreaterThan(0.57)
                        .isLessThan(0.58));
    }

    @Test
    @DisplayName("score is never negative when capped by maxDistance")
    void nonNegativeScore() {
        var result = Similarity.score("a", "abcdefgh", 1);

        result.fold(
                err -> { throw new AssertionError("unexpected error: " + err); },
                score -> assertThat(score.value()).isGreaterThanOrEqualTo(0.0));
    }

    @Test
    @DisplayName("negative maxDistance returns Failure with InvalidInput")
    void negativeMaxDistance() {
        var result = Similarity.score("hello", "hello", -1);

        result.fold(
                err -> assertThat(err.message()).contains("maxDistance"),
                score -> { throw new AssertionError("expected InvalidInput"); });
    }

    @Test
    @DisplayName("score is always in [0.0, 1.0] for valid inputs")
    void scoreInValidRange() {
        var pairs = new String[][]{
                {"a", ""},
                {"abc", "xyz"},
                {"hello", "hxllo"},
                {"", ""},
                {"java", "jazz"}
        };

        for (var pair : pairs) {
            var result = Similarity.score(pair[0], pair[1], 10);

            result.fold(
                    err -> { throw new AssertionError("unexpected error for " + pair[0] + "," + pair[1]); },
                    score -> {
                        assertThat(score.value())
                                .as("score for '%s' vs '%s'", pair[0], pair[1])
                                .isBetween(0.0, 1.0);
                        return null;
                    });
        }
    }
}
