package hw3;

import java.util.HashSet;
import java.util.Set;

public class SetUtils {

    public static <T> Set<T> union(Set<T> s1, Set<T> s2) {
        Set<T> result = new HashSet<>(s1);
        result.addAll(s2);
        return result;
    }

    public static <T> Set<T> intersection(Set<T> s1, Set<T> s2) {
        Set<T> result = new HashSet<>(s1);
        result.retainAll(s2);
        return result;
    }

    public static <T> Set<T> difference(Set<T> s1, Set<T> s2) {
        Set<T> result = new HashSet<>(s1);
        result.removeAll(s2);
        return result;
    }

    public static <T> Set<T> symmetricDifference(Set<T> s1, Set<T> s2) {
        Set<T> union = union(s1, s2);
        Set<T> intersection = intersection(s1, s2);
        
        Set<T> result = new HashSet<>(union);
        result.removeAll(intersection);
        return result;
    }
}