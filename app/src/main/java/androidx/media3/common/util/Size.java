package androidx.media3.common.util;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Size {
    private static final String FIELD_HEIGHT = null;
    private static final String FIELD_WIDTH = null;
    public static final Size UNKNOWN = null;
    public static final Size ZERO = null;
    private final int height;
    private final int width;

    static {
        UNKNOWN = new Size(-1, -1);
        ZERO = new Size(0, 0);
        FIELD_WIDTH = Util.intToStringMaxRadix(0);
        FIELD_HEIGHT = Util.intToStringMaxRadix(1);
    }

    public Size(int r3, int r4) {
        if (r3 == (-1)) goto L5;
        if (r3 >= 0) goto L5;
    L8:
        boolean r5 = false;
    L10:
        Preconditions.d(r5);
        this.width = r3;
        this.height = r4;
        return;
    L5:
        if (r4 == (-1)) goto L9;
        if (r4 < 0) goto L8;
    L9:
        r5 = true;
        goto L10
    }

    @UnstableApi
    public static Size fromBundle(Bundle r3) {
        return new Size(r3.getInt(FIELD_WIDTH, -1), r3.getInt(FIELD_HEIGHT, -1));
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (this != r5) goto L9;
        return true;
    L9:
        if ((r5 instanceof Size) == false) goto L15;
        Size r6 = (Size) r5;
        if (this.width != r6.width) goto L15;
        if (this.height != r6.height) goto L15;
        return true;
    L15:
        return false;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int r3 = this.height;
        int r4 = this.width;
        int r5 = r4 << 16;
        return r3 ^ ((r4 >>> 16) | r5);
    }

    @UnstableApi
    public Bundle toBundle() {
        Bundle r3 = new Bundle();
        r3.putInt(FIELD_WIDTH, this.width);
        r3.putInt(FIELD_HEIGHT, this.height);
        return r3;
    }

    public String toString() {
        return this.width + "x" + this.height;
    }
}
