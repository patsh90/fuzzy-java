package fuzzy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/*
 * ─── Section 0 ──────────────────────────────────── Result&lt;E, A&gt;
 *
 * Exceptions are invisible goto.  A method that throws forces every
 * caller — possibly many stack-frames away — to guess what can go wrong.
 *
 * The Result type makes failure an ordinary value.  Every caller that
 * receives a Result MUST inspect it before using the payload.  This
 * trades convenience for correctness.
 *
 * Three fundamental operations:
 *
 *   map(f)
 *     Transform the success value with f.  Failures pass through
 *     unchanged — no try/catch, no instanceof checks in user code.
 *
 *   flatMap(f)
 *     Chain a computation that itself returns Result.  If this is a
 *     Failure, the chain short-circuits (monadic bind).
 *
 *   fold(onError, onSuccess)
 *     Collapse both branches into a single output value.  You must
 *     supply BOTH continuations.  There is no .get() that throws.
 *
 * All three are needed to implement every later section.  The tests
 * below prove that map, flatMap and fold obey the expected laws.
 */

class Section00_ResultTest {

    @Test
    @DisplayName("fold invokes onSuccess for a Success value")
    void foldOnSuccess() {
        var result = new Result.Success<String, Integer>(42);

        String output = result.fold(
                err -> "error: " + err,
                val -> "success: " + val);

        assertThat(output).isEqualTo("success: 42");
    }

    @Test
    @DisplayName("fold invokes onError for a Failure value")
    void foldOnFailure() {
        var result = new Result.Failure<String, Integer>("boom");

        String output = result.fold(
                err -> "caught: " + err,
                val -> "value: " + val);

        assertThat(output).isEqualTo("caught: boom");
    }

    @Test
    @DisplayName("map transforms the value inside Success")
    void mapOnSuccess() {
        var result = new Result.Success<String, Integer>(7);

        Result<String, Integer> mapped = result.map(x -> x * 3);

        String output = mapped.fold(err -> "err", val -> String.valueOf(val));
        assertThat(output).isEqualTo("21");
    }

    @Test
    @DisplayName("map on Failure propagates the error unchanged")
    void mapOnFailure() {
        Result<String, Integer> result = new Result.Failure<>("oops");

        Result<String, Integer> mapped = result.map(x -> x + 1);

        String output = mapped.fold(err -> err, val -> "val");
        assertThat(output).isEqualTo("oops");
    }

    @Test
    @DisplayName("flatMap on Success chains to the next computation")
    void flatMapOnSuccess() {
        Result<String, Integer> result = new Result.Success<String, Integer>(10);

        Result<String, Integer> chained = result.flatMap(x ->
                new Result.Success<String, Integer>(x * 2));

        String output = chained.fold(err -> err, String::valueOf);
        assertThat(output).isEqualTo("20");
    }

    @Test
    @DisplayName("flatMap on Success can switch from Success to Failure")
    void flatMapSuccessToFailure() {
        Result<String, Integer> result = new Result.Success<String, Integer>(5);

        Result<String, Integer> chained = result.flatMap(x ->
                new Result.Failure<>("value " + x + " is invalid"));

        String output = chained.fold(err -> err, val -> "ok:" + val);
        assertThat(output).isEqualTo("value 5 is invalid");
    }

    @Test
    @DisplayName("flatMap on Failure short-circuits without calling the function")
    void flatMapOnFailure() {
        Result<String, Integer> result = new Result.Failure<>("fail-early");

        Result<String, Integer> chained = result.flatMap(x ->
                new Result.Success<String, Integer>(x * 100));

        String output = chained.fold(err -> "error-" + err, String::valueOf);
        assertThat(output).isEqualTo("error-fail-early");
    }

    @Test
    @DisplayName("map and flatMap compose: Success pipeline")
    void successPipeline() {
        Result<String, Integer> start = new Result.Success<String, Integer>(2);

        Result<String, Integer> pipeline = start
                .map(x -> x + 3)
                .flatMap(x -> new Result.Success<String, Integer>(x * 10));

        String output = pipeline.fold(err -> "err", String::valueOf);
        assertThat(output).isEqualTo("50");
    }

    @Test
    @DisplayName("Failure pipeline: map and flatMap are no-ops on Failure")
    void failurePipeline() {
        Result<String, Integer> start = new Result.Failure<>("init-error");

        Result<String, Integer> pipeline = start
                .map(x -> x + 1)
                .flatMap(x -> new Result.Success<String, Integer>(x * 10));

        String output = pipeline.fold(err -> err, String::valueOf);
        assertThat(output).isEqualTo("init-error");
    }

    @Test
    @DisplayName("Type transformation with map: Integer to String")
    void typeTransformation() {
        Result<String, Integer> result = new Result.Success<String, Integer>(42);

        Result<String, String> transformed = result.map(String::valueOf);

        String output = transformed.fold(err -> "e", val -> val);
        assertThat(output).isEqualTo("42");
    }
}
