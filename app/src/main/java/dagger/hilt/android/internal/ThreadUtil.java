package dagger.hilt.android.internal;

import android.os.Looper;

/* JADX INFO: loaded from: classes6.dex */
public final class ThreadUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Thread f81546a;

    public static void a() {
        if (b() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Must be called on the Main thread.");
    }

    public static boolean b() {
        if (f81546a != null) goto L6;
        f81546a = Looper.getMainLooper().getThread();
    L6:
        if (Thread.currentThread() != f81546a) goto L9;
        return true;
    L9:
        return false;
    }
}
