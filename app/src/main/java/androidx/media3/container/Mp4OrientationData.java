package androidx.media3.container;

import androidx.annotation.Nullable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Mp4OrientationData implements Metadata.Entry {
    public final int orientation;

    public Mp4OrientationData(int r3) {
        if (r3 != 0) goto L5;
    L12:
        boolean r4 = true;
    L13:
        Preconditions.e(r4, "Unsupported orientation");
        this.orientation = r3;
        return;
    L5:
        if (r3 == 90) goto L12;
        if (r3 == 180) goto L12;
        if (r3 == 270) goto L12;
        r4 = false;
        goto L13
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof Mp4OrientationData) == true) goto L9;
        return false;
    L9:
        if (this.orientation != ((Mp4OrientationData) r4).orientation) goto L11;
        return true;
    L11:
        return false;
    }

    public int hashCode() {
        return 527 + Integer.hashCode(this.orientation);
    }

    public String toString() {
        return "Orientation= " + this.orientation;
    }
}
