package com.google.android.gms.common.images;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class Size {
    private final int zaa;
    private final int zab;

    public Size(int r3, int r4) {
        this.zaa = r3;
        this.zab = r4;
    }

    @NonNull
    public static Size parseSize(@NonNull String r3) throws NumberFormatException {
        if (r3 == null) goto L14;
        int r4 = r3.indexOf(42);
        if (r4 >= 0) goto L6;
        r4 = r3.indexOf(AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL);
    L6:
        if (r4 < 0) goto L12;
        return new Size(Integer.parseInt(r3.substring(0, r4)), Integer.parseInt(r3.substring(r4 + 1)));
    L10:
        throw zaa(r3);
    L12:
        throw zaa(r3);
    L14:
        throw new IllegalArgumentException("string must not be null");
    }

    private static NumberFormatException zaa(String r3) {
        StringBuilder r4 = new StringBuilder(r3.length() + 16);
        r4.append("Invalid Size: \"");
        r4.append(r3);
        r4.append("\"");
        throw new NumberFormatException(r4.toString());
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
        if (this.zaa != r6.zaa) goto L15;
        if (this.zab != r6.zab) goto L15;
        return true;
    L15:
        return false;
    }

    public int getHeight() {
        return this.zab;
    }

    public int getWidth() {
        return this.zaa;
    }

    public int hashCode() {
        int r3 = this.zaa;
        int r4 = r3 << 16;
        int r5 = (r3 >>> 16) | r4;
        return r5 ^ this.zab;
    }

    @NonNull
    public String toString() {
        int r3 = this.zaa;
        int r4 = String.valueOf(r3).length();
        int r5 = this.zab;
        int r6 = r4 + 1;
        StringBuilder r7 = new StringBuilder(r6 + String.valueOf(r5).length());
        r7.append(r3);
        r7.append("x");
        r7.append(r5);
        return r7.toString();
    }
}
