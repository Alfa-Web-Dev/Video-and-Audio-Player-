package androidx.media3.exoplayer.upstream;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface LoadErrorHandlingPolicy {
    public static final int FALLBACK_TYPE_LOCATION = 1;
    public static final int FALLBACK_TYPE_TRACK = 2;

    public static final class FallbackOptions {
        public final int numberOfExcludedLocations;
        public final int numberOfExcludedTracks;
        public final int numberOfLocations;
        public final int numberOfTracks;

        public FallbackOptions(int r3, int r4, int r5, int r6) {
            this.numberOfLocations = r3;
            this.numberOfExcludedLocations = r4;
            this.numberOfTracks = r5;
            this.numberOfExcludedTracks = r6;
        }

        public boolean isFallbackAvailable(int r4) {
            if (r4 != 1) goto L9;
            if ((this.numberOfLocations - this.numberOfExcludedLocations) <= 1) goto L7;
            return true;
        L7:
            return false;
        L9:
            if ((this.numberOfTracks - this.numberOfExcludedTracks) <= 1) goto L11;
            return true;
        L11:
            return false;
        }
    }

    public static final class FallbackSelection {
        public final long exclusionDurationMs;
        public final int type;

        public FallbackSelection(int r3, long r4) {
            if (r4 < 0) goto L5;
            boolean r5 = true;
        L6:
            Preconditions.d(r5);
            this.type = r3;
            this.exclusionDurationMs = r4;
            return;
        L5:
            r5 = false;
            goto L6
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FallbackType {
    }

    public static final class LoadErrorInfo {
        public final int errorCount;
        public final IOException exception;
        public final LoadEventInfo loadEventInfo;
        public final MediaLoadData mediaLoadData;

        public LoadErrorInfo(LoadEventInfo r3, MediaLoadData r4, IOException r5, int r6) {
            this.loadEventInfo = r3;
            this.mediaLoadData = r4;
            this.exception = r5;
            this.errorCount = r6;
        }
    }

    @Nullable
    FallbackSelection getFallbackSelectionFor(FallbackOptions r3, LoadErrorInfo r4);

    int getMinimumLoadableRetryCount(int r3);

    long getRetryDelayMsFor(LoadErrorInfo r3);

    default void onLoadTaskConcluded(long r3) {
    }
}
