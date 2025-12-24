package software.ulpgc.kata3.viewmodel;

import software.ulpgc.kata3.model.Movie;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Histogram implements Iterable<Integer>{

    private final Map<Integer, Integer> map;

    public Histogram() {
        map = new HashMap<>();
    }

    public void put(int bin){
        map.put(bin, count(bin) + 1);
    }

    public int count(int bin) {
        return map.getOrDefault(bin, 0);
    }

    @Override
    public Iterator<Integer> iterator() {
        return map.keySet().iterator();
    }

    public int size() {
        return map.size();
    }

}
