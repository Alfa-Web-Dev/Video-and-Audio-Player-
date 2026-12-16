package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class be0 extends de0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final lp1 f1113b;

    public be0(String r3, lp1 r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "imageValue");
        super(0);
        this.f1112a = r3;
        this.f1113b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof be0) == true) goto L8;
        return false;
    L8:
        be0 r6 = (be0) r5;
        if (Intrinsics.c(this.f1112a, r6.f1112a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f1113b, r6.f1113b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f1112a.hashCode() * 31;
        return this.f1113b.hashCode() + r3;
    }

    public final String toString() {
        return "ImageCustomAsset(key=" + this.f1112a + ", imageValue=" + this.f1113b + ")";
    }
}
