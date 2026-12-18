package com.mixplus.library.utils;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

public final class MapUtils {

    private MapUtils() {

    }

    public static <K, V, KT, VT> Map<KT ,VT> convert(
            Map<K, V> map,
            Function<K, KT> keyConverter,
            Function<V, VT> valueConverter
    ) {
        Map<KT, VT> result = new LinkedHashMap<>();

        map.forEach((key, value) -> {
            result.put(
                    keyConverter.apply(key),
                    valueConverter.apply(value)
            );
        });

        return result;
    }

    public static <K, V, KT> Map<KT, V> convertKeys(
            Map<K, V> map,
            Function<K, KT> converter
    ) {
        Map<KT, V> result = new LinkedHashMap<>();

        map.forEach((key, value) -> result.put(converter.apply(key), value));

        return result;
    }

    public static <K, V, VT> Map<K, VT> convertValues(
            Map<K, V> map,
            Function<V, VT> converter
    ) {
        Map<K, VT> result = new LinkedHashMap<>();

        map.forEach((key, value) -> result.put(key, converter.apply(value)));

        return result;
    }
}
