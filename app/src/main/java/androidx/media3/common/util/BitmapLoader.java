package androidx.media3.common.util;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.MediaMetadata;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface BitmapLoader {
    ListenableFuture<Bitmap> decodeBitmap(byte[] r3);

    ListenableFuture<Bitmap> loadBitmap(Uri r3);

    @Nullable
    default ListenableFuture<Bitmap> loadBitmapFromMetadata(MediaMetadata r3) {
        byte[] r4 = r3.artworkData;
        if (r4 != null) goto L5;
        Uri r5 = r3.artworkUri;
        if (r5 != null) goto L9;
        return null;
    L9:
        return loadBitmap(r5);
    L5:
        return decodeBitmap(r4);
    }

    boolean supportsMimeType(String r3);
}
