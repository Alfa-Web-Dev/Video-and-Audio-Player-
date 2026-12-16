package androidx.media3.transformer;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface Codec {

    public interface DecoderFactory {
        Codec createForAudioDecoding(Format r3, @Nullable LogSessionId r4) throws ExportException;

        Codec createForVideoDecoding(Format r3, Surface r4, boolean r5, @Nullable LogSessionId r6) throws ExportException;
    }

    public interface EncoderFactory {
        default boolean audioNeedsEncoding() {
            return false;
        }

        Codec createForAudioEncoding(Format r3, @Nullable LogSessionId r4) throws ExportException;

        Codec createForVideoEncoding(Format r3, @Nullable LogSessionId r4) throws ExportException;

        default boolean videoNeedsEncoding() {
            return false;
        }
    }

    Format getConfigurationFormat();

    Format getInputFormat() throws ExportException;

    Surface getInputSurface();

    default int getMaxPendingFrameCount() {
        return 5;
    }

    String getName();

    @Nullable
    ByteBuffer getOutputBuffer() throws ExportException;

    @Nullable
    MediaCodec.BufferInfo getOutputBufferInfo() throws ExportException;

    @Nullable
    Format getOutputFormat() throws ExportException;

    boolean isEnded();

    boolean maybeDequeueInputBuffer(DecoderInputBuffer r3) throws ExportException;

    void queueInputBuffer(DecoderInputBuffer r3) throws ExportException;

    void release();

    void releaseOutputBuffer(long r3) throws ExportException;

    void releaseOutputBuffer(boolean r3) throws ExportException;

    void signalEndOfInputStream() throws ExportException;
}
