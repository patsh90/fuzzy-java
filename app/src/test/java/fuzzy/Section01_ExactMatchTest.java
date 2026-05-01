package fuzzy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/*
 * ─── Section 1 ───────────────────────── Exact String Matching
 *
 * With Result in hand, the next step is to use it for a concrete
 * operation: find a needle in a haystack.
 *
 * Matcher.exact(needle, haystack) returns Result&lt;MatchError, Match&gt;.
 * If the needle is found, the Match records both the matched text and
 * its 0-based starting position.
 *
 * Failures are explicit and exhaustive:
 *   - EMPTY_NEEDLE           the needle was empty
 *   - NEEDLE_LONGER_THAN_HAYSTACK  impossible to match
 *   - NOT_FOUND              no occurrence in the haystack
 *
 * Edge case: when the needle appears multiple times only the FIRST
 * occurrence is returned.
 */

class Section01_ExactMatchTest {

    @Test
    @DisplayName("needle found at the beginning of the haystack")
    void foundAtStart() {
        Result<MatchError, Match> result = Matcher.exact("hello", "hello world");

        Match match = result.fold(
                err -> { throw new AssertionError("expected match, got " + err); },
                m -> m);

        assertThat(match.position()).isEqualTo(0);
        assertThat(match.text()).isEqualTo("hello");
    }

    @Test
    @DisplayName("needle found in the middle of the haystack")
    void foundInMiddle() {
        Result<MatchError, Match> result = Matcher.exact("fox", "the quick brown fox");

        Match match = result.fold(
                err -> { throw new AssertionError("expected match"); },
                m -> m);

        assertThat(match.position()).isEqualTo(16);
    }

    @Test
    @DisplayName("needle not present returns NOT_FOUND")
    void notFound() {
        Result<MatchError, Match> result = Matcher.exact("xyz", "abcdef");

        MatchError error = result.fold(
                err -> err,
                m -> { throw new AssertionError("expected failure"); });

        assertThat(error).isEqualTo(MatchError.NOT_FOUND);
    }

    @Test
    @DisplayName("empty needle returns EMPTY_NEEDLE")
    void emptyNeedle() {
        Result<MatchError, Match> result = Matcher.exact("", "some text");

        MatchError error = result.fold(err -> err, m -> MatchError.NOT_FOUND);

        assertThat(error).isEqualTo(MatchError.EMPTY_NEEDLE);
    }

    @Test
    @DisplayName("needle longer than haystack returns NEEDLE_LONGER_THAN_HAYSTACK")
    void needleLongerThanHaystack() {
        Result<MatchError, Match> result = Matcher.exact("hello world", "hi");

        MatchError error = result.fold(err -> err, m -> MatchError.NOT_FOUND);

        assertThat(error).isEqualTo(MatchError.NEEDLE_LONGER_THAN_HAYSTACK);
    }

    @Test
    @DisplayName("needle equals haystack returns match at position 0")
    void needleEqualsHaystack() {
        Result<MatchError, Match> result = Matcher.exact("abc", "abc");

        Match match = result.fold(
                err -> { throw new AssertionError("expected match"); },
                m -> m);

        assertThat(match.position()).isEqualTo(0);
        assertThat(match.text()).isEqualTo("abc");
    }

    @Test
    @DisplayName("multiple occurrences return the first one")
    void firstOccurrenceOnly() {
        Result<MatchError, Match> result = Matcher.exact("ana", "banana");

        Match match = result.fold(
                err -> { throw new AssertionError("expected match"); },
                m -> m);

        assertThat(match.position()).isEqualTo(1);
    }
}
