package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class Ya implements Parcelable {

    @NotNull
    public static final Xa CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Za f47740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f47743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f47744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f47745f;

    static {
        CREATOR = new Xa();
    }

    public Ya(Za r3, String r4, int r5, long r6) {
        Intrinsics.h(r3, "landingPageTelemetryMetaData");
        Intrinsics.h(r4, "urlType");
        this.f47740a = r3;
        this.f47741b = r4;
        this.f47742c = r5;
        this.f47743d = r6;
        this.f47744e = -1;
    }

    public static Ya a(Ya r6) {
        Za r3 = r6.f47740a;
        String r4 = r6.f47741b;
        int r5 = r6.f47742c;
        long r7 = r6.f47743d;
        Intrinsics.h(r3, "landingPageTelemetryMetaData");
        Intrinsics.h(r4, "urlType");
        return new Ya(r3, r4, r5, r7);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Ya) == true) goto L8;
        return false;
    L8:
        Ya r9 = (Ya) r8;
        if (Intrinsics.c(this.f47740a, r9.f47740a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f47741b, r9.f47741b) == true) goto L15;
        return false;
    L15:
        if (this.f47742c == r9.f47742c) goto L18;
        return false;
    L18:
        if (this.f47743d == r9.f47743d) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f47740a.hashCode() * 31;
        int r4 = (this.f47741b.hashCode() + r3) * 31;
        int r5 = AbstractC2917fi.a(this.f47742c, r4, 31);
        return Long.hashCode(this.f47743d) + r5;
    }

    public final String toString() {
        return "LandingPageTelemetryControlInfo(landingPageTelemetryMetaData=" + this.f47740a + ", urlType=" + this.f47741b + ", counter=" + this.f47742c + ", startTime=" + this.f47743d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        Intrinsics.h(r3, "parcel");
        r3.writeLong(this.f47740a.f47809a);
        r3.writeString(this.f47740a.f47810b);
        r3.writeString(this.f47740a.f47811c);
        r3.writeString(this.f47740a.f47812d);
        r3.writeString(this.f47740a.f47813e);
        r3.writeString(this.f47740a.f47814f);
        r3.writeString(this.f47740a.f47815g);
        r3.writeByte(this.f47740a.f47816h ? 1 : 0);
        r3.writeString(this.f47740a.f47817i);
        r3.writeString(this.f47741b);
        r3.writeInt(this.f47742c);
        r3.writeLong(this.f47743d);
        r3.writeInt(this.f47744e);
        r3.writeString(this.f47745f);
    }
}
