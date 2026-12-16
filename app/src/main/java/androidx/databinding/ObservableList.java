package androidx.databinding;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface ObservableList<T> extends List<T> {

    public static abstract class OnListChangedCallback<T extends ObservableList> {
        public OnListChangedCallback() {
        }

        public abstract void onChanged(T r3);

        public abstract void onItemRangeChanged(T r3, int r4, int r5);

        public abstract void onItemRangeInserted(T r3, int r4, int r5);

        public abstract void onItemRangeMoved(T r3, int r4, int r5, int r6);

        public abstract void onItemRangeRemoved(T r3, int r4, int r5);
    }

    void addOnListChangedCallback(OnListChangedCallback<? extends ObservableList<T>> r3);

    void removeOnListChangedCallback(OnListChangedCallback<? extends ObservableList<T>> r3);
}
