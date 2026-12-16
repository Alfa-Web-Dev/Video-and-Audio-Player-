package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class jz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8225c;

    public jz(int r3, int r4, int r5) {
        this.f8223a = r3;
        this.f8224b = r4;
        this.f8225c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof jz) == true) goto L8;
        return false;
    L8:
        jz r6 = (jz) r5;
        if (this.f8223a == r6.f8223a) goto L12;
        return false;
    L12:
        if (this.f8224b == r6.f8224b) goto L15;
        return false;
    L15:
        if (this.f8225c == r6.f8225c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f8223a) * 31;
        int r4 = b2.a(0, b2.a(this.f8224b, r3, 31), 31);
        int r5 = b2.a(this.f8225c, r4, 31);
        return Integer.hashCode(50) + r5;
    }

    public final String toString() {
        return "CloseButtonConfig(paddingLeft=" + this.f8223a + ", paddingRight=" + this.f8224b + ", paddingTop=0, paddingBottom=" + this.f8225c + ", size=50)";
    }
}
