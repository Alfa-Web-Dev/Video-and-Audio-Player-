package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class uu0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16305c;

    public uu0(String r3, String r4, String r5) {
        Intrinsics.h(r5, "firebaseAdEventId");
        this.f16303a = r3;
        this.f16304b = r4;
        this.f16305c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof uu0) == true) goto L8;
        return false;
    L8:
        uu0 r6 = (uu0) r5;
        if (Intrinsics.c(this.f16303a, r6.f16303a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f16304b, r6.f16304b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f16305c, r6.f16305c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f16303a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f16304b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return this.f16305c.hashCode() + ((r6 + r4) * 31);
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "FirebaseAnalyticsIds(firebaseAppId=" + this.f16303a + ", firebaseAppInstanceId=" + this.f16304b + ", firebaseAdEventId=" + this.f16305c + ")";
    }
}
