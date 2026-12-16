package androidx.media3.common.audio;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface AudioProcessor {
    public static final ByteBuffer EMPTY_BUFFER = null;

    public static final class AudioFormat {
        public static final AudioFormat NOT_SET = null;
        public final int bytesPerFrame;
        public final int channelCount;
        public final int encoding;
        public final int sampleRate;

        static {
            NOT_SET = new AudioFormat(-1, -1, -1);
        }

        public AudioFormat(Format r3) {
            this(r3.sampleRate, r3.channelCount, r3.pcmEncoding);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof AudioFormat) == true) goto L8;
            return false;
        L8:
            AudioFormat r6 = (AudioFormat) r5;
            if (this.sampleRate == r6.sampleRate) goto L11;
        L15:
            return false;
        L11:
            if (this.channelCount != r6.channelCount) goto L15;
            if (this.encoding != r6.encoding) goto L15;
            return true;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{Integer.valueOf(this.sampleRate), Integer.valueOf(this.channelCount), Integer.valueOf(this.encoding)});
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.sampleRate + ", channelCount=" + this.channelCount + ", encoding=" + this.encoding + ']';
        }

        public AudioFormat(int r3, int r4, int r5) {
            this.sampleRate = r3;
            this.channelCount = r4;
            this.encoding = r5;
            if (Util.isEncodingLinearPcm(r5) == false) goto L5;
            int r6 = Util.getPcmFrameSize(r5, r4);
        L6:
            this.bytesPerFrame = r6;
            return;
        L5:
            r6 = -1;
            goto L6
        }
    }

    public static final class StreamMetadata {
        public static final StreamMetadata DEFAULT = null;
        public final long positionOffsetUs;

        static {
            DEFAULT = new StreamMetadata(0);
        }

        public StreamMetadata(@IntRange(from = 0) long r3) {
            if (r3 < 0) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.d(r4);
            this.positionOffsetUs = r3;
            return;
        L5:
            r4 = false;
            goto L6
        }
    }

    public static final class UnhandledAudioFormatException extends Exception {
        public final AudioFormat inputAudioFormat;

        public UnhandledAudioFormatException(AudioFormat r3) {
            this("Unhandled input format:", r3);
        }

        public UnhandledAudioFormatException(String r3, AudioFormat r4) {
            super(r3 + " " + r4);
            this.inputAudioFormat = r4;
        }
    }

    static {
        EMPTY_BUFFER = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    }

    AudioFormat configure(AudioFormat r3) throws UnhandledAudioFormatException;

    @Deprecated
    default void flush() {
        throw new IllegalStateException("AudioProcessor must implement at least one #flush() overload.");
    }

    default long getDurationAfterProcessorApplied(long r3) {
        return r3;
    }

    ByteBuffer getOutput();

    boolean isActive();

    boolean isEnded();

    void queueEndOfStream();

    void queueInput(ByteBuffer r3);

    void reset();

    default void flush(StreamMetadata r3) {
        flush();
    }
}
