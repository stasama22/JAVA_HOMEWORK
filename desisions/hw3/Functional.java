package hw3;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

public class Functional {

    public static <T, R> List<R> map(List<? extends T> list, Function<? super T, ? extends R> function) {
        List<R> result = new ArrayList<>(list.size());
        for (T element : list) {
            result.add(function.apply(element));
        }
        return result;
    }

    public static <T> T reduce(List<T> list, BiFunction<T, T, T> accumulator, T identity) {
        T result = identity;
        for (T element : list) {
            result = accumulator.apply(result, element);
        }
        return result;
    }
}