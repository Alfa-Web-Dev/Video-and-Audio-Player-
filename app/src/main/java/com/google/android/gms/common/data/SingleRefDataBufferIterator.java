package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class SingleRefDataBufferIterator<T> extends DataBufferIterator<T> {
    private Object zac;

    public SingleRefDataBufferIterator(@NonNull DataBuffer r3) {
        super(r3);
    }

    @Override // com.google.android.gms.common.data.DataBufferIterator, java.util.Iterator
    @NonNull
    public final Object next() {
        if (hasNext() == false) goto L14;
        int r3 = this.zab + 1;
        this.zab = r3;
        if (r3 != 0) goto L11;
        Object r4 = Preconditions.checkNotNull(this.zaa.get(0));
        this.zac = r4;
        if ((r4 instanceof DataBufferRef) == true) goto L13;
        String r5 = String.valueOf(r4.getClass());
        StringBuilder r6 = new StringBuilder(r5.length() + 44);
        r6.append("DataBuffer reference of type ");
        r6.append(r5);
        r6.append(" is not movable");
        throw new IllegalStateException(r6.toString());
    L13:
        return this.zac;
    L11:
        ((DataBufferRef) Preconditions.checkNotNull(this.zac)).zaa(this.zab);
        goto L13
    L14:
        int r7 = this.zab;
        StringBuilder r8 = new StringBuilder(String.valueOf(r7).length() + 35);
        r8.append("Cannot advance the iterator beyond ");
        r8.append(r7);
        throw new NoSuchElementException(r8.toString());
    }
}
