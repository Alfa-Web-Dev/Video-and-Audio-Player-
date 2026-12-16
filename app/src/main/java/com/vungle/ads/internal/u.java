package com.vungle.ads.internal;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f81321a = null;

    static {
        f81321a = new int[]{1, 2, 3};
    }

    public static /* synthetic */ int a(int r3) {
        if (r3 == 0) goto L6;
        return r3 - 1;
    L6:
        throw null;
    }

    public static /* synthetic */ int[] b(int r3) {
        int[] r4 = new int[r3];
        System.arraycopy(f81321a, 0, r4, 0, r3);
        return r4;
    }
}
