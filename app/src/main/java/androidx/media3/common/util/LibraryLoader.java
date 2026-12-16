package androidx.media3.common.util;

import com.google.common.base.Preconditions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class LibraryLoader {
    private static final String TAG = "LibraryLoader";
    private boolean isAvailable;
    private boolean loadAttempted;
    private String[] nativeLibraries;

    public LibraryLoader(String... r3) {
        this.nativeLibraries = r3;
    }

    public synchronized boolean isAvailable() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.loadAttempted == false) goto L11;
        boolean r3 = this.isAvailable;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r3;
    L11:
        this.loadAttempted = true;     // Catch: Throwable -> L8
        String[] r4 = this.nativeLibraries;     // Catch: Throwable -> L8 UnsatisfiedLinkError -> L17
        int r5 = r4.length;     // Catch: Throwable -> L8 UnsatisfiedLinkError -> L17
        int r6 = 0;
    L13:
        if (r6 >= r5) goto L15;
        loadLibrary(r4[r6]);     // Catch: Throwable -> L8 UnsatisfiedLinkError -> L17
        r6 = r6 + 1;     // Catch: Throwable -> L8 UnsatisfiedLinkError -> L17
        goto L13
    L15:
        this.isAvailable = true;     // Catch: Throwable -> L8 UnsatisfiedLinkError -> L17
    L18:
        boolean r7 = this.isAvailable;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r7;
    L17:
        Log.w(TAG, "Failed to load " + Arrays.toString(this.nativeLibraries));     // Catch: Throwable -> L8
        goto L18
    }

    protected abstract void loadLibrary(String r3);

    public synchronized void setLibraries(String... r3) {
        monitor-enter(this);
        Preconditions.A(!this.loadAttempted, "Cannot set libraries after loading");     // Catch: Throwable -> L6
        this.nativeLibraries = r3;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
