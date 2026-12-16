package androidx.media3.common;

import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class SurfaceInfo {
    public final int height;
    public final boolean isEncoderInputSurface;
    public final int orientationDegrees;
    public final Surface surface;
    public final int width;

    public SurfaceInfo(Surface r3, int r4, int r5) {
        this(r3, r4, r5, 0);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SurfaceInfo) == true) goto L8;
        return false;
    L8:
        SurfaceInfo r6 = (SurfaceInfo) r5;
        if (this.width == r6.width) goto L11;
    L19:
        return false;
    L11:
        if (this.height != r6.height) goto L19;
        if (this.orientationDegrees != r6.orientationDegrees) goto L19;
        if (this.isEncoderInputSurface != r6.isEncoderInputSurface) goto L19;
        if (this.surface.equals(r6.surface) == false) goto L19;
        return true;
    }

    public int hashCode() {
        return (((((((this.surface.hashCode() * 31) + this.width) * 31) + this.height) * 31) + this.orientationDegrees) * 31) + (this.isEncoderInputSurface ? 1 : 0);
    }

    public SurfaceInfo(Surface r7, int r8, int r9, int r10) {
        this(r7, r8, r9, r10, false);
    }

    public SurfaceInfo(Surface r3, int r4, int r5, int r6, boolean r7) {
        if (r6 != 0) goto L5;
    L12:
        boolean r8 = true;
    L13:
        Preconditions.e(r8, "orientationDegrees must be 0, 90, 180, or 270");
        this.surface = r3;
        this.width = r4;
        this.height = r5;
        this.orientationDegrees = r6;
        this.isEncoderInputSurface = r7;
        return;
    L5:
        if (r6 == 90) goto L12;
        if (r6 == 180) goto L12;
        if (r6 == 270) goto L12;
        r8 = false;
        goto L13
    }
}
