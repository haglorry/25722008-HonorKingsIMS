package service;

public interface Reportable<T> {
    String getReport(T item);
}
