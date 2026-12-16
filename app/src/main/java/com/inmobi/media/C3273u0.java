package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3273u0 implements Parcelable.Creator {
    public C3273u0() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r3) {
        Intrinsics.h(r3, "source");
        return new C3298v0(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int r3) {
        return new C3298v0[r3];
    }
}
