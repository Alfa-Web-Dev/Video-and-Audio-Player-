package com.bykv.vk.openvk.preload.geckox.utils;

import android.os.Process;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class FileLock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, Integer> f25831a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f25833c;

    static {
        f25831a = new HashMap();
        System.loadLibrary("file_lock_pgl");
    }

    private FileLock(String r3, int r4) {
        this.f25833c = r3;
        this.f25832b = r4;
    }

    public static FileLock a(String r4) {
        int r3 = d(r4);     // Catch: Exception -> L5
        nLockFile(r3);     // Catch: Exception -> L5
        return new FileLock(r4, r3);
    L5:
        e = move-exception;
        throw new RuntimeException("lock failed, file:" + r4 + ", pid:" + Process.myPid() + " caused by:" + e.getMessage());
    }

    public static FileLock b(String r4) {
        int r3 = d(r4);     // Catch: Exception -> L8
        if (nTryLock(r3) == true) goto L7;
        return null;
    L7:
        return new FileLock(r4, r3);
    L8:
        e = move-exception;
        throw new RuntimeException("try lock failed, file:" + r4 + " caused by:" + e.getMessage());
    }

    public static FileLock c(String r4) throws Exception {
        int r3 = d(r4);     // Catch: Exception -> L8
        if (nTryLock(r3) == true) goto L7;
        new FileLock(r4, r3).b();
        return null;
    L7:
        return new FileLock(r4, r3);
    L8:
        e = move-exception;
        throw new RuntimeException("try lock failed, file:" + r4 + " caused by:" + e.getMessage());
    }

    private static int d(String r3) throws Exception {
        Map<String, Integer> r4 = f25831a;
        monitor-enter(r4);
        Integer r5 = r4.get(r3);     // Catch: Throwable -> L7
        if (r5 != null) goto L9;
        new File(r3).getParentFile().mkdirs();     // Catch: Throwable -> L7
        r5 = Integer.valueOf(nGetFD(r3));     // Catch: Throwable -> L7
        r4.put(r3, r5);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5.intValue();
    L7:
        th = move-exception;
        throw th;
    }

    private static native int nGetFD(String r3) throws Exception;

    private static native void nLockFile(int r3) throws Exception;

    private static native void nLockFileSegment(int r3, int r4) throws Exception;

    private static native void nRelease(int r3) throws Exception;

    private static native boolean nTryLock(int r3) throws Exception;

    private static native void nUnlockFile(int r3) throws Exception;

    public static FileLock a(String r3, int r4) {
        int r5 = d(r3);     // Catch: Exception -> L5
        nLockFileSegment(r5, r4);     // Catch: Exception -> L5
        return new FileLock(r3, r5);
    L5:
        e = move-exception;
        throw new RuntimeException("lock segment failed, file:" + r3 + " caused by:" + e.getMessage());
    }

    public final void b() {
        Map<String, Integer> r3 = f25831a;
        monitor-enter(r3);
        Integer r4 = r3.remove(this.f25833c);     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        nRelease(r4.intValue());     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        throw new RuntimeException("release lock failed, file:" + this.f25833c + " caused by:" + e.getMessage());
    L11:
        th = move-exception;
        throw th;
    }

    public final void a() {
        nUnlockFile(this.f25832b);     // Catch: Exception -> L4
        return;
    L5:
        throw new RuntimeException("release lock failed，path:" + this.f25833c);
    }
}
