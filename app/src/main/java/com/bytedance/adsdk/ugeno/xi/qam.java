package com.bytedance.adsdk.ugeno.xi;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qam implements Parcelable {
    public static final Parcelable.Creator<qam> CREATOR = null;
    public static final qam qam = null;
    private final Parcelable nf;

    static {
        qam = new AnonymousClass1();
        CREATOR = new AnonymousClass2();
    }

    /* synthetic */ qam(AnonymousClass1 r3) {
        this();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Parcelable qam() {
        return this.nf;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeParcelable(this.nf, r4);
    }

    private qam() {
        this.nf = null;
    }

    protected qam(Parcelable r3) {
        if (r3 == null) goto L11;
        if (r3 != qam) goto L8;
        r3 = null;
    L8:
        this.nf = r3;
        return;
    L11:
        throw new IllegalArgumentException("superState must not be null");
    }

    protected qam(Parcel r3, ClassLoader r4) {
        Parcelable r5 = r3.readParcelable(r4);
        if (r5 != null) goto L6;
        r5 = qam;
    L6:
        this.nf = r5;
    }
}
