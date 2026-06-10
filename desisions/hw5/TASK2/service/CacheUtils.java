package hw5.TASK2.service;

import java.lang.reflect.Proxy;

public class CacheUtils {

    @SuppressWarnings("unchecked")
    public static <T> T getCacheProxy(Class<T> interfaceClass, T target) {
        return (T) Proxy.newProxyInstance(
                interfaceClass.getClassLoader(),
                new Class<?>[]{interfaceClass},
                new CacheableInvocationHandler(target)
        );
    }
}