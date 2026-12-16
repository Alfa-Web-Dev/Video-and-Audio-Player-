package androidx.media3.common.util;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class GlRect {
    public int bottom;
    public int left;
    public int right;
    public int top;

    public GlRect(int r3, int r4) {
        this(0, 0, r3, r4);
    }

    public GlRect(int r3, int r4, int r5, int r6) {
        if (r3 > r5) goto L6;
        if (r4 > r6) goto L6;
        boolean r7 = true;
    L7:
        Preconditions.d(r7);
        this.left = r3;
        this.bottom = r4;
        this.right = r5;
        this.top = r6;
        return;
    L6:
        r7 = false;
        goto L7
    }
}
