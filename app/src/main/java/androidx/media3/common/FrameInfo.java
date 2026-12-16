package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class FrameInfo {
    public final Format format;
    public final long offsetToAddUs;

    public FrameInfo(Format r6, long r7) {
        boolean r3 = false;
        if (r6.colorInfo == null) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.e(r4, "format colorInfo must be set");
        int r5 = r6.width;
        if (r5 <= 0) goto L9;
        boolean r8 = true;
    L10:
        Preconditions.g(r8, "format width must be positive, but is: %s", r5);
        int r9 = r6.height;
        if (r9 <= 0) goto L13;
        r3 = true;
    L13:
        Preconditions.g(r3, "format height must be positive, but is: %s", r9);
        this.format = r6;
        this.offsetToAddUs = r7;
        return;
    L9:
        r8 = false;
        goto L10
    L5:
        r4 = false;
        goto L6
    }
}
