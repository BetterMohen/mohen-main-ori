package org.mozilla.gecko;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class MultiMap<K, T> {
    private final List<T> mEmptyList;
    private HashMap<K, List<T>> mMap;

    public MultiMap(int i) {
        this.mEmptyList = Collections.unmodifiableList(new ArrayList());
        this.mMap = new HashMap<>(i);
    }

    public MultiMap() {
        this.mEmptyList = Collections.unmodifiableList(new ArrayList());
        this.mMap = new HashMap<>();
    }

    private void ensure(K k) {
        if (this.mMap.containsKey(k)) {
            return;
        }
        this.mMap.put(k, new ArrayList());
    }

    public Map<K, List<T>> asMap() {
        return this.mMap;
    }

    public int size() {
        return this.mMap.size();
    }

    public boolean isEmpty() {
        return this.mMap.isEmpty();
    }

    public boolean containsKey(K k) {
        return this.mMap.containsKey(k);
    }

    public boolean containsEntry(K k, T t) {
        if (this.mMap.containsKey(k)) {
            return this.mMap.get(k).contains(t);
        }
        return false;
    }

    public List<T> get(K k) {
        if (!this.mMap.containsKey(k)) {
            return this.mEmptyList;
        }
        return this.mMap.get(k);
    }

    public void add(K k, T t) {
        ensure(k);
        this.mMap.get(k).add(t);
    }

    public List<T> addAll(K k, List<T> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ensure(k);
        List<T> list2 = this.mMap.get(k);
        list2.addAll(list);
        return list2;
    }

    public List<T> remove(K k) {
        return this.mMap.remove(k);
    }

    public boolean remove(K k, T t) {
        if (!this.mMap.containsKey(k)) {
            return false;
        }
        List<T> list = this.mMap.get(k);
        boolean zRemove = list.remove(t);
        if (list.isEmpty()) {
            this.mMap.remove(k);
        }
        return zRemove;
    }

    public void clear() {
        this.mMap.clear();
    }

    public Set<K> keySet() {
        return this.mMap.keySet();
    }
}
