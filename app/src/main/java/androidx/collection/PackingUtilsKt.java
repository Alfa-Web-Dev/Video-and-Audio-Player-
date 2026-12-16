package androidx.collection;

import androidx.media3.muxer.MuxerUtil;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\u0019\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b\u001a\u0019\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0006H\u0080\b¨\u0006\u0007"}, d2 = {"packFloats", "", "val1", "", "val2", "packInts", "", "collection"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PackingUtilsKt {
    public static final long packFloats(float r4, float r5) {
        long r3 = Float.floatToRawIntBits(r4);
        return (((long) Float.floatToRawIntBits(r5)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE) | (r3 << 32);
    }

    public static final long packInts(int r4, int r5) {
        long r3 = ((long) r4) << 32;
        return (((long) r5) & MuxerUtil.UNSIGNED_INT_MAX_VALUE) | r3;
    }
}
