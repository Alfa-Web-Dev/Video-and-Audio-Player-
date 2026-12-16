package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SortedListAdapterCallback<T2> extends SortedList.Callback<T2> {
    final RecyclerView.Adapter mAdapter;

    public SortedListAdapterCallback(RecyclerView.Adapter r3) {
        this.mAdapter = r3;
    }

    @Override // androidx.recyclerview.widget.SortedList.Callback
    public void onChanged(int r3, int r4) {
        this.mAdapter.notifyItemRangeChanged(r3, r4);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onInserted(int r3, int r4) {
        this.mAdapter.notifyItemRangeInserted(r3, r4);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onMoved(int r3, int r4) {
        this.mAdapter.notifyItemMoved(r3, r4);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onRemoved(int r3, int r4) {
        this.mAdapter.notifyItemRangeRemoved(r3, r4);
    }

    @Override // androidx.recyclerview.widget.SortedList.Callback, androidx.recyclerview.widget.ListUpdateCallback
    public void onChanged(int r3, int r4, Object r5) {
        this.mAdapter.notifyItemRangeChanged(r3, r4, r5);
    }
}
