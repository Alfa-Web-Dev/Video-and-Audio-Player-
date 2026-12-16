package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14180b;

    public s41(String r3, String r4) {
        this.f14179a = r3;
        this.f14180b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof s41) == true) goto L8;
        return false;
    L8:
        s41 r6 = (s41) r5;
        if (Intrinsics.c(this.f14179a, r6.f14179a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f14180b, r6.f14180b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f14179a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f14180b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "SystemDefaultLocale(language=" + this.f14179a + ", country=" + this.f14180b + ")";
    }
}
