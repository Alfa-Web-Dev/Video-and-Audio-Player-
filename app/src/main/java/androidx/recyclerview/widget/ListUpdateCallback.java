package androidx.recyclerview.widget;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface ListUpdateCallback {
    void onChanged(int r3, int r4, @Nullable Object r5);

    void onInserted(int r3, int r4);

    void onMoved(int r3, int r4);

    void onRemoved(int r3, int r4);
}
