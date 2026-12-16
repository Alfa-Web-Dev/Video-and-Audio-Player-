package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public interface AudioOutputProvider {
    public static final int FORMAT_SUPPORTED_DIRECTLY = 2;
    public static final int FORMAT_SUPPORTED_WITH_TRANSCODING = 1;
    public static final int FORMAT_UNSUPPORTED = 0;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.audio.AudioOutputProvider$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class ConfigurationException extends Exception {
        public ConfigurationException(String r3) {
            super((String) Preconditions.checkNotNull(r3));
        }
    }

    public static final class FormatConfig {
        public final AudioAttributes audioAttributes;
        public final int audioSessionId;
        public final boolean enableHighResolutionPcmOutput;
        public final boolean enableOffload;
        public final boolean enablePlaybackParameters;
        public final boolean enableTunneling;
        public final Format format;
        public final int preferredBufferSize;

        @Nullable
        public final AudioDeviceInfo preferredDevice;
        public final int virtualDeviceId;

        public static final class Builder {
            private AudioAttributes audioAttributes;
            private int audioSessionId;
            private boolean enableHighResolutionPcmOutput;
            private boolean enableOffload;
            private boolean enablePlaybackParameters;
            private boolean enableTunneling;
            private final Format format;
            private int preferredBufferSize;

            @Nullable
            private AudioDeviceInfo preferredDevice;
            private int virtualDeviceId;

            /* synthetic */ Builder(FormatConfig r3, AnonymousClass1 r4) {
                this(r3);
            }

            static /* synthetic */ Format access$000(Builder r3) {
                return r3.format;
            }

            static /* synthetic */ AudioAttributes access$100(Builder r3) {
                return r3.audioAttributes;
            }

            static /* synthetic */ AudioDeviceInfo access$200(Builder r3) {
                return r3.preferredDevice;
            }

            static /* synthetic */ boolean access$300(Builder r3) {
                return r3.enableHighResolutionPcmOutput;
            }

            static /* synthetic */ boolean access$400(Builder r3) {
                return r3.enablePlaybackParameters;
            }

            static /* synthetic */ boolean access$500(Builder r3) {
                return r3.enableOffload;
            }

            static /* synthetic */ int access$600(Builder r3) {
                return r3.audioSessionId;
            }

            static /* synthetic */ int access$700(Builder r3) {
                return r3.virtualDeviceId;
            }

            static /* synthetic */ boolean access$800(Builder r3) {
                return r3.enableTunneling;
            }

            static /* synthetic */ int access$900(Builder r3) {
                return r3.preferredBufferSize;
            }

            public FormatConfig build() {
                return new FormatConfig(this, null);
            }

            @CanIgnoreReturnValue
            public Builder setAudioAttributes(AudioAttributes r3) {
                this.audioAttributes = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setAudioSessionId(int r3) {
                this.audioSessionId = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setEnableHighResolutionPcmOutput(boolean r3) {
                this.enableHighResolutionPcmOutput = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setEnableOffload(boolean r3) {
                this.enableOffload = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setEnablePlaybackParameters(boolean r3) {
                this.enablePlaybackParameters = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setEnableTunneling(boolean r3) {
                this.enableTunneling = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setPreferredBufferSize(int r3) {
                this.preferredBufferSize = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setPreferredDevice(@Nullable AudioDeviceInfo r3) {
                this.preferredDevice = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setVirtualDeviceId(int r3) {
                this.virtualDeviceId = r3;
                return this;
            }

            public Builder(Format r3) {
                this.format = r3;
                this.audioAttributes = AudioAttributes.DEFAULT;
                this.audioSessionId = 0;
                this.virtualDeviceId = -1;
                this.preferredBufferSize = -1;
            }

            private Builder(FormatConfig r3) {
                this.format = r3.format;
                this.audioAttributes = r3.audioAttributes;
                this.preferredDevice = r3.preferredDevice;
                this.enableHighResolutionPcmOutput = r3.enableHighResolutionPcmOutput;
                this.enablePlaybackParameters = r3.enablePlaybackParameters;
                this.enableOffload = r3.enableOffload;
                this.audioSessionId = r3.audioSessionId;
                this.virtualDeviceId = r3.virtualDeviceId;
                this.enableTunneling = r3.enableTunneling;
                this.preferredBufferSize = r3.preferredBufferSize;
            }
        }

        /* synthetic */ FormatConfig(Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        public Builder buildUpon() {
            return new Builder(this, null);
        }

        private FormatConfig(Builder r3) {
            this.format = Builder.access$000(r3);
            this.audioAttributes = Builder.access$100(r3);
            this.preferredDevice = Builder.access$200(r3);
            this.enableHighResolutionPcmOutput = Builder.access$300(r3);
            this.enablePlaybackParameters = Builder.access$400(r3);
            this.enableOffload = Builder.access$500(r3);
            this.audioSessionId = Builder.access$600(r3);
            this.virtualDeviceId = Builder.access$700(r3);
            this.enableTunneling = Builder.access$800(r3);
            this.preferredBufferSize = Builder.access$900(r3);
        }
    }

    public static final class FormatSupport {
        public static final FormatSupport UNSUPPORTED = null;
        public final boolean isFormatSupportedForOffload;
        public final boolean isGaplessSupportedForOffload;
        public final boolean isSpeedChangeSupportedForOffload;
        public final int supportLevel;

        public static final class Builder {
            private boolean isFormatSupportedForOffload;
            private boolean isGaplessSupportedForOffload;
            private boolean isSpeedChangeSupportedForOffload;
            private int supportLevel;

            /* synthetic */ Builder(FormatSupport r3, AnonymousClass1 r4) {
                this(r3);
            }

            static /* synthetic */ boolean access$2600(Builder r3) {
                return r3.isFormatSupportedForOffload;
            }

            static /* synthetic */ boolean access$2700(Builder r3) {
                return r3.isGaplessSupportedForOffload;
            }

            static /* synthetic */ boolean access$2800(Builder r3) {
                return r3.isSpeedChangeSupportedForOffload;
            }

            static /* synthetic */ int access$2900(Builder r3) {
                return r3.supportLevel;
            }

            public FormatSupport build() {
                if (this.isFormatSupportedForOffload == true) goto L12;
                if (this.isGaplessSupportedForOffload == true) goto L10;
                if (this.isSpeedChangeSupportedForOffload == false) goto L12;
            L10:
                throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            L12:
                return new FormatSupport(this, null);
            }

            @CanIgnoreReturnValue
            public Builder setFormatSupportLevel(int r3) {
                this.supportLevel = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setIsFormatSupportedForOffload(boolean r3) {
                this.isFormatSupportedForOffload = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setIsGaplessSupportedForOffload(boolean r3) {
                this.isGaplessSupportedForOffload = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setIsSpeedChangeSupportedForOffload(boolean r3) {
                this.isSpeedChangeSupportedForOffload = r3;
                return this;
            }

            public Builder() {
                this.supportLevel = 0;
            }

            private Builder(FormatSupport r3) {
                this.isFormatSupportedForOffload = r3.isFormatSupportedForOffload;
                this.isGaplessSupportedForOffload = r3.isGaplessSupportedForOffload;
                this.isSpeedChangeSupportedForOffload = r3.isSpeedChangeSupportedForOffload;
                this.supportLevel = r3.supportLevel;
            }
        }

        static {
            UNSUPPORTED = new Builder().build();
        }

        /* synthetic */ FormatSupport(Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        public Builder buildUpon() {
            return new Builder(this, null);
        }

        private FormatSupport(Builder r3) {
            this.isFormatSupportedForOffload = Builder.access$2600(r3);
            this.isGaplessSupportedForOffload = Builder.access$2700(r3);
            this.isSpeedChangeSupportedForOffload = Builder.access$2800(r3);
            this.supportLevel = Builder.access$2900(r3);
        }
    }

    public static final class InitializationException extends Exception {
        public InitializationException() {
        }

        public InitializationException(Throwable r3) {
            super(r3);
        }
    }

    public interface Listener {
        void onFormatSupportChanged();
    }

    public static final class OutputConfig {
        public final AudioAttributes audioAttributes;
        public final int audioSessionId;
        public final int bufferSize;
        public final int channelMask;
        public final int encoding;
        public final boolean isOffload;
        public final boolean isTunneling;
        public final int sampleRate;
        public final boolean useOffloadGapless;
        public final boolean usePlaybackParameters;
        public final int virtualDeviceId;

        public static final class Builder {
            private AudioAttributes audioAttributes;
            private int audioSessionId;
            private int bufferSize;
            private int channelMask;
            private int encoding;
            private boolean isOffload;
            private boolean isTunneling;
            private int sampleRate;
            private boolean useOffloadGapless;
            private boolean usePlaybackParameters;
            private int virtualDeviceId;

            /* synthetic */ Builder(OutputConfig r3, AnonymousClass1 r4) {
                this(r3);
            }

            static /* synthetic */ int access$1200(Builder r3) {
                return r3.encoding;
            }

            static /* synthetic */ int access$1300(Builder r3) {
                return r3.sampleRate;
            }

            static /* synthetic */ int access$1400(Builder r3) {
                return r3.channelMask;
            }

            static /* synthetic */ boolean access$1500(Builder r3) {
                return r3.isTunneling;
            }

            static /* synthetic */ boolean access$1600(Builder r3) {
                return r3.isOffload;
            }

            static /* synthetic */ int access$1700(Builder r3) {
                return r3.bufferSize;
            }

            static /* synthetic */ AudioAttributes access$1800(Builder r3) {
                return r3.audioAttributes;
            }

            static /* synthetic */ int access$1900(Builder r3) {
                return r3.audioSessionId;
            }

            static /* synthetic */ int access$2000(Builder r3) {
                return r3.virtualDeviceId;
            }

            static /* synthetic */ boolean access$2100(Builder r3) {
                return r3.usePlaybackParameters;
            }

            static /* synthetic */ boolean access$2200(Builder r3) {
                return r3.useOffloadGapless;
            }

            public OutputConfig build() {
                return new OutputConfig(this, null);
            }

            @CanIgnoreReturnValue
            public Builder setAudioAttributes(AudioAttributes r3) {
                this.audioAttributes = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setAudioSessionId(int r3) {
                this.audioSessionId = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setBufferSize(int r3) {
                this.bufferSize = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setChannelMask(int r3) {
                this.channelMask = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setEncoding(int r3) {
                this.encoding = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setIsOffload(boolean r3) {
                this.isOffload = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setIsTunneling(boolean r3) {
                this.isTunneling = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setSampleRate(int r3) {
                this.sampleRate = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setUseOffloadGapless(boolean r3) {
                this.useOffloadGapless = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setUsePlaybackParameters(boolean r3) {
                this.usePlaybackParameters = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setVirtualDeviceId(int r3) {
                this.virtualDeviceId = r3;
                return this;
            }

            public Builder() {
                this.audioAttributes = AudioAttributes.DEFAULT;
                this.audioSessionId = 0;
                this.virtualDeviceId = -1;
            }

            private Builder(OutputConfig r3) {
                this.encoding = r3.encoding;
                this.sampleRate = r3.sampleRate;
                this.channelMask = r3.channelMask;
                this.isTunneling = r3.isTunneling;
                this.isOffload = r3.isOffload;
                this.bufferSize = r3.bufferSize;
                this.audioAttributes = r3.audioAttributes;
                this.audioSessionId = r3.audioSessionId;
                this.virtualDeviceId = r3.virtualDeviceId;
                this.usePlaybackParameters = r3.usePlaybackParameters;
                this.useOffloadGapless = r3.useOffloadGapless;
            }
        }

        /* synthetic */ OutputConfig(Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        public Builder buildUpon() {
            return new Builder(this, null);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L33:
            return false;
        L8:
            if (OutputConfig.class != r5.getClass()) goto L33;
            OutputConfig r6 = (OutputConfig) r5;
            if (this.encoding != r6.encoding) goto L33;
            if (this.sampleRate != r6.sampleRate) goto L33;
            if (this.channelMask != r6.channelMask) goto L33;
            if (this.isTunneling != r6.isTunneling) goto L33;
            if (this.isOffload != r6.isOffload) goto L33;
            if (this.bufferSize != r6.bufferSize) goto L33;
            if (this.audioSessionId != r6.audioSessionId) goto L33;
            if (this.virtualDeviceId != r6.virtualDeviceId) goto L33;
            if (this.usePlaybackParameters != r6.usePlaybackParameters) goto L33;
            if (this.useOffloadGapless != r6.useOffloadGapless) goto L33;
            if (this.audioAttributes.equals(r6.audioAttributes) == false) goto L33;
            return true;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{Integer.valueOf(this.encoding), Integer.valueOf(this.sampleRate), Integer.valueOf(this.channelMask), Boolean.valueOf(this.isTunneling), Boolean.valueOf(this.isOffload), Integer.valueOf(this.bufferSize), this.audioAttributes, Integer.valueOf(this.audioSessionId), Integer.valueOf(this.virtualDeviceId), Boolean.valueOf(this.useOffloadGapless), Boolean.valueOf(this.usePlaybackParameters)});
        }

        private OutputConfig(Builder r3) {
            this.encoding = Builder.access$1200(r3);
            this.sampleRate = Builder.access$1300(r3);
            this.channelMask = Builder.access$1400(r3);
            this.isTunneling = Builder.access$1500(r3);
            this.isOffload = Builder.access$1600(r3);
            this.bufferSize = Builder.access$1700(r3);
            this.audioAttributes = Builder.access$1800(r3);
            this.audioSessionId = Builder.access$1900(r3);
            this.virtualDeviceId = Builder.access$2000(r3);
            this.usePlaybackParameters = Builder.access$2100(r3);
            this.useOffloadGapless = Builder.access$2200(r3);
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SupportLevel {
    }

    void addListener(Listener r3);

    AudioOutput getAudioOutput(OutputConfig r3) throws InitializationException;

    FormatSupport getFormatSupport(FormatConfig r3);

    OutputConfig getOutputConfig(FormatConfig r3) throws ConfigurationException;

    void release();

    void removeListener(Listener r3);

    @UnstableApi
    default void setClock(Clock r3) {
    }
}
