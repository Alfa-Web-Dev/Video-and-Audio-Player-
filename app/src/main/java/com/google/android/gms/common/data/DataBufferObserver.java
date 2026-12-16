package com.google.android.gms.common.data;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public interface DataBufferObserver {

    public interface Observable {
        void addObserver(@NonNull DataBufferObserver r3);

        void removeObserver(@NonNull DataBufferObserver r3);
    }

    void onDataChanged();

    void onDataRangeChanged(int r3, int r4);

    void onDataRangeInserted(int r3, int r4);

    void onDataRangeMoved(int r3, int r4, int r5);

    void onDataRangeRemoved(int r3, int r4);
}
