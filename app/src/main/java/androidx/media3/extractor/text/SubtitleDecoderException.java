package androidx.media3.extractor.text;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.DecoderException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class SubtitleDecoderException extends DecoderException {
    public SubtitleDecoderException(String r3) {
        super(r3);
    }

    public SubtitleDecoderException(@Nullable Throwable r3) {
        super(r3);
    }

    public SubtitleDecoderException(String r3, @Nullable Throwable r4) {
        super(r3, r4);
    }
}
