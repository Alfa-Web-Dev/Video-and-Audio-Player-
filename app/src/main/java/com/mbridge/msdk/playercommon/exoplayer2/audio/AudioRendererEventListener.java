package com.mbridge.msdk.playercommon.exoplayer2.audio;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderCounters;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public interface AudioRendererEventListener {

    public static final class EventDispatcher {

        @Nullable
        private final Handler handler;

        @Nullable
        private final AudioRendererEventListener listener;

        public EventDispatcher(@Nullable Handler r3, @Nullable AudioRendererEventListener r4) {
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

        static /* synthetic */ AudioRendererEventListener access$000(EventDispatcher r3) {
            return r3.listener;
        }

        public void audioSessionId(final int r3) {
            if (this.listener == null) goto L6;
            this.handler.post(new AnonymousClass6(this, r3));
            return;
        }

        public void audioTrackUnderrun(final int r9, final long r10, final long r12) {
            if (this.listener == null) goto L6;
            this.handler.post(new AnonymousClass4(this, r9, r10, r12));
            return;
        }

        public void decoderInitialized(final String r9, final long r10, final long r12) {
            if (this.listener == null) goto L6;
            this.handler.post(new AnonymousClass2(this, r9, r10, r12));
            return;
        }

        public void disabled(final DecoderCounters r3) {
            if (this.listener == null) goto L6;
            this.handler.post(new AnonymousClass5(this, r3));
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
    }

    void onAudioDecoderInitialized(String r3, long r4, long r5);

    void onAudioDisabled(DecoderCounters r3);

    void onAudioEnabled(DecoderCounters r3);

    void onAudioInputFormatChanged(Format r3);

    void onAudioSessionId(int r3);

    void onAudioSinkUnderrun(int r3, long r4, long r5);
}
