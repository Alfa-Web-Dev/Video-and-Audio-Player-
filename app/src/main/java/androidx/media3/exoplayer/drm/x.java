package androidx.media3.exoplayer.drm;

import android.media.MediaDrm;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class x {
    public static /* bridge */ /* synthetic */ boolean a(MediaDrm r3, String r4, int r5) {
        return r3.requiresSecureDecoder(r4, r5);
    }
}
