package com.google.firebase.installations;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;

/* JADX INFO: loaded from: classes4.dex */
class CrossProcessLock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileChannel f44069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FileLock f44070b;

    private CrossProcessLock(FileChannel r3, FileLock r4) {
        this.f44069a = r3;
        this.f44070b = r4;
    }

    static CrossProcessLock a(Context r4, String r5) {
        FileChannel r6 = new RandomAccessFile(new File(r4.getFilesDir(), r5), "rw").getChannel();     // Catch: OverlappingFileLockException -> L19 Error -> L21 Throwable -> L23
        FileLock r7 = r6.lock();     // Catch: OverlappingFileLockException -> L13 Throwable -> L15 IOException -> L17
        return new CrossProcessLock(r6, r7);
    L11:
        e = e;
    L25:
        Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
        if (r7 != null) goto L35;
    L28:
        if (r6 != null) goto L33;
    L30:
        return null;
    L33:
        r6.close();     // Catch: IOException -> L32
        goto L30
    L35:
        r7.release();     // Catch: IOException -> L31
    L9:
        e = e;
    L7:
        e = e;
    L15:
        e = e;
        r7 = null;
    L23:
        e = e;
        r6 = null;
        r7 = null;
        goto L25
    }

    void b() {
        this.f44070b.release();     // Catch: IOException -> L4
        this.f44069a.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e);
    }
}
