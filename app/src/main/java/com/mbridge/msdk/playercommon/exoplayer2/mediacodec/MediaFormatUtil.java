package com.mbridge.msdk.playercommon.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.video.ColorInfo;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public final class MediaFormatUtil {
    private MediaFormatUtil() {
    }

    public static void maybeSetByteBuffer(MediaFormat r3, String r4, @Nullable byte[] r5) {
        if (r5 == null) goto L5;
        r3.setByteBuffer(r4, ByteBuffer.wrap(r5));
        return;
    }

    public static void maybeSetColorInfo(MediaFormat r3, @Nullable ColorInfo r4) {
        if (r4 == null) goto L5;
        maybeSetInteger(r3, "color-transfer", r4.colorTransfer);
        maybeSetInteger(r3, "color-standard", r4.colorSpace);
        maybeSetInteger(r3, "color-range", r4.colorRange);
        maybeSetByteBuffer(r3, "hdr-static-info", r4.hdrStaticInfo);
        return;
    }

    public static void maybeSetFloat(MediaFormat r3, String r4, float r5) {
        if (r5 == (-1.0f)) goto L6;
        r3.setFloat(r4, r5);
        return;
    }

    public static void maybeSetInteger(MediaFormat r3, String r4, int r5) {
        if (r5 == (-1)) goto L6;
        r3.setInteger(r4, r5);
        return;
    }

    public static void setCsdBuffers(MediaFormat r3, List<byte[]> r4) {
        int r5 = 0;
    L4:
        if (r5 >= r4.size()) goto L6;
        r3.setByteBuffer("csd-" + r5, ByteBuffer.wrap(r4.get(r5)));
        r5 = r5 + 1;
        goto L4
    }

    public static void setString(MediaFormat r3, String r4, String r5) {
        r3.setString(r4, r5);
    }
}
