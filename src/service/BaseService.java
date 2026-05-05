package service;

import listener.ServiceChangeListener;

import java.util.ArrayList;
import java.util.List;

public abstract class BaseService<T extends HasId> {

    protected List<T> items = new ArrayList<>();
    protected int nextId = 1;
    private List<ServiceChangeListener> listeners = new ArrayList<>();

    protected abstract void setId(T item, int id);

    protected abstract int getId(T item);

    protected abstract void updateItem(T existing, T updated);

    public void add(T item) {
        setId(item, nextId++);
        items.add(item);
        notifyListeners();
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public T findById(int id) {
        return items.stream()
                .filter(item -> getId(item) == id)
                .findFirst()
                .orElse(null);
    }

    public boolean delete(int id) {
        boolean removed = items.removeIf(item -> getId(item) == id);
        if (removed) {
            notifyListeners();
        }
        return removed;
    }

    public void update(T updated) {
        T existing = findById(getId(updated));
        if (existing != null) {
            updateItem(existing, updated);
            notifyListeners();
        }
    }

    public void setItems(List<T> items) {
        this.items = new ArrayList<>(items);
        this.nextId = items.stream()
                .mapToInt(this::getId)
                .max()
                .orElse(0) + 1;
        notifyListeners();
    }

    public void addListener(ServiceChangeListener listener) {
        listeners.add(listener);
    }

    protected void notifyListeners() {
        for (ServiceChangeListener listener : listeners) {
            listener.dataChanged();
        }
    }
}