package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Xa implements Parcelable.Creator {
    public Xa() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r15) {
        Intrinsics.h(r15, "parcel");
        Intrinsics.h(r15, "parcel");
        long r3 = r15.readLong();
        String r4 = r15.readString();
        if (r4 != null) goto L5;
        String r5 = "";
    L6:
        String r6 = r15.readString();
        if (r6 != null) goto L9;
        String r7 = "";
    L10:
        String r8 = r15.readString();
        if (r8 != null) goto L13;
        String r9 = "";
    L14:
        String r10 = r15.readString();
        if (r10 != null) goto L17;
        String r11 = "";
    L18:
        String r12 = r15.readString();
        if (r12 != null) goto L21;
        String r13 = "";
    L22:
        String r14 = r15.readString();
        if (r14 != null) goto L25;
        String r16 = "";
    L27:
        if (r15.readByte() == 0) goto L30;
        boolean r17 = true;
    L29:
        boolean r18 = r17;
        String r19 = r15.readString();
        if (r19 != null) goto L34;
        String r110 = "";
    L35:
        Za r20 = new Za(r3, r5, r7, r9, r11, r13, r16, r18, r110);
        String r21 = r15.readString();
        if (r21 != null) goto L38;
        String r22 = "";
    L39:
        Ya r23 = new Ya(r20, r22, r15.readInt(), r15.readLong());
        r23.f47744e = r15.readInt();
        r23.f47745f = r15.readString();
        return r23;
    L38:
        r22 = r21;
        goto L39
    L34:
        r110 = r19;
        goto L35
    L30:
        r17 = false;
        goto L29
    L25:
        r16 = r14;
        goto L27
    L21:
        r13 = r12;
        goto L22
    L17:
        r11 = r10;
        goto L18
    L13:
        r9 = r8;
        goto L14
    L9:
        r7 = r6;
        goto L10
    L5:
        r5 = r4;
        goto L6
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int r3) {
        return new Ya[r3];
    }
}
