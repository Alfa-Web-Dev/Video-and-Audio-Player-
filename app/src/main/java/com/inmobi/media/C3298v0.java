package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.inmobi.media.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3298v0 implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<C3298v0> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f49412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f49414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f49415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f49416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f49417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f49418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f49419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f49420i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f49421j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f49422k;

    static {
        CREATOR = new C3273u0();
    }

    public C3298v0(long r3, String r4, String r5, String r6) {
        this.f49419h = "";
        this.f49420i = "activity";
        this.f49412a = r3;
        this.f49416e = r5;
        this.f49413b = r4;
        this.f49417f = r6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C3298v0) == true) goto L8;
        return false;
    L8:
        C3298v0 r9 = (C3298v0) r8;
        if (this.f49412a == r9.f49412a) goto L11;
    L17:
        return false;
    L11:
        if (Intrinsics.c(this.f49420i, r9.f49420i) == false) goto L17;
        if (Intrinsics.c(this.f49413b, r9.f49413b) == false) goto L17;
        if (Intrinsics.c(this.f49416e, r9.f49416e) == false) goto L17;
        return true;
    }

    public final int hashCode() {
        long r3 = this.f49412a;
        int r4 = ((int) (r3 ^ (r3 >>> 32))) * 31;
        String r5 = this.f49416e;
        if (r5 == null) goto L5;
        int r6 = r5.hashCode();
    L6:
        int r7 = (r4 + r6) * 30;
        return this.f49420i.hashCode() + r7;
    L5:
        r6 = 0;
        goto L6
    }

    public final String toString() {
        return String.valueOf(this.f49412a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        Intrinsics.h(r3, "dest");
        r3.writeLong(this.f49412a);
        r3.writeString(this.f49420i);
        r3.writeString(this.f49416e);
    }

    public C3298v0(Parcel r4) {
        this.f49419h = "";
        String r3 = "activity";
        this.f49420i = "activity";
        this.f49412a = r4.readLong();
        String r5 = r4.readString();
        if (r5 != null) goto L6;
    L11:
        this.f49420i = r3;
        this.f49416e = r4.readString();
        return;
    L6:
        if (Intrinsics.c(r5, "activity") == true) goto L11;
        if (Intrinsics.c(r5, "others") == false) goto L11;
        r3 = "others";
        goto L11
    }
}
