package com.mbridge.msdk.playercommon.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public interface MediaSourceEventListener {

    public static final class EventDispatcher {
        private final CopyOnWriteArrayList<ListenerAndHandler> listenerAndHandlers;

        @Nullable
        public final MediaSource.MediaPeriodId mediaPeriodId;
        private final long mediaTimeOffsetMs;
        public final int windowIndex;

        private static final class ListenerAndHandler {
            public final Handler handler;
            public final MediaSourceEventListener listener;

            public ListenerAndHandler(Handler r3, MediaSourceEventListener r4) {
                this.handler = r3;
                this.listener = r4;
            }
        }

        public EventDispatcher() {
            this(new CopyOnWriteArrayList(), 0, null, 0);
        }

        private long adjustMediaTime(long r4) {
            long r5 = C.usToMs(r4);
            if (r5 != (-9223372036854775807L)) goto L6;
            return -9223372036854775807L;
        L6:
            return this.mediaTimeOffsetMs + r5;
        }

        private void postOrRun(Handler r3, Runnable r4) {
            if (r3.getLooper() != Looper.myLooper()) goto L6;
            r4.run();
            return;
        L6:
            r3.post(r4);
        }

        public void addEventListener(Handler r3, MediaSourceEventListener r4) {
            if (r3 == null) goto L5;
            if (r4 == null) goto L5;
            boolean r5 = true;
        L6:
            Assertions.checkArgument(r5);
            this.listenerAndHandlers.add(new ListenerAndHandler(r3, r4));
            return;
        L5:
            r5 = false;
            goto L6
        }

        public void downstreamFormatChanged(int r11, @Nullable Format r12, int r13, @Nullable Object r14, long r15) {
            downstreamFormatChanged(new MediaLoadData(1, r11, r12, r13, r14, adjustMediaTime(r15), -9223372036854775807L));
        }

        public void loadCanceled(DataSpec r18, int r19, long r20, long r22, long r24) {
            loadCanceled(r18, r19, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, r20, r22, r24);
        }

        public void loadCompleted(DataSpec r18, int r19, long r20, long r22, long r24) {
            loadCompleted(r18, r19, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, r20, r22, r24);
        }

        public void loadError(DataSpec r20, int r21, long r22, long r24, long r26, IOException r28, boolean r29) {
            loadError(r20, r21, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, r22, r24, r26, r28, r29);
        }

        public void loadStarted(DataSpec r14, int r15, long r16) {
            loadStarted(r14, r15, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, r16);
        }

        public void mediaPeriodCreated() {
            if (this.mediaPeriodId == null) goto L5;
            boolean r3 = true;
        L6:
            Assertions.checkState(r3);
            Iterator<ListenerAndHandler> r4 = this.listenerAndHandlers.iterator();
        L8:
            if (r4.hasNext() == false) goto L10;
            ListenerAndHandler r5 = r4.next();
            final MediaSourceEventListener r6 = r5.listener;
            postOrRun(r5.handler, new AnonymousClass1(this, r6));
            goto L8
        L10:
            return;
        L5:
            r3 = false;
            goto L6
        }

        public void mediaPeriodReleased() {
            if (this.mediaPeriodId == null) goto L5;
            boolean r3 = true;
        L6:
            Assertions.checkState(r3);
            Iterator<ListenerAndHandler> r4 = this.listenerAndHandlers.iterator();
        L8:
            if (r4.hasNext() == false) goto L10;
            ListenerAndHandler r5 = r4.next();
            final MediaSourceEventListener r6 = r5.listener;
            postOrRun(r5.handler, new AnonymousClass2(this, r6));
            goto L8
        L10:
            return;
        L5:
            r3 = false;
            goto L6
        }

        public void readingStarted() {
            if (this.mediaPeriodId == null) goto L5;
            boolean r3 = true;
        L6:
            Assertions.checkState(r3);
            Iterator<ListenerAndHandler> r4 = this.listenerAndHandlers.iterator();
        L8:
            if (r4.hasNext() == false) goto L10;
            ListenerAndHandler r5 = r4.next();
            final MediaSourceEventListener r6 = r5.listener;
            postOrRun(r5.handler, new AnonymousClass7(this, r6));
            goto L8
        L10:
            return;
        L5:
            r3 = false;
            goto L6
        }

        public void removeEventListener(MediaSourceEventListener r4) {
            Iterator<ListenerAndHandler> r3 = this.listenerAndHandlers.iterator();
        L4:
            if (r3.hasNext() == false) goto L8;
            ListenerAndHandler r5 = r3.next();
            if (r5.listener != r4) goto L4;
            this.listenerAndHandlers.remove(r5);
            goto L4
        }

        public void upstreamDiscarded(int r11, long r12, long r14) {
            upstreamDiscarded(new MediaLoadData(1, r11, null, 3, null, adjustMediaTime(r12), adjustMediaTime(r14)));
        }

        @CheckResult
        public EventDispatcher withParameters(int r7, @Nullable MediaSource.MediaPeriodId r8, long r9) {
            return new EventDispatcher(this.listenerAndHandlers, r7, r8, r9);
        }

        private EventDispatcher(CopyOnWriteArrayList<ListenerAndHandler> r3, int r4, @Nullable MediaSource.MediaPeriodId r5, long r6) {
            this.listenerAndHandlers = r3;
            this.windowIndex = r4;
            this.mediaPeriodId = r5;
            this.mediaTimeOffsetMs = r6;
        }

        public void loadCanceled(DataSpec r9, int r10, int r11, @Nullable Format r12, int r13, @Nullable Object r14, long r15, long r17, long r19, long r21, long r23) {
            loadCanceled(new LoadEventInfo(r9, r19, r21, r23), new MediaLoadData(r10, r11, r12, r13, r14, adjustMediaTime(r15), adjustMediaTime(r17)));
        }

        public void loadCompleted(DataSpec r9, int r10, int r11, @Nullable Format r12, int r13, @Nullable Object r14, long r15, long r17, long r19, long r21, long r23) {
            loadCompleted(new LoadEventInfo(r9, r19, r21, r23), new MediaLoadData(r10, r11, r12, r13, r14, adjustMediaTime(r15), adjustMediaTime(r17)));
        }

        public void loadError(DataSpec r9, int r10, int r11, @Nullable Format r12, int r13, @Nullable Object r14, long r15, long r17, long r19, long r21, long r23, IOException r25, boolean r26) {
            loadError(new LoadEventInfo(r9, r19, r21, r23), new MediaLoadData(r10, r11, r12, r13, r14, adjustMediaTime(r15), adjustMediaTime(r17)), r25, r26);
        }

        public void loadStarted(DataSpec r12, int r13, int r14, @Nullable Format r15, int r16, @Nullable Object r17, long r18, long r20, long r22) {
            loadStarted(new LoadEventInfo(r12, r22, 0, 0), new MediaLoadData(r13, r14, r15, r16, r17, adjustMediaTime(r18), adjustMediaTime(r20)));
        }

        public void downstreamFormatChanged(final MediaLoadData r5) {
            Iterator<ListenerAndHandler> r3 = this.listenerAndHandlers.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ListenerAndHandler r4 = r3.next();
            final MediaSourceEventListener r6 = r4.listener;
            postOrRun(r4.handler, new AnonymousClass9(this, r6, r5));
            goto L4
        }

        public void upstreamDiscarded(final MediaLoadData r5) {
            Iterator<ListenerAndHandler> r3 = this.listenerAndHandlers.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ListenerAndHandler r4 = r3.next();
            final MediaSourceEventListener r6 = r4.listener;
            postOrRun(r4.handler, new AnonymousClass8(this, r6, r5));
            goto L4
        }

        public void loadCanceled(final LoadEventInfo r5, final MediaLoadData r6) {
            Iterator<ListenerAndHandler> r3 = this.listenerAndHandlers.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ListenerAndHandler r4 = r3.next();
            final MediaSourceEventListener r7 = r4.listener;
            postOrRun(r4.handler, new AnonymousClass5(this, r7, r5, r6));
            goto L4
        }

        public void loadCompleted(final LoadEventInfo r5, final MediaLoadData r6) {
            Iterator<ListenerAndHandler> r3 = this.listenerAndHandlers.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ListenerAndHandler r4 = r3.next();
            final MediaSourceEventListener r7 = r4.listener;
            postOrRun(r4.handler, new AnonymousClass4(this, r7, r5, r6));
            goto L4
        }

        public void loadError(final LoadEventInfo r10, final MediaLoadData r11, final IOException r12, final boolean r13) {
            Iterator<ListenerAndHandler> r3 = this.listenerAndHandlers.iterator();
        L4:
            if (r3.hasNext() == false) goto L7;
            ListenerAndHandler r4 = r3.next();
            final MediaSourceEventListener r5 = r4.listener;
            postOrRun(r4.handler, new AnonymousClass6(this, r5, r10, r11, r12, r13));
            goto L4
        }

        public void loadStarted(final LoadEventInfo r5, final MediaLoadData r6) {
            Iterator<ListenerAndHandler> r3 = this.listenerAndHandlers.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ListenerAndHandler r4 = r3.next();
            final MediaSourceEventListener r7 = r4.listener;
            postOrRun(r4.handler, new AnonymousClass3(this, r7, r5, r6));
            goto L4
        }
    }

    public static final class LoadEventInfo {
        public final long bytesLoaded;
        public final DataSpec dataSpec;
        public final long elapsedRealtimeMs;
        public final long loadDurationMs;

        public LoadEventInfo(DataSpec r3, long r4, long r5, long r6) {
            this.dataSpec = r3;
            this.elapsedRealtimeMs = r4;
            this.loadDurationMs = r5;
            this.bytesLoaded = r6;
        }
    }

    public static final class MediaLoadData {
        public final int dataType;
        public final long mediaEndTimeMs;
        public final long mediaStartTimeMs;

        @Nullable
        public final Format trackFormat;

        @Nullable
        public final Object trackSelectionData;
        public final int trackSelectionReason;
        public final int trackType;

        public MediaLoadData(int r3, int r4, @Nullable Format r5, int r6, @Nullable Object r7, long r8, long r9) {
            this.dataType = r3;
            this.trackType = r4;
            this.trackFormat = r5;
            this.trackSelectionReason = r6;
            this.trackSelectionData = r7;
            this.mediaStartTimeMs = r8;
            this.mediaEndTimeMs = r9;
        }
    }

    void onDownstreamFormatChanged(int r3, @Nullable MediaSource.MediaPeriodId r4, MediaLoadData r5);

    void onLoadCanceled(int r3, @Nullable MediaSource.MediaPeriodId r4, LoadEventInfo r5, MediaLoadData r6);

    void onLoadCompleted(int r3, @Nullable MediaSource.MediaPeriodId r4, LoadEventInfo r5, MediaLoadData r6);

    void onLoadError(int r3, @Nullable MediaSource.MediaPeriodId r4, LoadEventInfo r5, MediaLoadData r6, IOException r7, boolean r8);

    void onLoadStarted(int r3, @Nullable MediaSource.MediaPeriodId r4, LoadEventInfo r5, MediaLoadData r6);

    void onMediaPeriodCreated(int r3, MediaSource.MediaPeriodId r4);

    void onMediaPeriodReleased(int r3, MediaSource.MediaPeriodId r4);

    void onReadingStarted(int r3, MediaSource.MediaPeriodId r4);

    void onUpstreamDiscarded(int r3, MediaSource.MediaPeriodId r4, MediaLoadData r5);
}
