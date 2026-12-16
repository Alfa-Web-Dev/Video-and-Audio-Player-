package androidx.media3.exoplayer.video;

import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class MediaCodecVideoDecoderException extends MediaCodecDecoderException {
    public final boolean isSurfaceValid;
    public final int surfaceIdentityHashCode;

    public MediaCodecVideoDecoderException(Throwable r3, @Nullable MediaCodecInfo r4, @Nullable Surface r5) {
        super(r3, r4);
        this.surfaceIdentityHashCode = System.identityHashCode(r5);
        if (r5 != null) goto L5;
    L8:
        boolean r6 = true;
    L9:
        this.isSurfaceValid = r6;
        return;
    L5:
        if (r5.isValid() == true) goto L8;
        r6 = false;
        goto L9
    }
}
