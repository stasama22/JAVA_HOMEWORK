package hw3;

import java.util.function.Function;

public record Success<T>(T value) implements Result<T> {
    @Override
    public boolean isSuccess() { return true; }

    @Override
    public boolean isFailure() { return false; }

    @Override
    public <R> Result<R> map(Function<? super T, ? extends R> mapper) {
        return new Success<>(mapper.apply(value));
    }

    @Override
    public T getOrDefault(T defaultValue) { return value; }

    @Override
    public Throwable getExceptionOrNull() { return null; }
}