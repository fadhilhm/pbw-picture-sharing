package com.tubes.picturesharing;

import java.util.List;
import java.util.Optional;

public interface EntityRepository<T> {
    T save(T object);
    Optional<T> findById(int id);
    List<T> findAll();
    int update(T object);
    int deleteById(int id);
}
