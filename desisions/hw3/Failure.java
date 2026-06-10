package hw3;

import java.util.function.Function;

public record Failure<T>(Throwable exception) implements Result<T> {
    @Override
    public boolean isSuccess() { return false; }

    @Override
    public boolean isFailure() { return true; }

    @Override
    @SuppressWarnings("unchecked")
    public <R> Result<R> map(Function<? super T, ? extends R> mapper) {
        return (Result<R>) this;
    }

    @Override
    public T getOrDefault(T defaultValue) { return defaultValue; }

    @Override
    public Throwable getExceptionOrNull() { return exception; }
}