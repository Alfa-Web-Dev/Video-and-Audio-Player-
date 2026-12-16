package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class DataBufferObserverSet implements DataBufferObserver, DataBufferObserver.Observable {
    private final HashSet zaa;

    public DataBufferObserverSet() {
        this.zaa = new HashSet();
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver.Observable
    public void addObserver(@NonNull DataBufferObserver r3) {
        this.zaa.add(r3);
    }

    public void clear() {
        this.zaa.clear();
    }

    public boolean hasObservers() {
        if (this.zaa.isEmpty() == true) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public void onDataChanged() {
        Iterator r3 = this.zaa.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((DataBufferObserver) r3.next()).onDataChanged();
        goto L4
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public void onDataRangeChanged(int r3, int r4) {
        Iterator r5 = this.zaa.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        ((DataBufferObserver) r5.next()).onDataRangeChanged(r3, r4);
        goto L4
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public void onDataRangeInserted(int r3, int r4) {
        Iterator r5 = this.zaa.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        ((DataBufferObserver) r5.next()).onDataRangeInserted(r3, r4);
        goto L4
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public void onDataRangeMoved(int r3, int r4, int r5) {
        Iterator r6 = this.zaa.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        ((DataBufferObserver) r6.next()).onDataRangeMoved(r3, r4, r5);
        goto L4
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public void onDataRangeRemoved(int r3, int r4) {
        Iterator r5 = this.zaa.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        ((DataBufferObserver) r5.next()).onDataRangeRemoved(r3, r4);
        goto L4
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver.Observable
    public void removeObserver(@NonNull DataBufferObserver r3) {
        this.zaa.remove(r3);
    }
}
