package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class qd2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f12994d;

    public qd2(int r3, int r4, boolean r5, double r6) {
        this.f12991a = r3;
        this.f12992b = r4;
        this.f12993c = r5;
        this.f12994d = r6;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof qd2) == true) goto L8;
        return false;
    L8:
        qd2 r9 = (qd2) r8;
        if (this.f12991a == r9.f12991a) goto L12;
        return false;
    L12:
        if (this.f12992b == r9.f12992b) goto L15;
        return false;
    L15:
        if (this.f12993c == r9.f12993c) goto L18;
        return false;
    L18:
        if (Double.compare(this.f12994d, r9.f12994d) == 0) goto L20;
        return false;
    L20:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int r3 = Integer.hashCode(this.f12991a) * 31;
        int r4 = b2.a(this.f12992b, r3, 31);
        boolean r5 = this.f12993c;
        ?? r6 = r5;
        if (r5 == false) goto L5;
        r6 = 1;
    L5:
        int r7 = Double.hashCode(this.f12994d);
        return r7 + ((r4 + r6) * 31);
    }

    public final String toString() {
        return "NetworkPingStrategy(maxAttempts=" + this.f12991a + ", initialBackoffMs=" + this.f12992b + ", bufferAfterMaxAttempts=" + this.f12993c + ", backoffMultiplier=" + this.f12994d + ")";
    }
}
