package androidx.media3.common;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes2.dex */
public final class VideoSize {
    private static final int DEFAULT_HEIGHT = 0;
    private static final float DEFAULT_PIXEL_WIDTH_HEIGHT_RATIO = 1.0f;
    private static final int DEFAULT_WIDTH = 0;
    private static final String FIELD_HEIGHT = null;
    private static final String FIELD_PIXEL_WIDTH_HEIGHT_RATIO = null;
    private static final String FIELD_WIDTH = null;
    public static final VideoSize UNKNOWN = null;

    @IntRange(from = 0)
    public final int height;

    @FloatRange(from = 0.0d, fromInclusive = false)
    public final float pixelWidthHeightRatio;

    @IntRange(from = 0, to = 359)
    @Deprecated
    public final int unappliedRotationDegrees;

    @IntRange(from = 0)
    public final int width;

    static {
        UNKNOWN = new VideoSize(0, 0);
        FIELD_WIDTH = Util.intToStringMaxRadix(0);
        FIELD_HEIGHT = Util.intToStringMaxRadix(1);
        FIELD_PIXEL_WIDTH_HEIGHT_RATIO = Util.intToStringMaxRadix(3);
    }

    @UnstableApi
    public VideoSize(@IntRange(from = 0) int r3, @IntRange(from = 0) int r4) {
        this(r3, r4, 1.0f);
    }

    @UnstableApi
    public static VideoSize fromBundle(Bundle r4) {
        return new VideoSize(r4.getInt(FIELD_WIDTH, 0), r4.getInt(FIELD_HEIGHT, 0), r4.getFloat(FIELD_PIXEL_WIDTH_HEIGHT_RATIO, 1.0f));
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof VideoSize) == false) goto L14;
        VideoSize r6 = (VideoSize) r5;
        if (this.width != r6.width) goto L14;
        if (this.height != r6.height) goto L14;
        if (this.pixelWidthHeightRatio != r6.pixelWidthHeightRatio) goto L14;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        return ((((Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.width) * 31) + this.height) * 31) + Float.floatToRawIntBits(this.pixelWidthHeightRatio);
    }

    @UnstableApi
    public Bundle toBundle() {
        Bundle r3 = new Bundle();
        int r4 = this.width;
        if (r4 == 0) goto L5;
        r3.putInt(FIELD_WIDTH, r4);
    L5:
        int r5 = this.height;
        if (r5 == 0) goto L8;
        r3.putInt(FIELD_HEIGHT, r5);
    L8:
        float r6 = this.pixelWidthHeightRatio;
        if (r6 == 1.0f) goto L11;
        r3.putFloat(FIELD_PIXEL_WIDTH_HEIGHT_RATIO, r6);
    L11:
        return r3;
    }

    @UnstableApi
    public VideoSize(@IntRange(from = 0) int r3, @IntRange(from = 0) int r4, @FloatRange(from = 0.0d, fromInclusive = false) float r5) {
        this.width = r3;
        this.height = r4;
        this.unappliedRotationDegrees = 0;
        this.pixelWidthHeightRatio = r5;
    }

    @UnstableApi
    @Deprecated
    public VideoSize(@IntRange(from = 0) int r3, @IntRange(from = 0) int r4, @IntRange(from = 0, to = 359) int r5, @FloatRange(from = 0.0d, fromInclusive = false) float r6) {
        this(r3, r4, r6);
    }
}
