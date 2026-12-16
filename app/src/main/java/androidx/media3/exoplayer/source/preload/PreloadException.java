package androidx.media3.exoplayer.source.preload;

import androidx.annotation.Nullable;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.UnstableApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class PreloadException extends Exception {
    public final MediaItem mediaItem;

    public PreloadException(MediaItem r3, @Nullable String r4, @Nullable Throwable r5) {
        super(r4, r5);
        this.mediaItem = r3;
    }

    public boolean errorInfoEquals(@Nullable PreloadException r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 == null) goto L24;
        Throwable r3 = getCause();
        Throwable r4 = r7.getCause();
        if (r3 == null) goto L16;
        if (r4 == null) goto L16;
        if (Objects.equals(r3.getMessage(), r4.getMessage()) == true) goto L14;
        return false;
    L14:
        if (r3.getClass().equals(r4.getClass()) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.mediaItem, r7.mediaItem) == false) goto L24;
        if (Objects.equals(getMessage(), r7.getMessage()) == false) goto L24;
        return true;
    L16:
        if (r3 != null) goto L24;
        if (r4 == null) goto L20;
    L24:
        return false;
    }
}
