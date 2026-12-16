package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ph, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1156Ph {
    public static final C1156Ph A01 = null;
    public final boolean A00;

    static {
        A01 = new C1156Ph(false);
    }

    public C1156Ph(boolean r3) {
        this.A00 = r3;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        if (this.A00 != ((C1156Ph) r5).A00) goto L13;
        return true;
    L13:
        return false;
    }

    public final int hashCode() {
        return !this.A00 ? 1 : 0;
    }
}
