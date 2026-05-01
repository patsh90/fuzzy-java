package fuzzy;

import java.util.Map;
import java.util.Set;

/**
 * An immutable inverted index mapping each Ngram to the set of corpus terms
 * that contain it. Useful for candidate retrieval: given a query's n-grams,
 * look up which terms share those n-grams.
 */
public record NgramIndex(Map<Ngram, Set<String>> index) {

    public Set<String> termsFor(Ngram ngram) {
        return index.getOrDefault(ngram, Set.of());
    }
}
