package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ParcelableSparseArray extends SparseArray<Parcelable> implements Parcelable {
    public static final Parcelable.Creator<ParcelableSparseArray> CREATOR = null;

    static {
        CREATOR = new AnonymousClass1();
    }

    public ParcelableSparseArray() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r6, int r7) {
        int r3 = size();
        int[] r4 = new int[r3];
        Parcelable[] r5 = new Parcelable[r3];
        int r8 = 0;
    L3:
        if (r8 >= r3) goto L5;
        r4[r8] = keyAt(r8);
        r5[r8] = valueAt(r8);
        r8 = r8 + 1;
        goto L3
    L5:
        r6.writeInt(r3);
        r6.writeIntArray(r4);
        r6.writeParcelableArray(r5, r7);
    }

    public ParcelableSparseArray(@NonNull Parcel r5, @Nullable ClassLoader r6) {
        int r3 = r5.readInt();
        int[] r4 = new int[r3];
        r5.readIntArray(r4);
        Parcelable[] r7 = r5.readParcelableArray(r6);
        int r8 = 0;
    L3:
        if (r8 >= r3) goto L5;
        put(r4[r8], r7[r8]);
        r8 = r8 + 1;
        goto L3
    }
}
