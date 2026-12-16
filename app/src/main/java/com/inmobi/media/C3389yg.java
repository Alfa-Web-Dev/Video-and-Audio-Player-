package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.yg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3389yg extends Tn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49703a;

    public C3389yg(int r3) {
        this.f49703a = r3;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof C3389yg) == true) goto L9;
        return false;
    L9:
        if (this.f49703a == ((C3389yg) r4).f49703a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f49703a);
    }

    public final String toString() {
        return "PollingVisibilityTrackerConfig(pollingIntervalInMillis=" + this.f49703a + ")";
    }
}
