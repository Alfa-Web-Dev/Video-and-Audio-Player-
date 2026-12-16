package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n21 extends m21 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f10591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jn1 f10592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f10593e;

    public n21(Throwable r3, jn1 r4, String r5) {
        Intrinsics.h(r3, "exception");
        Intrinsics.h(r4, "internalErrorCode");
        super(r4, 0);
        this.f10591c = r3;
        this.f10592d = r4;
        this.f10593e = r5;
    }

    @Override // ads_mobile_sdk.m21
    public final jn1 a() {
        return this.f10592d;
    }

    @Override // ads_mobile_sdk.m21
    public final Throwable b() {
        return this.f10591c;
    }

    public final Throwable d() {
        return this.f10591c;
    }

    public final String e() {
        return this.f10593e;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof n21) == true) goto L8;
        return false;
    L8:
        n21 r6 = (n21) r5;
        if (Intrinsics.c(this.f10591c, r6.f10591c) == true) goto L12;
        return false;
    L12:
        if (this.f10592d == r6.f10592d) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f10593e, r6.f10593e) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f10591c.hashCode() * 31;
        int r4 = (this.f10592d.hashCode() + r3) * 31;
        String r5 = this.f10593e;
        if (r5 != null) goto L5;
        int r6 = 0;
    L7:
        return r4 + r6;
    L5:
        r6 = r5.hashCode();
        goto L7
    }

    public final String toString() {
        return "ExceptionError(exception=" + this.f10591c + ", internalErrorCode=" + this.f10592d + ", message=" + this.f10593e + ")";
    }

    public /* synthetic */ n21(Throwable r3, jn1 r4, String r5, int r6) {
        if ((r6 & 2) == 0) goto L6;
        r4 = jn1.f7976a;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = null;
    L8:
        this(r3, r4, r5);
    }
}
