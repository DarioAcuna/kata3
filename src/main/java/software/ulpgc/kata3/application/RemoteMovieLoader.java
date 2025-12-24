package software.ulpgc.kata3.application;

import software.ulpgc.kata3.io.MovieLoader;
import software.ulpgc.kata3.model.Movie;

import java.io.*;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.zip.GZIPInputStream;

public class RemoteMovieLoader implements MovieLoader {
    private final Function<String, Movie> deserializer;

    public RemoteMovieLoader(Function<String, Movie> deserializer) {
        this.deserializer = deserializer;
    }

    @Override
    public List<Movie> loadMovies() {
        try {
            return loadFrom(new URL("https://datasets.imdbws.com/title.basics.tsv.gz"));
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    private List<Movie> loadFrom(URL url) throws IOException {
        return loadFrom(url.openConnection());
    }

    private List<Movie> loadFrom(URLConnection urlConnection) throws IOException {
        try (InputStream inputStream = unzip(urlConnection.getInputStream())) {
            return loadFrom(inputStream);
        }
    }

    private List<Movie> loadFrom(InputStream inputStream) throws IOException {
        return loadFrom(toRead(inputStream));
    }

    private List<Movie> loadFrom(BufferedReader read) throws IOException {
        List<Movie> list = new ArrayList<>();
        read.readLine();
        while(true){
            String line = read.readLine();
            if(line == null) break;
            list.add(toMovie(line));
        }
        return list;
    }

    private Movie toMovie(String line) {
        return deserializer.apply(line);
    }

    private BufferedReader toRead(InputStream inputStream) {
        return new BufferedReader(new InputStreamReader(inputStream));
    }

    private InputStream unzip(InputStream inputStream) throws IOException {
        return new GZIPInputStream(new BufferedInputStream(inputStream));
    }
}
