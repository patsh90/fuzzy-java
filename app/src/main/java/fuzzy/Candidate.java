package fuzzy;

/**
 * A candidate term pulled from the n-gram index with its overlap count.
 * Overlap count = number of query n-grams that match n-grams in this term.
 */
public record Candidate(String term, int overlapCount) implements Comparable<Candidate> {

    @Override
    public int compareTo(Candidate other) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
