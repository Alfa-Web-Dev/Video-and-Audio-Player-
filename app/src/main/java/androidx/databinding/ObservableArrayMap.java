package androidx.databinding;

import androidx.collection.ArrayMap;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ObservableArrayMap<K, V> extends ArrayMap<K, V> implements ObservableMap<K, V> {
    private transient MapChangeRegistry mListeners;

    public ObservableArrayMap() {
    }

    private void notifyChange(Object r3) {
        MapChangeRegistry r4 = this.mListeners;
        if (r4 == null) goto L6;
        r4.notifyCallbacks(this, 0, r3);
        return;
    }

    @Override // androidx.databinding.ObservableMap
    public void addOnMapChangedCallback(ObservableMap.OnMapChangedCallback<? extends ObservableMap<K, V>, K, V> r3) {
        if (this.mListeners != null) goto L5;
        this.mListeners = new MapChangeRegistry();
    L5:
        this.mListeners.add(r3);
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public void clear() {
        if (isEmpty() == true) goto L6;
        super.clear();
        notifyChange(null);
        return;
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public V put(K r3, V r4) {
        super.put(r3, r4);
        notifyChange(r3);
        return r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.ArrayMap
    public boolean removeAll(Collection<?> r3) {
        Iterator<?> r4 = r3.iterator();
        boolean r5 = false;
    L4:
        if (r4.hasNext() == false) goto L8;
        int r6 = indexOfKey(r4.next());
        if (r6 < 0) goto L4;
        removeAt(r6);
        r5 = true;
        goto L4
    L8:
        return r5;
    }

    @Override // androidx.collection.SimpleArrayMap
    public V removeAt(int r3) {
        K r4 = keyAt(r3);
        V r5 = (V) super.removeAt(r3);
        if (r5 == null) goto L5;
        notifyChange(r4);
    L5:
        return r5;
    }

    @Override // androidx.databinding.ObservableMap
    public void removeOnMapChangedCallback(ObservableMap.OnMapChangedCallback<? extends ObservableMap<K, V>, K, V> r3) {
        MapChangeRegistry r4 = this.mListeners;
        if (r4 == null) goto L6;
        r4.remove(r3);
        return;
    }

    @Override // androidx.collection.ArrayMap
    public boolean retainAll(Collection<?> r5) {
        int r3 = size() - 1;
        boolean r4 = false;
    L3:
        if (r3 < 0) goto L8;
        if (r5.contains(keyAt(r3)) == true) goto L7;
        removeAt(r3);
        r4 = true;
    L7:
        r3 = r3 - 1;
        goto L3
    L8:
        return r4;
    }

    @Override // androidx.collection.SimpleArrayMap
    public V setValueAt(int r3, V r4) {
        K r5 = keyAt(r3);
        V r6 = (V) super.setValueAt(r3, r4);
        notifyChange(r5);
        return r6;
    }
}
