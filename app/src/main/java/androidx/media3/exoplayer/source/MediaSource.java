package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.util.ReleasableExecutor;
import androidx.media3.extractor.text.SubtitleParser;
import com.google.common.base.Supplier;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public interface MediaSource {

    public interface Factory {

        @UnstableApi
        public static final Factory UNSUPPORTED = null;

        static {
            UNSUPPORTED = MediaSourceFactory.UNSUPPORTED;
        }

        @UnstableApi
        MediaSource createMediaSource(MediaItem r3);

        @UnstableApi
        @Deprecated
        default Factory experimentalParseSubtitlesDuringExtraction(boolean r3) {
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        default Factory experimentalSetCodecsToParseWithinGopSampleDependencies(int r3) {
            return this;
        }

        @UnstableApi
        int[] getSupportedTypes();

        @UnstableApi
        default Factory setCmcdConfigurationFactory(CmcdConfiguration.Factory r3) {
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        default Factory setDownloadExecutor(Supplier<ReleasableExecutor> r3) {
            return this;
        }

        @UnstableApi
        Factory setDrmSessionManagerProvider(DrmSessionManagerProvider r3);

        @UnstableApi
        Factory setLoadErrorHandlingPolicy(LoadErrorHandlingPolicy r3);

        @UnstableApi
        default Factory setSubtitleParserFactory(SubtitleParser.Factory r3) {
            return this;
        }
    }

    @UnstableApi
    public static final class MediaPeriodId {
        public final int adGroupIndex;
        public final int adIndexInAdGroup;
        public final int nextAdGroupIndex;
        public final Object periodUid;
        public final long windowSequenceNumber;

        public MediaPeriodId(Object r3) {
            this(r3, -1);
        }

        public MediaPeriodId copyWithPeriodUid(Object r9) {
            if (this.periodUid.equals(r9) == false) goto L6;
            return this;
        L6:
            return new MediaPeriodId(r9, this.adGroupIndex, this.adIndexInAdGroup, this.windowSequenceNumber, this.nextAdGroupIndex);
        }

        public MediaPeriodId copyWithWindowSequenceNumber(long r9) {
            if (this.windowSequenceNumber != r9) goto L6;
            return this;
        L6:
            return new MediaPeriodId(this.periodUid, this.adGroupIndex, this.adIndexInAdGroup, r9, this.nextAdGroupIndex);
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof MediaPeriodId) == true) goto L8;
            return false;
        L8:
            MediaPeriodId r9 = (MediaPeriodId) r8;
            if (this.periodUid.equals(r9.periodUid) == true) goto L11;
        L19:
            return false;
        L11:
            if (this.adGroupIndex != r9.adGroupIndex) goto L19;
            if (this.adIndexInAdGroup != r9.adIndexInAdGroup) goto L19;
            if (this.windowSequenceNumber != r9.windowSequenceNumber) goto L19;
            if (this.nextAdGroupIndex != r9.nextAdGroupIndex) goto L19;
            return true;
        }

        public int hashCode() {
            return ((((((((527 + this.periodUid.hashCode()) * 31) + this.adGroupIndex) * 31) + this.adIndexInAdGroup) * 31) + ((int) this.windowSequenceNumber)) * 31) + this.nextAdGroupIndex;
        }

        public boolean isAd() {
            if (this.adGroupIndex == (-1)) goto L6;
            return true;
        L6:
            return false;
        }

        public MediaPeriodId(Object r8, long r9) {
            this(r8, -1, -1, r9, -1);
        }

        public MediaPeriodId(Object r8, long r9, int r11) {
            this(r8, -1, -1, r9, r11);
        }

        public MediaPeriodId(Object r8, int r9, int r10, long r11) {
            this(r8, r9, r10, r11, -1);
        }

        private MediaPeriodId(Object r3, int r4, int r5, long r6, int r7) {
            this.periodUid = r3;
            this.adGroupIndex = r4;
            this.adIndexInAdGroup = r5;
            this.windowSequenceNumber = r6;
            this.nextAdGroupIndex = r7;
        }
    }

    @UnstableApi
    public interface MediaSourceCaller {
        void onSourceInfoRefreshed(MediaSource r3, Timeline r4);
    }

    @UnstableApi
    void addDrmEventListener(Handler r3, DrmSessionEventListener r4);

    @UnstableApi
    void addEventListener(Handler r3, MediaSourceEventListener r4);

    @UnstableApi
    default boolean canUpdateMediaItem(MediaItem r3) {
        return false;
    }

    @UnstableApi
    MediaPeriod createPeriod(MediaPeriodId r3, Allocator r4, long r5);

    @UnstableApi
    void disable(MediaSourceCaller r3);

    @UnstableApi
    void enable(MediaSourceCaller r3);

    @Nullable
    @UnstableApi
    default Timeline getInitialTimeline() {
        return null;
    }

    @UnstableApi
    MediaItem getMediaItem();

    @UnstableApi
    default boolean isSingleWindow() {
        return true;
    }

    @UnstableApi
    void maybeThrowSourceInfoRefreshError() throws IOException;

    @UnstableApi
    @Deprecated
    default void prepareSource(MediaSourceCaller r3, @Nullable TransferListener r4) {
        prepareSource(r3, r4, PlayerId.UNSET);
    }

    @UnstableApi
    void prepareSource(MediaSourceCaller r3, @Nullable TransferListener r4, PlayerId r5);

    @UnstableApi
    void releasePeriod(MediaPeriod r3);

    @UnstableApi
    void releaseSource(MediaSourceCaller r3);

    @UnstableApi
    void removeDrmEventListener(DrmSessionEventListener r3);

    @UnstableApi
    void removeEventListener(MediaSourceEventListener r3);

    @UnstableApi
    default void updateMediaItem(MediaItem r3) {
    }
}
