package com.google.android.material.stateful;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.collection.SimpleArrayMap;
import androidx.customview.view.AbsSavedState;

/* JADX INFO: loaded from: classes4.dex */
public class ExtendableSavedState extends AbsSavedState {
    public static final Parcelable.Creator<ExtendableSavedState> CREATOR = null;

    @NonNull
    public final SimpleArrayMap<String, Bundle> extendableStates;

    static {
        CREATOR = new AnonymousClass1();
    }

    /* synthetic */ ExtendableSavedState(Parcel r3, ClassLoader r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    @NonNull
    public String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.extendableStates + "}";
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r6, int r7) {
        super.writeToParcel(r6, r7);
        int r8 = this.extendableStates.size();
        r6.writeInt(r8);
        String[] r3 = new String[r8];
        Bundle[] r4 = new Bundle[r8];
        int r5 = 0;
    L3:
        if (r5 >= r8) goto L5;
        r3[r5] = this.extendableStates.keyAt(r5);
        r4[r5] = this.extendableStates.valueAt(r5);
        r5 = r5 + 1;
        goto L3
    L5:
        r6.writeStringArray(r3);
        r6.writeTypedArray(r4, 0);
    }

    public ExtendableSavedState(Parcelable r3) {
        super(r3);
        this.extendableStates = new SimpleArrayMap();
    }

    private ExtendableSavedState(@NonNull Parcel r6, ClassLoader r7) {
        super(r6, r7);
        int r8 = r6.readInt();
        String[] r3 = new String[r8];
        r6.readStringArray(r3);
        Bundle[] r4 = new Bundle[r8];
        r6.readTypedArray(r4, Bundle.CREATOR);
        this.extendableStates = new SimpleArrayMap(r8);
        int r9 = 0;
    L3:
        if (r9 >= r8) goto L5;
        this.extendableStates.put(r3[r9], r4[r9]);
        r9 = r9 + 1;
        goto L3
    }
}
