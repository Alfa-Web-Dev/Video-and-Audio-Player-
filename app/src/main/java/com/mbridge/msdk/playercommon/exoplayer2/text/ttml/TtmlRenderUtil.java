package com.mbridge.msdk.playercommon.exoplayer2.text.ttml;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class TtmlRenderUtil {
    private TtmlRenderUtil() {
    }

    public static void applyStylesToSpan(SpannableStringBuilder r3, int r4, int r5, TtmlStyle r6) {
        if (r6.getStyle() == (-1)) goto L6;
        r3.setSpan(new StyleSpan(r6.getStyle()), r4, r5, 33);
    L6:
        if (r6.isLinethrough() == false) goto L9;
        r3.setSpan(new StrikethroughSpan(), r4, r5, 33);
    L9:
        if (r6.isUnderline() == false) goto L12;
        r3.setSpan(new UnderlineSpan(), r4, r5, 33);
    L12:
        if (r6.hasFontColor() == false) goto L15;
        r3.setSpan(new ForegroundColorSpan(r6.getFontColor()), r4, r5, 33);
    L15:
        if (r6.hasBackgroundColor() == false) goto L18;
        r3.setSpan(new BackgroundColorSpan(r6.getBackgroundColor()), r4, r5, 33);
    L18:
        if (r6.getFontFamily() == null) goto L21;
        r3.setSpan(new TypefaceSpan(r6.getFontFamily()), r4, r5, 33);
    L21:
        if (r6.getTextAlign() == null) goto L23;
        r3.setSpan(new AlignmentSpan.Standard(r6.getTextAlign()), r4, r5, 33);
    L23:
        int r7 = r6.getFontSizeUnit();
        if (r7 != 1) goto L26;
        r3.setSpan(new AbsoluteSizeSpan((int) r6.getFontSize(), true), r4, r5, 33);
        return;
    L26:
        if (r7 != 2) goto L28;
        r3.setSpan(new RelativeSizeSpan(r6.getFontSize()), r4, r5, 33);
        return;
    L28:
        if (r7 == 3) goto L30;
        return;
    L30:
        r3.setSpan(new RelativeSizeSpan(r6.getFontSize() / 100.0f), r4, r5, 33);
    }

    static String applyTextElementSpacePolicy(String r3) {
        return r3.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    static void endParagraph(SpannableStringBuilder r3) {
        int r4 = r3.length() - 1;
    L3:
        if (r4 < 0) goto L7;
        if (r3.charAt(r4) != ' ') goto L7;
        r4 = r4 - 1;
    L7:
        if (r4 >= 0) goto L9;
        return;
    L9:
        if (r3.charAt(r4) == '\n') goto L15;
        r3.append('\n');
        return;
    }

    public static TtmlStyle resolveStyle(TtmlStyle r3, String[] r4, Map<String, TtmlStyle> r5) {
        if (r3 != null) goto L6;
        if (r4 != null) goto L6;
        return null;
    L6:
        int r6 = 0;
        if (r3 == null) goto L9;
    L12:
        if (r3 == null) goto L14;
    L19:
        if (r3 == null) goto L25;
        if (r4 == null) goto L25;
        if (r4.length != 1) goto L25;
        return r3.chain(r5.get(r4[0]));
    L25:
        if (r3 == null) goto L32;
        if (r4 == null) goto L32;
        if (r4.length <= 1) goto L32;
        int r7 = r4.length;
    L30:
        if (r6 >= r7) goto L32;
        r3.chain(r5.get(r4[r6]));
        r6 = r6 + 1;
    L32:
        return r3;
    L14:
        if (r4.length <= 1) goto L19;
        TtmlStyle r8 = new TtmlStyle();
        int r9 = r4.length;
    L16:
        if (r6 >= r9) goto L18;
        r8.chain(r5.get(r4[r6]));
        r6 = r6 + 1;
        goto L16
    L18:
        return r8;
    L9:
        if (r4.length != 1) goto L12;
        return r5.get(r4[0]);
    }
}
