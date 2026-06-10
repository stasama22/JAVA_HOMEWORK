package hw3;

import java.util.function.Function;

public sealed interface Result<T> permits Success, Failure {
    
    boolean isSuccess();

    boolean isFailure();

    <R> Result<R> map(Function<? super T, ? extends R> mapper);

    T getOrDefault(T defaultValue);

    Throwable getExceptionOrNull();
}