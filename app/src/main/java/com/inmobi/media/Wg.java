package com.inmobi.media;

/* JADX INFO: loaded from: classes5.dex */
public final class Wg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47658b;

    public Wg() {
        this.f47657a = 0;
        this.f47658b = 0;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Wg) == true) goto L8;
        return false;
    L8:
        Wg r6 = (Wg) r5;
        if (this.f47657a == r6.f47657a) goto L12;
        return false;
    L12:
        if (this.f47658b == r6.f47658b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f47657a) * 31;
        return Integer.hashCode(this.f47658b) + r3;
    }

    public final String toString() {
        return "PurchaseData(noOfInAppPurchases=" + this.f47657a + ", noOfSubscriptions=" + this.f47658b + ")";
    }
}
