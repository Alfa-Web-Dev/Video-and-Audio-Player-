package androidx.recyclerview.widget;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class AdapterListUpdateCallback implements ListUpdateCallback {

    @NonNull
    private final RecyclerView.Adapter mAdapter;

    public AdapterListUpdateCallback(@NonNull RecyclerView.Adapter r3) {
        this.mAdapter = r3;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onChanged(int r3, int r4, Object r5) {
        this.mAdapter.notifyItemRangeChanged(r3, r4, r5);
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
}
