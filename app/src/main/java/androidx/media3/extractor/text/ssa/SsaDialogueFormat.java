package androidx.media3.extractor.text.ssa;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class SsaDialogueFormat {
    public final int endTimeIndex;
    public final int layerIndex;
    public final int length;
    public final int startTimeIndex;
    public final int styleIndex;
    public final int textIndex;

    private SsaDialogueFormat(int r3, int r4, int r5, int r6, int r7, int r8) {
        this.layerIndex = r3;
        this.startTimeIndex = r4;
        this.endTimeIndex = r5;
        this.styleIndex = r6;
        this.textIndex = r7;
        this.length = r8;
    }

    @Nullable
    public static SsaDialogueFormat fromFormatLine(String r10) {
        Preconditions.d(r10.startsWith("Format:"));
        String[] r11 = TextUtils.split(r10.substring(7), ",");
        int r4 = -1;
        int r5 = -1;
        int r6 = -1;
        int r7 = -1;
        int r8 = -1;
        int r3 = 0;
    L4:
        if (r3 >= r11.length) goto L36;
        String r9 = Ascii.f(r11[r3].trim());
        r9.getClass();
        switch(r9.hashCode()) {
            case 100571: goto L25;
            case 3556653: goto L21;
            case 102749521: goto L17;
            case 109757538: goto L13;
            case 109780401: goto L9;
            default: goto L7;
        };
    L7:
        byte r12 = -1;
    L28:
        switch(r12) {
            case 0: goto L34;
            case 1: goto L33;
            case 2: goto L32;
            case 3: goto L31;
            case 4: goto L30;
            default: goto L35;
        };
    L30:
        r7 = r3;
        goto L35
    L31:
        r5 = r3;
        goto L35
    L32:
        r4 = r3;
        goto L35
    L33:
        r8 = r3;
        goto L35
    L34:
        r6 = r3;
    L35:
        r3 = r3 + 1;
        goto L4
    L9:
        if (r9.equals("style") == false) goto L50;
        r12 = 4;
        goto L28
    L50:
        r12 = -1;
        goto L28
    L13:
        if (r9.equals("start") == false) goto L51;
        r12 = 3;
        goto L28
    L51:
        r12 = -1;
        goto L28
    L17:
        if (r9.equals("layer") == false) goto L52;
        r12 = 2;
        goto L28
    L52:
        r12 = -1;
        goto L28
    L21:
        if (r9.equals("text") == false) goto L53;
        r12 = 1;
        goto L28
    L53:
        r12 = -1;
        goto L28
    L25:
        if (r9.equals("end") == false) goto L54;
        r12 = 0;
        goto L28
    L54:
        r12 = -1;
        goto L28
    L36:
        if (r5 == (-1)) goto L41;
        if (r6 == (-1)) goto L55;
        if (r8 != (-1)) goto L40;
        return null;
    L40:
        return new SsaDialogueFormat(r4, r5, r6, r7, r8, r11.length);
    L55:
        return null;
    L41:
        return null;
    }
}
