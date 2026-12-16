package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class md3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10216d;

    public md3(int r3, int r4, int r5, int r6) {
        this.f10213a = r3;
        this.f10214b = r4;
        this.f10215c = r5;
        this.f10216d = r6;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof md3) == true) goto L8;
        return false;
    L8:
        md3 r6 = (md3) r5;
        if (this.f10213a == r6.f10213a) goto L12;
        return false;
    L12:
        if (this.f10214b == r6.f10214b) goto L15;
        return false;
    L15:
        if (this.f10215c == r6.f10215c) goto L18;
        return false;
    L18:
        if (this.f10216d == r6.f10216d) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f10213a) * 31;
        int r4 = b2.a(this.f10214b, r3, 31);
        int r5 = b2.a(this.f10215c, r4, 31);
        return Integer.hashCode(this.f10216d) + r5;
    }

    public final String toString() {
        return "RoundedCornerRadii(topLeft=" + this.f10213a + ", topRight=" + this.f10214b + ", bottomRight=" + this.f10215c + ", bottomLeft=" + this.f10216d + ")";
    }
}
