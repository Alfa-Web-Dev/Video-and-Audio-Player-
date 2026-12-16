package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f14134c;

    public s2(int r3, int r4, boolean r5) {
        this.f14132a = r3;
        this.f14133b = r4;
        this.f14134c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof s2) == true) goto L8;
        return false;
    L8:
        s2 r6 = (s2) r5;
        if (this.f14132a == r6.f14132a) goto L12;
        return false;
    L12:
        if (this.f14133b == r6.f14133b) goto L15;
        return false;
    L15:
        if (this.f14134c == r6.f14134c) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int r3 = Integer.hashCode(this.f14132a) * 31;
        int r4 = b2.a(this.f14133b, r3, 31);
        boolean r5 = this.f14134c;
        ?? r6 = r5;
        if (r5 == false) goto L6;
        r6 = 1;
    L6:
        return r4 + r6;
    }

    public final String toString() {
        return "AdDimensions(width=" + this.f14132a + ", height=" + this.f14133b + ", isFluidHeight=" + this.f14134c + ")";
    }
}
