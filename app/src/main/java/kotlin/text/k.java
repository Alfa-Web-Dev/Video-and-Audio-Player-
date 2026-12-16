package kotlin.text;

import androidx.media3.muxer.MuxerUtil;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class k {
    public static /* synthetic */ int a(int r4, int r5) {
        return (int) ((((long) r4) & MuxerUtil.UNSIGNED_INT_MAX_VALUE) / (((long) r5) & MuxerUtil.UNSIGNED_INT_MAX_VALUE));
    }
}
