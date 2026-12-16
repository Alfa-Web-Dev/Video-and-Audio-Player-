package androidx.media3.exoplayer.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.common.base.Preconditions;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
final class FullSegmentEncryptionKeyCache {
    private final LinkedHashMap<Uri, byte[]> backingMap;

    public FullSegmentEncryptionKeyCache(final int r7) {
        final int r3 = r7 + 1;
        final float r4 = 1.0f;
        final boolean r5 = false;
        this.backingMap = new AnonymousClass1(this, r3, r4, r5, r7);
    }

    public boolean containsUri(Uri r3) {
        return this.backingMap.containsKey(Preconditions.t(r3));
    }

    @Nullable
    public byte[] get(@Nullable Uri r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return this.backingMap.get(r3);
    }

    @Nullable
    public byte[] put(Uri r3, byte[] r4) {
        return this.backingMap.put((Uri) Preconditions.t(r3), (byte[]) Preconditions.t(r4));
    }

    @Nullable
    public byte[] remove(Uri r3) {
        return this.backingMap.remove(Preconditions.t(r3));
    }
}
