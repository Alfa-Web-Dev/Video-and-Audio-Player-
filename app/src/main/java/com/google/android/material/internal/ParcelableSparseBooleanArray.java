package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ParcelableSparseBooleanArray extends SparseBooleanArray implements Parcelable {
    public static final Parcelable.Creator<ParcelableSparseBooleanArray> CREATOR = null;

    static {
        CREATOR = new AnonymousClass1();
    }

    public ParcelableSparseBooleanArray() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int[] r6 = new int[size()];
        boolean[] r3 = new boolean[size()];
        int r7 = 0;
    L4:
        if (r7 >= size()) goto L6;
        r6[r7] = keyAt(r7);
        r3[r7] = valueAt(r7);
        r7 = r7 + 1;
        goto L4
    L6:
        r4.writeInt(size());
        r4.writeIntArray(r6);
        r4.writeBooleanArray(r3);
    }

    public ParcelableSparseBooleanArray(int r3) {
        super(r3);
    }

    public ParcelableSparseBooleanArray(@NonNull SparseBooleanArray r4) {
        super(r4.size());
        int r3 = 0;
    L4:
        if (r3 >= r4.size()) goto L6;
        put(r4.keyAt(r3), r4.valueAt(r3));
        r3 = r3 + 1;
        goto L4
    }
}
