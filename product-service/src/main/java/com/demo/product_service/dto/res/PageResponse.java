package com.demo.product_service.dto.res;

public class PageResponse<T>{
    private T data;

    private long totalRecords;
    private int totalPages;

    private int current;
    private int size;

    public PageResponse() {
    }

    public PageResponse(T data, long totalRecords, int totalPages, int current, int size) {
        this.data = data;
        this.totalRecords = totalRecords;
        this.totalPages = totalPages;
        this.current = current;
        this.size = size;
    }

    public PageResponse(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public long getTotalRecords() {
        return totalRecords;
    }

    public void setTotalRecords(long totalRecords) {
        this.totalRecords = totalRecords;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public int getCurrent() {
        return current;
    }

    public void setCurrent(int current) {
        this.current = current;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
