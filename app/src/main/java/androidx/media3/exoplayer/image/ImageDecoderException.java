package androidx.media3.exoplayer.image;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.DecoderException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ImageDecoderException extends DecoderException {
    public ImageDecoderException(String r3) {
        super(r3);
    }

    public ImageDecoderException(@Nullable Throwable r3) {
        super(r3);
    }

    public ImageDecoderException(String r3, @Nullable Throwable r4) {
        super(r3, r4);
    }
}
