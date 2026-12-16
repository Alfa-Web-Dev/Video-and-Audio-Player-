package kotlinx.serialization.json.internal;

import androidx.media3.muxer.MuxerUtil;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class d {
    public static /* synthetic */ String a(int r4, int r5) {
        return Long.toString(((long) r4) & MuxerUtil.UNSIGNED_INT_MAX_VALUE, r5);
    }
}
