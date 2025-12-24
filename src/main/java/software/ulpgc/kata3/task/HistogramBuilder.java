package software.ulpgc.kata3.task;

import software.ulpgc.kata3.model.Movie;
import software.ulpgc.kata3.viewmodel.Histogram;

import java.util.List;
import java.util.function.Function;

public class HistogramBuilder {
    private final List<Movie> movies;
    public HistogramBuilder(List<Movie> movies) {
        this.movies = movies;
    }

    public Histogram build(Function<Movie, Integer> binarize) {
        Histogram histogram = new Histogram();
        for (Movie movie : movies) {
            int bin = binarize.apply(movie);
            histogram.put(bin);
        }
        return histogram;
    }
}
