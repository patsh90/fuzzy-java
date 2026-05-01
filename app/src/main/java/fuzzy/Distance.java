package fuzzy;

/**
 * An edit distance value — the number of insertions, deletions, or substitutions
 * required to transform one string into another.
 */
public record Distance(int value) {

    public Distance {
        if (value < 0) {
            throw new UnsupportedOperationException("TODO: implement validation");
        }
    }
}
