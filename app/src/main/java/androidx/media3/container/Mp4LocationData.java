package androidx.media3.container;

import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Floats;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Mp4LocationData implements Metadata.Entry {
    public final float latitude;
    public final float longitude;

    public Mp4LocationData(@FloatRange(from = -90.0d, to = 90.0d) float r3, @FloatRange(from = -180.0d, to = 180.0d) float r4) {
        if (r3 >= (-90.0f)) goto L5;
    L11:
        boolean r5 = false;
    L12:
        Preconditions.e(r5, "Invalid latitude or longitude");
        this.latitude = r3;
        this.longitude = r4;
        return;
    L5:
        if (r3 > 90.0f) goto L11;
        if (r4 < (-180.0f)) goto L11;
        if (r4 > 180.0f) goto L11;
        r5 = true;
        goto L12
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (Mp4LocationData.class != r5.getClass()) goto L15;
        Mp4LocationData r6 = (Mp4LocationData) r5;
        if (this.latitude != r6.latitude) goto L15;
        if (this.longitude != r6.longitude) goto L15;
        return true;
    }

    public int hashCode() {
        return ((527 + Floats.c(this.latitude)) * 31) + Floats.c(this.longitude);
    }

    public String toString() {
        return "xyz: latitude=" + this.latitude + ", longitude=" + this.longitude;
    }
}
