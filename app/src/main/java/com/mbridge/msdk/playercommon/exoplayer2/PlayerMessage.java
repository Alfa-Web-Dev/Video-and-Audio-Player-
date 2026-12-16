package com.mbridge.msdk.playercommon.exoplayer2;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public final class PlayerMessage {
    private boolean deleteAfterDelivery;
    private Handler handler;
    private boolean isCanceled;
    private boolean isDelivered;
    private boolean isProcessed;
    private boolean isSent;
    private Object payload;
    private long positionMs;
    private final Sender sender;
    private final Target target;
    private final Timeline timeline;
    private int type;
    private int windowIndex;

    public interface Sender {
        void sendMessage(PlayerMessage r3);
    }

    public interface Target {
        void handleMessage(int r3, Object r4) throws ExoPlaybackException;
    }

    public PlayerMessage(Sender r3, Target r4, Timeline r5, int r6, Handler r7) {
        this.sender = r3;
        this.target = r4;
        this.timeline = r5;
        this.handler = r7;
        this.windowIndex = r6;
        this.positionMs = -9223372036854775807L;
        this.deleteAfterDelivery = true;
    }

    public synchronized boolean blockUntilDelivered() throws InterruptedException, TimeoutException {
        monitor-enter(this);
        Assertions.checkState(this.isSent);     // Catch: Throwable -> L13
        if (this.handler.getLooper().getThread() == Thread.currentThread()) goto L6;
        boolean r3 = true;
    L7:
        Assertions.checkState(r3);     // Catch: Throwable -> L13
        long r4 = 500;
        long r5 = SystemClock.elapsedRealtime() + 500;     // Catch: Throwable -> L13
    L8:
        boolean r6 = this.isProcessed;     // Catch: Throwable -> L13
        if (r6 == true) goto L15;
        if (r4 <= 0) goto L15;
        wait(r4);     // Catch: Throwable -> L13
        r4 = r5 - SystemClock.elapsedRealtime();     // Catch: Throwable -> L13
    L15:
        if (r6 == false) goto L20;
        boolean r7 = this.isDelivered;     // Catch: Throwable -> L13
        monitor-exit(this);
        return r7;
    L20:
        throw new TimeoutException("Message delivery time out");     // Catch: Throwable -> L13
    L6:
        r3 = false;
    L13:
        th = move-exception;
        throw th;
    }

    public synchronized PlayerMessage cancel() {
        monitor-enter(this);
        Assertions.checkState(this.isSent);     // Catch: Throwable -> L6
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

    public Handler getHandler() {
        return this.handler;
    }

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

    public int getWindowIndex() {
        return this.windowIndex;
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

    public PlayerMessage send() {
        Assertions.checkState(!this.isSent);
        if (this.positionMs != (-9223372036854775807L)) goto L5;
        Assertions.checkArgument(this.deleteAfterDelivery);
    L5:
        this.isSent = true;
        this.sender.sendMessage(this);
        return this;
    }

    public PlayerMessage setDeleteAfterDelivery(boolean r3) {
        Assertions.checkState(!this.isSent);
        this.deleteAfterDelivery = r3;
        return this;
    }

    public PlayerMessage setHandler(Handler r3) {
        Assertions.checkState(!this.isSent);
        this.handler = r3;
        return this;
    }

    public PlayerMessage setPayload(@Nullable Object r3) {
        Assertions.checkState(!this.isSent);
        this.payload = r3;
        return this;
    }

    public PlayerMessage setPosition(long r3) {
        Assertions.checkState(!this.isSent);
        this.positionMs = r3;
        return this;
    }

    public PlayerMessage setType(int r3) {
        Assertions.checkState(!this.isSent);
        this.type = r3;
        return this;
    }

    public PlayerMessage setPosition(int r5, long r6) {
        boolean r3 = true;
        Assertions.checkState(!this.isSent);
        if (r6 != (-9223372036854775807L)) goto L6;
        r3 = false;
    L6:
        Assertions.checkArgument(r3);
        if (r5 < 0) goto L15;
        if (this.timeline.isEmpty() == false) goto L11;
    L12:
        this.windowIndex = r5;
        this.positionMs = r6;
        return this;
    L11:
        if (r5 < this.timeline.getWindowCount()) goto L12;
    L15:
        throw new IllegalSeekPositionException(this.timeline, r5, r6);
    }
}
