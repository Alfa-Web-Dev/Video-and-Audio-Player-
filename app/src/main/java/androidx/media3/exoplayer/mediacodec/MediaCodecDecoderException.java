package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.DecoderException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class MediaCodecDecoderException extends DecoderException {

    @Nullable
    public final MediaCodecInfo codecInfo;

    @Nullable
    public final String diagnosticInfo;
    public final int errorCode;

    public MediaCodecDecoderException(Throwable r4, @Nullable MediaCodecInfo r5) {
        StringBuilder r3 = new StringBuilder();
        r3.append("Decoder failed: ");
        String r6 = null;
        if (r5 != null) goto L5;
        String r7 = null;
    L6:
        r3.append(r7);
        super(r3.toString(), r4);
        this.codecInfo = r5;
        if ((r4 instanceof MediaCodec.CodecException) == false) goto L9;
        r6 = ((MediaCodec.CodecException) r4).getDiagnosticInfo();
    L9:
        this.diagnosticInfo = r6;
        this.errorCode = getErrorCode(r4);
        return;
    L5:
        r7 = r5.name;
        goto L6
    }

    private static int getErrorCode(Throwable r3) {
        if ((r3 instanceof MediaCodec.CodecException) == true) goto L5;
        return 0;
    L5:
        return ((MediaCodec.CodecException) r3).getErrorCode();
    }
}
