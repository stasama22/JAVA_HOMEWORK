package hw3;

import java.util.concurrent.Callable;

public class ResultUtil {
    public static <T> Result<T> execute(Callable<T> action) {
        try {
            return new Success<>(action.call());
        } catch (Throwable e) {
            return new Failure<>(e);
        }
    }
}