package com.mbridge.msdk.playercommon.exoplayer2.video;

import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderCounters;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public interface VideoRendererEventListener {

    public static final class EventDispatcher {

        @Nullable
        private final Handler handler;

        @Nullable
        private final VideoRendererEventListener listener;

        public EventDispatcher(@Nullable Handler r3, @Nullable VideoRendererEventListener r4) {
            if (r4 == null) goto L5;
            Handler r5 = (Handler) Assertions.checkNotNull(r3);
        L6:
            this.handler = r5;
            this.listener = r4;
            return;
        L5:
            r5 = null;
            goto L6
        }

        static /* synthetic */ VideoRendererEventListener access$000(EventDispatcher r3) {
            return r3.listener;
        }

        public void decoderInitialized(final String r9, final long r10, final long r12) {
            if (this.listener == null) goto L6;
            this.handler.post(new AnonymousClass2(this, r9, r10, r12));
            return;
        }

        public void disabled(final DecoderCounters r3) {
            if (this.listener == null) goto L6;
            this.handler.post(new AnonymousClass7(this, r3));
            return;
        }

        public void droppedFrames(final int r3, final long r4) {
            if (this.listener == null) goto L6;
            this.handler.post(new AnonymousClass4(this, r3, r4));
            return;
        }

        public void enabled(final DecoderCounters r3) {
            if (this.listener == null) goto L6;
            this.handler.post(new AnonymousClass1(this, r3));
            return;
        }

        public void inputFormatChanged(final Format r3) {
            if (this.listener == null) goto L6;
            this.handler.post(new AnonymousClass3(this, r3));
            return;
        }

        public void renderedFirstFrame(final Surface r3) {
            if (this.listener == null) goto L6;
            this.handler.post(new AnonymousClass6(this, r3));
            return;
        }

        public void videoSizeChanged(final int r8, final int r9, final int r10, final float r11) {
            if (this.listener == null) goto L6;
            this.handler.post(new AnonymousClass5(this, r8, r9, r10, r11));
            return;
        }
    }

    void onDroppedFrames(int r3, long r4);

    void onRenderedFirstFrame(Surface r3);

    void onVideoDecoderInitialized(String r3, long r4, long r5);

    void onVideoDisabled(DecoderCounters r3);

    void onVideoEnabled(DecoderCounters r3);

    void onVideoInputFormatChanged(Format r3);

    void onVideoSizeChanged(int r3, int r4, int r5, float r6);
}
