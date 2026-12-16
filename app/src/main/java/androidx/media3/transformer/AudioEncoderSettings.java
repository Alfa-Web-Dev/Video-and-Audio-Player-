package androidx.media3.transformer;

import androidx.media3.common.util.UnstableApi;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class AudioEncoderSettings {
    public static final AudioEncoderSettings DEFAULT = null;
    public static final int NO_VALUE = -1;
    public final int bitrate;
    public final int profile;

    /* JADX INFO: renamed from: androidx.media3.transformer.AudioEncoderSettings$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private int bitrate;
        private int profile;

        public Builder() {
            this.profile = -1;
            this.bitrate = -1;
        }

        public AudioEncoderSettings build() {
            return new AudioEncoderSettings(this.profile, this.bitrate, null);
        }

        @CanIgnoreReturnValue
        public Builder setBitrate(int r3) {
            this.bitrate = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setProfile(int r3) {
            this.profile = r3;
            return this;
        }
    }

    static {
        DEFAULT = new Builder().build();
    }

    /* synthetic */ AudioEncoderSettings(int r3, int r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    private AudioEncoderSettings(int r3, int r4) {
        this.profile = r3;
        this.bitrate = r4;
    }
}
