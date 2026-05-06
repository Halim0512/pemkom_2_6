package com.mycompany.absensi.dao;

import java.util.ArrayList;
import java.util.List;

public class DataAccessObject<T> {

    private final List<T> dataList = new ArrayList<>();

    public void add(T data) {
        dataList.add(data);
    }

    public List<T> getAll() {
        return dataList;
    }

    public void delete(T data) {
        dataList.remove(data);
    }

    public void update(int index, T data) {
        if (index >= 0 && index < dataList.size()) {
            dataList.set(index, data);
        }
    }
}