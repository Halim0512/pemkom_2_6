package com.mycompany.absensi.dao;

import java.util.ArrayList;
import java.util.List;

public class DataAccessObject<T> {

    private final List<T> dataList = new ArrayList<>();

    // CREATE
    public void add(T data) {
        dataList.add(data);
    }

    // READ
    public List<T> getAll() {
        return dataList;
    }

    // DELETE
    public void delete(T data) {
        dataList.remove(data);
    }
    
//    UPDATE
    public void update(int index, T data) {
    if (index >= 0 && index < dataList.size()) {
        dataList.set(index, data);
    }
}
}