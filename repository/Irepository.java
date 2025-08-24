package com.turkcell.odev.repository;

import java.util.List;

public interface Irepository<T>
{
    T findById(int id);
    List<T> findAll();
    void save(T t);
    void delete(T t);
}
