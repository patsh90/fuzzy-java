package fuzzy;

import java.util.function.Function;

/**
 * Result is a sealed type that represents either success containing a value
 * or failure containing an error. It is the fundamental building block for
 * error handling without exceptions.
 *
 * map    — transform the success value; pass through failures unchanged
 * flatMap — chain a computation that itself may fail; short-circuit on failure
 * fold   — collapse both branches into a single output value
 *
 * Using Result forces callers to explicitly handle error cases, making
 * control flow explicit and referentially transparent.
 */
public sealed interface Result<E, A> {

    <B> Result<E, B> map(Function<? super A, ? extends B> f);

    <B> Result<E, B> flatMap(Function<? super A, Result<E, B>> f);

    <B> B fold(Function<? super E, ? extends B> onError, Function<? super A, ? extends B> onSuccess);

    record Success<E, A>(A value) implements Result<E, A> {

        public <B> Result<E, B> map(Function<? super A, ? extends B> f) {
            throw new UnsupportedOperationException("TODO: implement");
        }

        public <B> Result<E, B> flatMap(Function<? super A, Result<E, B>> f) {
            throw new UnsupportedOperationException("TODO: implement");
        }

        public <B> B fold(Function<? super E, ? extends B> onError, Function<? super A, ? extends B> onSuccess) {
            throw new UnsupportedOperationException("TODO: implement");
        }
    }

    record Failure<E, A>(E error) implements Result<E, A> {

        public <B> Result<E, B> map(Function<? super A, ? extends B> f) {
            throw new UnsupportedOperationException("TODO: implement");
        }

        public <B> Result<E, B> flatMap(Function<? super A, Result<E, B>> f) {
            throw new UnsupportedOperationException("TODO: implement");
        }

        public <B> B fold(Function<? super E, ? extends B> onError, Function<? super A, ? extends B> onSuccess) {
            throw new UnsupportedOperationException("TODO: implement");
        }
    }
}
