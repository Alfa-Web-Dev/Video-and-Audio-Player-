package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o21 extends m21 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f11343d;

    public o21(int r3, String r4) {
        super(jn1.f7980e, 0);
        this.f11342c = r3;
        this.f11343d = r4;
    }

    public final int d() {
        return this.f11342c;
    }

    public final String e() {
        return this.f11343d;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof o21) == true) goto L8;
        return false;
    L8:
        o21 r6 = (o21) r5;
        if (this.f11342c == r6.f11342c) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f11343d, r6.f11343d) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f11342c) * 31;
        String r4 = this.f11343d;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final String toString() {
        return "HttpError(responseCode=" + this.f11342c + ", responseMessage=" + this.f11343d + ")";
    }
}
