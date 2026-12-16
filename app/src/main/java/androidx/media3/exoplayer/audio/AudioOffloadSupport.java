package androidx.media3.exoplayer.audio;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class AudioOffloadSupport {
    public static final AudioOffloadSupport DEFAULT_UNSUPPORTED = null;
    public final boolean isFormatSupported;
    public final boolean isGaplessSupported;
    public final boolean isSpeedChangeSupported;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.audio.AudioOffloadSupport$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private boolean isFormatSupported;
        private boolean isGaplessSupported;
        private boolean isSpeedChangeSupported;

        public Builder() {
        }

        static /* synthetic */ boolean access$100(Builder r3) {
            return r3.isFormatSupported;
        }

        static /* synthetic */ boolean access$200(Builder r3) {
            return r3.isGaplessSupported;
        }

        static /* synthetic */ boolean access$300(Builder r3) {
            return r3.isSpeedChangeSupported;
        }

        public AudioOffloadSupport build() {
            if (this.isFormatSupported == true) goto L12;
            if (this.isGaplessSupported == true) goto L10;
            if (this.isSpeedChangeSupported == false) goto L12;
        L10:
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        L12:
            return new AudioOffloadSupport(this, null);
        }

        @CanIgnoreReturnValue
        public Builder setIsFormatSupported(boolean r3) {
            this.isFormatSupported = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setIsGaplessSupported(boolean r3) {
            this.isGaplessSupported = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setIsSpeedChangeSupported(boolean r3) {
            this.isSpeedChangeSupported = r3;
            return this;
        }

        public Builder(AudioOffloadSupport r3) {
            this.isFormatSupported = r3.isFormatSupported;
            this.isGaplessSupported = r3.isGaplessSupported;
            this.isSpeedChangeSupported = r3.isSpeedChangeSupported;
        }
    }

    static {
        DEFAULT_UNSUPPORTED = new Builder().build();
    }

    /* synthetic */ AudioOffloadSupport(Builder r3, AnonymousClass1 r4) {
        this(r3);
    }

    public Builder buildUpon() {
        return new Builder(this);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (AudioOffloadSupport.class != r5.getClass()) goto L17;
        AudioOffloadSupport r6 = (AudioOffloadSupport) r5;
        if (this.isFormatSupported != r6.isFormatSupported) goto L17;
        if (this.isGaplessSupported != r6.isGaplessSupported) goto L17;
        if (this.isSpeedChangeSupported != r6.isSpeedChangeSupported) goto L17;
        return true;
    }

    public int hashCode() {
        return (((this.isFormatSupported ? 1 : 0) << 2) + ((this.isGaplessSupported ? 1 : 0) << 1)) + (this.isSpeedChangeSupported ? 1 : 0);
    }

    private AudioOffloadSupport(Builder r3) {
        this.isFormatSupported = Builder.access$100(r3);
        this.isGaplessSupported = Builder.access$200(r3);
        this.isSpeedChangeSupported = Builder.access$300(r3);
    }
}
