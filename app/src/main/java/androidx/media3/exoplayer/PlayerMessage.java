package androidx.media3.exoplayer;

import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class PlayerMessage {
    private final Clock clock;
    private boolean deleteAfterDelivery;
    private boolean isCanceled;
    private boolean isDelivered;
    private boolean isProcessed;
    private boolean isSent;
    private Looper looper;
    private int mediaItemIndex;

    @Nullable
    private Object payload;
    private long positionMs;
    private final Sender sender;
    private final Target target;
    private final Timeline timeline;
    private int type;

    public interface Sender {
        void sendMessage(PlayerMessage r3);
    }

    public interface Target {
        void handleMessage(int r3, @Nullable Object r4) throws ExoPlaybackException;
    }

    public PlayerMessage(Sender r3, Target r4, Timeline r5, int r6, Clock r7, Looper r8) {
        this.sender = r3;
        this.target = r4;
        this.timeline = r5;
        this.looper = r8;
        this.clock = r7;
        this.mediaItemIndex = r6;
        this.positionMs = -9223372036854775807L;
        this.deleteAfterDelivery = true;
    }

    public synchronized boolean blockUntilDelivered() throws InterruptedException {
        monitor-enter(this);
        Preconditions.z(this.isSent);     // Catch: Throwable -> L11
        if (this.looper.getThread() == Thread.currentThread()) goto L6;
        boolean r3 = true;
    L7:
        Preconditions.z(r3);     // Catch: Throwable -> L11
    L9:
        if (this.isProcessed == true) goto L13;
        wait();     // Catch: Throwable -> L11
        goto L9
    L13:
        boolean r4 = this.isDelivered;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r4;
    L6:
        r3 = false;
    L11:
        th = move-exception;
        throw th;
    }

    @CanIgnoreReturnValue
    public synchronized PlayerMessage cancel() {
        monitor-enter(this);
        Preconditions.z(this.isSent);     // Catch: Throwable -> L6
        this.isCanceled = true;     // Catch: Throwable -> L6
        markAsProcessed(false);     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean getDeleteAfterDelivery() {
        return this.deleteAfterDelivery;
    }

    public Looper getLooper() {
        return this.looper;
    }

    public int getMediaItemIndex() {
        return this.mediaItemIndex;
    }

    @Nullable
    public Object getPayload() {
        return this.payload;
    }

    public long getPositionMs() {
        return this.positionMs;
    }

    public Target getTarget() {
        return this.target;
    }

    public Timeline getTimeline() {
        return this.timeline;
    }

    public int getType() {
        return this.type;
    }

    public synchronized boolean isCanceled() {
        monitor-enter(this);
        boolean r3 = this.isCanceled;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void markAsProcessed(boolean r3) {
        monitor-enter(this);
        this.isDelivered = r3 | this.isDelivered;     // Catch: Throwable -> L6
        this.isProcessed = true;     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @CanIgnoreReturnValue
    public PlayerMessage send() {
        Preconditions.z(!this.isSent);
        if (this.positionMs != (-9223372036854775807L)) goto L5;
        Preconditions.d(this.deleteAfterDelivery);
    L5:
        this.isSent = true;
        this.sender.sendMessage(this);
        return this;
    }

    @CanIgnoreReturnValue
    public PlayerMessage setDeleteAfterDelivery(boolean r3) {
        Preconditions.z(!this.isSent);
        this.deleteAfterDelivery = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public PlayerMessage setLooper(Looper r3) {
        Preconditions.z(!this.isSent);
        this.looper = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public PlayerMessage setPayload(@Nullable Object r3) {
        Preconditions.z(!this.isSent);
        this.payload = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public PlayerMessage setPosition(long r3) {
        Preconditions.z(!this.isSent);
        this.positionMs = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public PlayerMessage setType(int r3) {
        Preconditions.z(!this.isSent);
        this.type = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public PlayerMessage setPosition(int r5, long r6) {
        boolean r3 = true;
        Preconditions.z(!this.isSent);
        if (r6 != (-9223372036854775807L)) goto L6;
        r3 = false;
    L6:
        Preconditions.d(r3);
        if (r5 < 0) goto L15;
        if (this.timeline.isEmpty() == false) goto L11;
    L12:
        this.mediaItemIndex = r5;
        this.positionMs = r6;
        return this;
    L11:
        if (r5 < this.timeline.getWindowCount()) goto L12;
    L15:
        throw new IllegalSeekPositionException(this.timeline, r5, r6);
    }

    public synchronized boolean blockUntilDelivered(long r6) throws InterruptedException, TimeoutException {
        monitor-enter(this);
        Preconditions.z(this.isSent);     // Catch: Throwable -> L13
        if (this.looper.getThread() == Thread.currentThread()) goto L6;
        boolean r3 = true;
    L7:
        Preconditions.z(r3);     // Catch: Throwable -> L13
        long r4 = this.clock.elapsedRealtime() + r6;     // Catch: Throwable -> L13
    L8:
        boolean r5 = this.isProcessed;     // Catch: Throwable -> L13
        if (r5 == true) goto L15;
        if (r6 <= 0) goto L15;
        this.clock.onThreadBlocked();     // Catch: Throwable -> L13
        wait(r6);     // Catch: Throwable -> L13
        r6 = r4 - this.clock.elapsedRealtime();     // Catch: Throwable -> L13
    L15:
        if (r5 == false) goto L20;
        boolean r7 = this.isDelivered;     // Catch: Throwable -> L13
        monitor-exit(this);
        return r7;
    L20:
        throw new TimeoutException("Message delivery timed out.");     // Catch: Throwable -> L13
    L6:
        r3 = false;
    L13:
        th = move-exception;
        throw th;
    }
}
