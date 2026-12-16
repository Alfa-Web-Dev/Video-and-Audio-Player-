package androidx.media3.exoplayer;

import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class PlaybackLooperProvider {

    @Nullable
    @GuardedBy("lock")
    private HandlerThread internalPlaybackThread;
    private final Object lock;

    @Nullable
    @GuardedBy("lock")
    private Looper playbackLooper;

    @GuardedBy("lock")
    private int referenceCount;

    public PlaybackLooperProvider() {
        this(null);
    }

    public Looper obtainLooper() {
        Object r3 = this.lock;
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.playbackLooper == null) goto L7;
    L15:
        this.referenceCount++;     // Catch: Throwable -> L11
        Looper r4 = this.playbackLooper;     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        return r4;
    L7:
        if (this.referenceCount == 0) goto L9;
    L13:
        boolean r5 = false;
    L14:
        Preconditions.z(r5);     // Catch: Throwable -> L11
        HandlerThread r6 = new HandlerThread("ExoPlayer:Playback", -16);     // Catch: Throwable -> L11
        this.internalPlaybackThread = r6;     // Catch: Throwable -> L11
        r6.start();     // Catch: Throwable -> L11
        this.playbackLooper = this.internalPlaybackThread.getLooper();     // Catch: Throwable -> L11
        goto L15
    L9:
        if (this.internalPlaybackThread != null) goto L13;
        r5 = true;
        goto L14
    }

    public void releaseLooper() {
        Object r3 = this.lock;
        monitor-enter(r3);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.referenceCount <= 0) goto L7;
        boolean r4 = true;
    L8:
        Preconditions.z(r4);     // Catch: Throwable -> L13
        int r5 = this.referenceCount - 1;     // Catch: Throwable -> L13
        this.referenceCount = r5;     // Catch: Throwable -> L13
        if (r5 != 0) goto L15;
        HandlerThread r6 = this.internalPlaybackThread;     // Catch: Throwable -> L13
        if (r6 == null) goto L15;
        r6.quit();     // Catch: Throwable -> L13
        this.internalPlaybackThread = null;     // Catch: Throwable -> L13
        this.playbackLooper = null;     // Catch: Throwable -> L13
    L15:
        monitor-exit(r3);     // Catch: Throwable -> L13
        return;
    L7:
        r4 = false;
        goto L8
    }

    public PlaybackLooperProvider(@Nullable Looper r3) {
        this.lock = new Object();
        this.playbackLooper = r3;
        this.internalPlaybackThread = null;
        this.referenceCount = 0;
    }
}
