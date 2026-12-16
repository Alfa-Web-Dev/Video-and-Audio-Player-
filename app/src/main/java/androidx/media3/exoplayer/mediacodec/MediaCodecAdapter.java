package androidx.media3.exoplayer.mediacodec;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.CryptoInfo;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface MediaCodecAdapter {

    public static final class Configuration {
        public final MediaCodecInfo codecInfo;

        @Nullable
        public final MediaCrypto crypto;
        public final Format format;

        @Nullable
        public final LoudnessCodecController loudnessCodecController;
        public final MediaFormat mediaFormat;

        @Nullable
        public final Surface surface;

        private Configuration(MediaCodecInfo r3, MediaFormat r4, Format r5, @Nullable Surface r6, @Nullable MediaCrypto r7, @Nullable LoudnessCodecController r8) {
            this.codecInfo = r3;
            this.mediaFormat = r4;
            this.format = r5;
            this.surface = r6;
            this.crypto = r7;
            this.loudnessCodecController = r8;
        }

        public static Configuration createForAudioDecoding(MediaCodecInfo r7, MediaFormat r8, Format r9, @Nullable MediaCrypto r10, @Nullable LoudnessCodecController r11) {
            return new Configuration(r7, r8, r9, null, r10, r11);
        }

        public static Configuration createForVideoDecoding(MediaCodecInfo r7, MediaFormat r8, Format r9, @Nullable Surface r10, @Nullable MediaCrypto r11) {
            return new Configuration(r7, r8, r9, r10, r11, null);
        }
    }

    public interface Factory {

        @Deprecated
        public static final Factory DEFAULT = null;

        static {
            DEFAULT = new DefaultMediaCodecAdapterFactory();
        }

        static Factory getDefault(Context r3) {
            return new DefaultMediaCodecAdapterFactory(r3);
        }

        MediaCodecAdapter createAdapter(Configuration r3) throws IOException;
    }

    public interface OnBufferAvailableListener {
        default void onInputBufferAvailable() {
        }

        default void onOutputBufferAvailable() {
        }
    }

    public interface OnFrameRenderedListener {
        void onFrameRendered(MediaCodecAdapter r3, long r4, long r5);
    }

    int dequeueInputBufferIndex();

    int dequeueOutputBufferIndex(MediaCodec.BufferInfo r3);

    @RequiresApi(35)
    void detachOutputSurface();

    void flush();

    @Nullable
    ByteBuffer getInputBuffer(int r3);

    @RequiresApi(26)
    PersistableBundle getMetrics();

    @Nullable
    ByteBuffer getOutputBuffer(int r3);

    MediaFormat getOutputFormat();

    boolean needsReconfiguration();

    void queueInputBuffer(int r3, int r4, int r5, long r6, int r7);

    void queueSecureInputBuffer(int r3, int r4, CryptoInfo r5, long r6, int r7);

    default boolean registerOnBufferAvailableListener(OnBufferAvailableListener r3) {
        return false;
    }

    void release();

    void releaseOutputBuffer(int r3, long r4);

    void releaseOutputBuffer(int r3, boolean r4);

    void setOnFrameRenderedListener(OnFrameRenderedListener r3, Handler r4);

    void setOutputSurface(Surface r3);

    void setParameters(Bundle r3);

    void setVideoScalingMode(int r3);

    @RequiresApi(31)
    void subscribeToVendorParameters(List<String> r3);

    @RequiresApi(31)
    void unsubscribeFromVendorParameters(List<String> r3);

    default void useInputBuffer(Runnable r3) {
        r3.run();
    }
}
