package androidx.media3.container;

import androidx.annotation.Nullable;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class DolbyVisionConfig {
    public final String codecs;
    public final int level;
    public final int profile;

    private DolbyVisionConfig(int r3, int r4, String r5) {
        this.profile = r3;
        this.level = r4;
        this.codecs = r5;
    }

    @Nullable
    public static DolbyVisionConfig parse(ParsableByteArray r6) {
        r6.skipBytes(2);
        int r3 = r6.readUnsignedByte();
        int r4 = r3 >> 1;
        int r7 = (r6.readUnsignedByte() >> 3) & 31;
        int r8 = r7 | ((r3 & 1) << 5);
        if (r4 == 4) goto L17;
        if (r4 == 5) goto L17;
        if (r4 == 7) goto L17;
        if (r4 == 8) goto L17;
        if (r4 != 9) goto L13;
        String r5 = "dvav";
    L18:
        StringBuilder r9 = new StringBuilder();
        r9.append(r5);
        String r10 = ".";
        if (r4 >= 10) goto L21;
        String r11 = ".0";
    L22:
        r9.append(r11);
        r9.append(r4);
        if (r8 >= 10) goto L25;
        r10 = ".0";
    L25:
        r9.append(r10);
        r9.append(r8);
        return new DolbyVisionConfig(r4, r8, r9.toString());
    L21:
        r11 = ".";
        goto L22
    L13:
        if (r4 != 10) goto L15;
        r5 = "dav1";
        goto L18
    L15:
        return null;
    L17:
        r5 = "dvhe";
        goto L18
    }
}
