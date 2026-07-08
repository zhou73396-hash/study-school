package com.studyschool.common;

import java.util.List;

public class PageResult<T> {
    private List<T> list;
    private int total;

    public PageResult(List<T> list, int total){
        this.list = list;
        this.total = total;
    }

    public List<T> getList() {
        return list;
    }

    public int getTotal() {
        return total;
    }
}
