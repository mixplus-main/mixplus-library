package com.mixplus.library.storage;

public interface TypeDataContainer<T> {

    T get(String path);

    void set(String path, T data);
}