package androidx.media3.common.text;

import android.text.Spannable;
import android.text.style.RelativeSizeSpan;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class SpanUtil {
    private SpanUtil() {
    }

    public static void addInheritedRelativeSizeSpan(Spannable r5, float r6, int r7, int r8, int r9) {
        RelativeSizeSpan[] r3 = (RelativeSizeSpan[]) r5.getSpans(r7, r8, RelativeSizeSpan.class);
        int r4 = r3.length;
        int r10 = 0;
    L3:
        if (r10 >= r4) goto L10;
        RelativeSizeSpan r11 = r3[r10];
        if (r5.getSpanStart(r11) > r7) goto L9;
        if (r5.getSpanEnd(r11) < r8) goto L9;
        r6 = r6 * r11.getSizeChange();
    L9:
        removeIfStartEndAndFlagsMatch(r5, r11, r7, r8, r9);
        r10 = r10 + 1;
        goto L3
    L10:
        r5.setSpan(new RelativeSizeSpan(r6), r7, r8, r9);
    }

    public static void addOrReplaceSpan(Spannable r4, Object r5, int r6, int r7, int r8) {
        Object[] r3 = r4.getSpans(r6, r7, r5.getClass());
        int r9 = r3.length;
        int r10 = 0;
    L3:
        if (r10 >= r9) goto L5;
        removeIfStartEndAndFlagsMatch(r4, r3[r10], r6, r7, r8);
        r10 = r10 + 1;
        goto L3
    L5:
        r4.setSpan(r5, r6, r7, r8);
    }

    private static void removeIfStartEndAndFlagsMatch(Spannable r3, Object r4, int r5, int r6, int r7) {
        if (r3.getSpanStart(r4) == r5) goto L5;
        return;
    L5:
        if (r3.getSpanEnd(r4) == r6) goto L7;
        return;
    L7:
        if (r3.getSpanFlags(r4) != r7) goto L12;
        r3.removeSpan(r4);
        return;
    }
}
