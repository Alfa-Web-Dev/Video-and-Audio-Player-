package androidx.media3.exoplayer;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class LoadingInfo {
    public final long lastRebufferRealtimeMs;
    public final long playbackPositionUs;
    public final float playbackSpeed;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.LoadingInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private long lastRebufferRealtimeMs;
        private long playbackPositionUs;
        private float playbackSpeed;

        /* synthetic */ Builder(LoadingInfo r3, AnonymousClass1 r4) {
            this(r3);
        }

        static /* synthetic */ long access$100(Builder r3) {
            return r3.playbackPositionUs;
        }

        static /* synthetic */ float access$200(Builder r3) {
            return r3.playbackSpeed;
        }

        static /* synthetic */ long access$300(Builder r3) {
            return r3.lastRebufferRealtimeMs;
        }

        public LoadingInfo build() {
            return new LoadingInfo(this, null);
        }

        @CanIgnoreReturnValue
        public Builder setLastRebufferRealtimeMs(long r3) {
            if (r3 < 0) goto L5;
        L8:
            boolean r4 = true;
        L9:
            Preconditions.d(r4);
            this.lastRebufferRealtimeMs = r3;
            return this;
        L5:
            if (r3 == (-9223372036854775807L)) goto L8;
            r4 = false;
            goto L9
        }

        @CanIgnoreReturnValue
        public Builder setPlaybackPositionUs(long r3) {
            this.playbackPositionUs = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPlaybackSpeed(float r3) {
            if (r3 <= 0.0f) goto L5;
        L8:
            boolean r4 = true;
        L9:
            Preconditions.d(r4);
            this.playbackSpeed = r3;
            return this;
        L5:
            if (r3 == (-3.4028235E38f)) goto L8;
            r4 = false;
            goto L9
        }

        public Builder() {
            this.playbackPositionUs = -9223372036854775807L;
            this.playbackSpeed = -3.4028235E38f;
            this.lastRebufferRealtimeMs = -9223372036854775807L;
        }

        private Builder(LoadingInfo r3) {
            this.playbackPositionUs = r3.playbackPositionUs;
            this.playbackSpeed = r3.playbackSpeed;
            this.lastRebufferRealtimeMs = r3.lastRebufferRealtimeMs;
        }
    }

    /* synthetic */ LoadingInfo(Builder r3, AnonymousClass1 r4) {
        this(r3);
    }

    public Builder buildUpon() {
        return new Builder(this, null);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof LoadingInfo) == true) goto L8;
        return false;
    L8:
        LoadingInfo r9 = (LoadingInfo) r8;
        if (this.playbackPositionUs == r9.playbackPositionUs) goto L11;
    L15:
        return false;
    L11:
        if (this.playbackSpeed != r9.playbackSpeed) goto L15;
        if (this.lastRebufferRealtimeMs != r9.lastRebufferRealtimeMs) goto L15;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.playbackPositionUs), Float.valueOf(this.playbackSpeed), Long.valueOf(this.lastRebufferRealtimeMs)});
    }

    public boolean rebufferedSince(long r6) {
        long r3 = this.lastRebufferRealtimeMs;
        if (r3 != (-9223372036854775807L)) goto L5;
        return false;
    L5:
        if (r6 != (-9223372036854775807L)) goto L7;
        return false;
    L7:
        if (r3 < r6) goto L13;
        return true;
    L13:
        return false;
    }

    private LoadingInfo(Builder r3) {
        this.playbackPositionUs = Builder.access$100(r3);
        this.playbackSpeed = Builder.access$200(r3);
        this.lastRebufferRealtimeMs = Builder.access$300(r3);
    }
}
