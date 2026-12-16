package com.mbridge.msdk.playercommon.exoplayer2.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.facebook.internal.ServerProtocol;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public final class VideoFrameReleaseTimeHelper {
    private static final long CHOREOGRAPHER_SAMPLE_DELAY_MILLIS = 500;
    private static final long MAX_ALLOWED_DRIFT_NS = 20000000;
    private static final int MIN_FRAMES_FOR_ADJUSTMENT = 6;
    private static final long VSYNC_OFFSET_PERCENTAGE = 80;
    private long adjustedLastFrameTimeNs;
    private final DefaultDisplayListener displayListener;
    private long frameCount;
    private boolean haveSync;
    private long lastFramePresentationTimeUs;
    private long pendingAdjustedFrameTimeNs;
    private long syncFramePresentationTimeNs;
    private long syncUnadjustedReleaseTimeNs;
    private long vsyncDurationNs;
    private long vsyncOffsetNs;
    private final VSyncSampler vsyncSampler;
    private final WindowManager windowManager;

    @TargetApi(17)
    private final class DefaultDisplayListener implements DisplayManager.DisplayListener {
        private final DisplayManager displayManager;
        final /* synthetic */ VideoFrameReleaseTimeHelper this$0;

        public DefaultDisplayListener(VideoFrameReleaseTimeHelper r3, DisplayManager r4) {
            this.this$0 = r3;
            this.displayManager = r4;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int r3) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int r3) {
            if (r3 != 0) goto L5;
            VideoFrameReleaseTimeHelper.access$000(this.this$0);
            return;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int r3) {
        }

        public void register() {
            this.displayManager.registerDisplayListener(this, null);
        }

        public void unregister() {
            this.displayManager.unregisterDisplayListener(this);
        }
    }

    private static final class VSyncSampler implements Choreographer.FrameCallback, Handler.Callback {
        private static final int CREATE_CHOREOGRAPHER = 0;
        private static final VSyncSampler INSTANCE = null;
        private static final int MSG_ADD_OBSERVER = 1;
        private static final int MSG_REMOVE_OBSERVER = 2;
        private Choreographer choreographer;
        private final HandlerThread choreographerOwnerThread;
        private final Handler handler;
        private int observerCount;
        public volatile long sampledVsyncTimeNs;

        static {
            INSTANCE = new VSyncSampler();
        }

        private VSyncSampler() {
            this.sampledVsyncTimeNs = -9223372036854775807L;
            HandlerThread r3 = new HandlerThread("ChoreographerOwner:Handler");
            this.choreographerOwnerThread = r3;
            r3.start();
            Handler r4 = new Handler(r3.getLooper(), this);
            this.handler = r4;
            r4.sendEmptyMessage(0);
        }

        private void addObserverInternal() {
            int r3 = this.observerCount + 1;
            this.observerCount = r3;
            if (r3 != 1) goto L6;
            this.choreographer.postFrameCallback(this);
            return;
        }

        private void createChoreographerInstanceInternal() {
            this.choreographer = Choreographer.getInstance();
        }

        public static VSyncSampler getInstance() {
            return INSTANCE;
        }

        private void removeObserverInternal() {
            int r3 = this.observerCount - 1;
            this.observerCount = r3;
            if (r3 != 0) goto L6;
            this.choreographer.removeFrameCallback(this);
            this.sampledVsyncTimeNs = -9223372036854775807L;
            return;
        }

        public void addObserver() {
            this.handler.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long r3) {
            this.sampledVsyncTimeNs = r3;
            this.choreographer.postFrameCallbackDelayed(this, 500);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r3) {
            int r4 = r3.what;
            if (r4 == 0) goto L13;
            if (r4 != 1) goto L6;
            addObserverInternal();
            return true;
        L6:
            if (r4 == 2) goto L9;
            return false;
        L9:
            removeObserverInternal();
            return true;
        L13:
            createChoreographerInstanceInternal();
            return true;
        }

        public void removeObserver() {
            this.handler.sendEmptyMessage(2);
        }
    }

    public VideoFrameReleaseTimeHelper() {
        this(null);
    }

    static /* synthetic */ void access$000(VideoFrameReleaseTimeHelper r3) {
        r3.updateDefaultDisplayRefreshRateParams();
    }

    private static long closestVsync(long r4, long r6, long r8) {
        long r7 = r6 + (((r4 - r6) / r8) * r8);
        if (r4 > r7) goto L5;
        long r9 = r7 - r8;
    L7:
        if ((r7 - r4) >= (r4 - r9)) goto L9;
        return r7;
    L9:
        return r9;
    L5:
        long r10 = r8 + r7;
        r9 = r7;
        r7 = r10;
        goto L7
    }

    private boolean isDriftTooLarge(long r3, long r5) {
        long r4 = r3 - this.syncFramePresentationTimeNs;
        if (Math.abs((r5 - this.syncUnadjustedReleaseTimeNs) - r4) <= MAX_ALLOWED_DRIFT_NS) goto L6;
        return true;
    L6:
        return false;
    }

    @TargetApi(17)
    private DefaultDisplayListener maybeBuildDefaultDisplayListenerV17(Context r3) {
        DisplayManager r4 = (DisplayManager) r3.getSystemService(ServerProtocol.DIALOG_PARAM_DISPLAY);
        if (r4 != null) goto L7;
        return null;
    L7:
        return new DefaultDisplayListener(this, r4);
    }

    private void updateDefaultDisplayRefreshRateParams() {
        Display r3 = this.windowManager.getDefaultDisplay();
        if (r3 == null) goto L6;
        long r4 = (long) (1.0E9d / ((double) r3.getRefreshRate()));
        this.vsyncDurationNs = r4;
        this.vsyncOffsetNs = (r4 * VSYNC_OFFSET_PERCENTAGE) / 100;
        return;
    }

    public long adjustReleaseTime(long r11, long r13) {
        long r3 = 1000 * r11;
        if (this.haveSync == true) goto L5;
    L16:
        long r4 = r13;
        long r5 = r3;
    L18:
        if (this.haveSync == true) goto L20;
        this.syncFramePresentationTimeNs = r3;
        this.syncUnadjustedReleaseTimeNs = r13;
        this.frameCount = 0;
        this.haveSync = true;
    L20:
        this.lastFramePresentationTimeUs = r11;
        this.pendingAdjustedFrameTimeNs = r5;
        VSyncSampler r12 = this.vsyncSampler;
        if (r12 != null) goto L23;
    L30:
        return r4;
    L23:
        if (this.vsyncDurationNs == (-9223372036854775807L)) goto L30;
        long r6 = r12.sampledVsyncTimeNs;
        if (r6 == (-9223372036854775807L)) goto L30;
        return closestVsync(r4, r6, this.vsyncDurationNs) - this.vsyncOffsetNs;
    L5:
        if (r11 == this.lastFramePresentationTimeUs) goto L7;
        this.frameCount++;
        this.adjustedLastFrameTimeNs = this.pendingAdjustedFrameTimeNs;
    L7:
        long r7 = this.frameCount;
        if (r7 < 6) goto L14;
        r5 = this.adjustedLastFrameTimeNs + ((r3 - this.syncFramePresentationTimeNs) / r7);
        if (isDriftTooLarge(r5, r13) == false) goto L12;
        this.haveSync = false;
        goto L16
    L12:
        r4 = (this.syncUnadjustedReleaseTimeNs + r5) - this.syncFramePresentationTimeNs;
        goto L18
    L14:
        if (isDriftTooLarge(r3, r13) == false) goto L16;
        this.haveSync = false;
        goto L16
    }

    public void disable() {
        if (this.windowManager == null) goto L9;
        DefaultDisplayListener r3 = this.displayListener;
        if (r3 == null) goto L7;
        r3.unregister();
    L7:
        this.vsyncSampler.removeObserver();
        return;
    }

    public void enable() {
        this.haveSync = false;
        if (this.windowManager == null) goto L9;
        this.vsyncSampler.addObserver();
        DefaultDisplayListener r3 = this.displayListener;
        if (r3 == null) goto L7;
        r3.register();
    L7:
        updateDefaultDisplayRefreshRateParams();
        return;
    }

    public VideoFrameReleaseTimeHelper(@Nullable Context r4) {
        DefaultDisplayListener r3 = null;
        if (r4 == null) goto L5;
        r4 = r4.getApplicationContext();
        this.windowManager = (WindowManager) r4.getSystemService("window");
    L7:
        if (this.windowManager != null) goto L9;
        this.displayListener = null;
        this.vsyncSampler = null;
    L13:
        this.vsyncDurationNs = -9223372036854775807L;
        this.vsyncOffsetNs = -9223372036854775807L;
        return;
    L9:
        if (Util.SDK_INT < 17) goto L11;
        r3 = maybeBuildDefaultDisplayListenerV17(r4);
    L11:
        this.displayListener = r3;
        this.vsyncSampler = VSyncSampler.getInstance();
        goto L13
    L5:
        this.windowManager = null;
        goto L7
    }
}
