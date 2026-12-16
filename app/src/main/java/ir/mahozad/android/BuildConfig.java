package ir.mahozad.android;

import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
public final class BuildConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f85309a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85310b;

    static {
        boolean[] r3 = a();
        f85309a = true;
        r3[1] = true;
    }

    private static /* synthetic */ boolean[] a() {
        boolean[] r3 = f85310b;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(7030691190330780187L, "ir/mahozad/android/BuildConfig", 2);
        f85310b = r4;
        return r4;
    L6:
        return r3;
    }
}
