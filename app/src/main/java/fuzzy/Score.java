package fuzzy;

/**
 * A normalised similarity score in the range [0.0, 1.0].
 * 1.0 means identical, 0.0 means maximally different.
 */
public record Score(double value) {

    public Score {
        if (value < 0.0 || value > 1.0) {
            throw new UnsupportedOperationException("TODO: implement validation");
        }
    }
}
