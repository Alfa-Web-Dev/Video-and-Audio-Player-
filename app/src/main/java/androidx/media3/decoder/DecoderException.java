package androidx.media3.decoder;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class DecoderException extends Exception {
    public DecoderException(String r3) {
        super(r3);
    }

    public DecoderException(@Nullable Throwable r3) {
        super(r3);
    }

    public DecoderException(String r3, @Nullable Throwable r4) {
        super(r3, r4);
    }
}
