package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface ImageOutput {
    public static final ImageOutput NO_OP = null;

    static {
        NO_OP = new AnonymousClass1();
    }

    void onDisabled();

    void onImageAvailable(long r3, Bitmap r4);
}
