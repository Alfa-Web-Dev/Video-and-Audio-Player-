package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class DataBufferIterator<T> implements Iterator<T> {

    @NonNull
    protected final DataBuffer zaa;
    protected int zab;

    public DataBufferIterator(@NonNull DataBuffer r3) {
        this.zaa = (DataBuffer) Preconditions.checkNotNull(r3);
        this.zab = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zab >= (this.zaa.getCount() - 1)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    @NonNull
    public Object next() {
        if (hasNext() == false) goto L6;
        DataBuffer r3 = this.zaa;
        int r4 = this.zab + 1;
        this.zab = r4;
        return r3.get(r4);
    L6:
        int r5 = this.zab;
        StringBuilder r6 = new StringBuilder(String.valueOf(r5).length() + 35);
        r6.append("Cannot advance the iterator beyond ");
        r6.append(r5);
        throw new NoSuchElementException(r6.toString());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
