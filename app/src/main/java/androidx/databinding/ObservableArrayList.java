package androidx.databinding;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class ObservableArrayList<T> extends ArrayList<T> implements ObservableList<T> {
    private transient ListChangeRegistry mListeners;

    public ObservableArrayList() {
        this.mListeners = new ListChangeRegistry();
    }

    private void notifyAdd(int r3, int r4) {
        ListChangeRegistry r5 = this.mListeners;
        if (r5 == null) goto L6;
        r5.notifyInserted(this, r3, r4);
        return;
    }

    private void notifyRemove(int r3, int r4) {
        ListChangeRegistry r5 = this.mListeners;
        if (r5 == null) goto L6;
        r5.notifyRemoved(this, r3, r4);
        return;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T r3) {
        super.add(r3);
        notifyAdd(size() - 1, 1);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends T> r3) {
        int r4 = size();
        boolean r5 = super.addAll(r3);
        if (r5 == false) goto L5;
        notifyAdd(r4, size() - r4);
    L5:
        return r5;
    }

    @Override // androidx.databinding.ObservableList
    public void addOnListChangedCallback(ObservableList.OnListChangedCallback r3) {
        if (this.mListeners != null) goto L5;
        this.mListeners = new ListChangeRegistry();
    L5:
        this.mListeners.add(r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int r3 = size();
        super.clear();
        if (r3 == 0) goto L6;
        notifyRemove(0, r3);
        return;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T remove(int r3) {
        T r4 = (T) super.remove(r3);
        notifyRemove(r3, 1);
        return r4;
    }

    @Override // androidx.databinding.ObservableList
    public void removeOnListChangedCallback(ObservableList.OnListChangedCallback r3) {
        ListChangeRegistry r4 = this.mListeners;
        if (r4 == null) goto L6;
        r4.remove(r3);
        return;
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    protected void removeRange(int r3, int r4) {
        super.removeRange(r3, r4);
        notifyRemove(r3, r4 - r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T set(int r3, T r4) {
        T r5 = (T) super.set(r3, r4);
        ListChangeRegistry r6 = this.mListeners;
        if (r6 == null) goto L5;
        r6.notifyChanged(this, r3, 1);
    L5:
        return r5;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int r3, T r4) {
        super.add(r3, r4);
        notifyAdd(r3, 1);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object r3) {
        int r4 = indexOf(r3);
        if (r4 < 0) goto L6;
        remove(r4);
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int r3, Collection<? extends T> r4) {
        boolean r5 = super.addAll(r3, r4);
        if (r5 == false) goto L5;
        notifyAdd(r3, r4.size());
    L5:
        return r5;
    }
}
