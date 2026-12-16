package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ce0 extends de0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1939b;

    public ce0(String r3, String r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "stringValue");
        super(0);
        this.f1938a = r3;
        this.f1939b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ce0) == true) goto L8;
        return false;
    L8:
        ce0 r6 = (ce0) r5;
        if (Intrinsics.c(this.f1938a, r6.f1938a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f1939b, r6.f1939b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f1938a.hashCode() * 31;
        return this.f1939b.hashCode() + r3;
    }

    public final String toString() {
        return "StringCustomAsset(key=" + this.f1938a + ", stringValue=" + this.f1939b + ")";
    }
}
