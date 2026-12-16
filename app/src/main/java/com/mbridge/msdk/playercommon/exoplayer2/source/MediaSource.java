package com.mbridge.msdk.playercommon.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface MediaSource {

    public static final class MediaPeriodId {
        public final int adGroupIndex;
        public final int adIndexInAdGroup;
        public final int periodIndex;
        public final long windowSequenceNumber;

        public MediaPeriodId(int r3) {
            this(r3, -1);
        }

        public MediaPeriodId copyWithPeriodIndex(int r8) {
            if (this.periodIndex != r8) goto L6;
            return this;
        L6:
            return new MediaPeriodId(r8, this.adGroupIndex, this.adIndexInAdGroup, this.windowSequenceNumber);
        }

        public boolean equals(@Nullable Object r7) {
            if (this != r7) goto L6;
            return true;
        L6:
            if (r7 != null) goto L8;
        L19:
            return false;
        L8:
            if (MediaPeriodId.class != r7.getClass()) goto L19;
            MediaPeriodId r8 = (MediaPeriodId) r7;
            if (this.periodIndex != r8.periodIndex) goto L19;
            if (this.adGroupIndex != r8.adGroupIndex) goto L19;
            if (this.adIndexInAdGroup != r8.adIndexInAdGroup) goto L19;
            if (this.windowSequenceNumber != r8.windowSequenceNumber) goto L19;
            return true;
        }

        public int hashCode() {
            return ((((((this.periodIndex + 527) * 31) + this.adGroupIndex) * 31) + this.adIndexInAdGroup) * 31) + ((int) this.windowSequenceNumber);
        }

        public boolean isAd() {
            if (this.adGroupIndex == (-1)) goto L6;
            return true;
        L6:
            return false;
        }

        public MediaPeriodId(int r7, long r8) {
            this(r7, -1, -1, r8);
        }

        public MediaPeriodId(int r3, int r4, int r5, long r6) {
            this.periodIndex = r3;
            this.adGroupIndex = r4;
            this.adIndexInAdGroup = r5;
            this.windowSequenceNumber = r6;
        }
    }

    public interface SourceInfoRefreshListener {
        void onSourceInfoRefreshed(MediaSource r3, Timeline r4, @Nullable Object r5);
    }

    void addEventListener(Handler r3, MediaSourceEventListener r4);

    MediaPeriod createPeriod(MediaPeriodId r3, Allocator r4);

    void maybeThrowSourceInfoRefreshError() throws IOException;

    void prepareSource(ExoPlayer r3, boolean r4, SourceInfoRefreshListener r5);

    void releasePeriod(MediaPeriod r3);

    void releaseSource(SourceInfoRefreshListener r3);

    void removeEventListener(MediaSourceEventListener r3);
}
