package androidx.media3.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.LanguageFeatureSpan;
import androidx.media3.common.util.Assertions;
import com.google.common.base.Predicate;

/* JADX INFO: loaded from: classes2.dex */
final class SubtitleViewUtils {
    private SubtitleViewUtils() {
    }

    public static /* synthetic */ boolean a(Object r3) {
        if ((r3 instanceof AbsoluteSizeSpan) == false) goto L5;
        return true;
    L5:
        if ((r3 instanceof RelativeSizeSpan) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static /* synthetic */ boolean b(Object r3) {
        return !(r3 instanceof LanguageFeatureSpan);
    }

    public static void removeAllEmbeddedStyling(Cue.Builder r3) {
        r3.clearWindowColor();
        if ((r3.getText() instanceof Spanned) == true) goto L5;
    L8:
        removeEmbeddedFontSizes(r3);
        return;
    L5:
        if ((r3.getText() instanceof Spannable) == true) goto L7;
        r3.setText(SpannableString.valueOf(r3.getText()));
    L7:
        removeSpansIf((Spannable) Assertions.checkNotNull(r3.getText()), new p0());
        goto L8
    }

    public static void removeEmbeddedFontSizes(Cue.Builder r3) {
        r3.setTextSize(-3.4028235E38f, Integer.MIN_VALUE);
        if ((r3.getText() instanceof Spanned) == true) goto L5;
        return;
    L5:
        if ((r3.getText() instanceof Spannable) == true) goto L7;
        r3.setText(SpannableString.valueOf(r3.getText()));
    L7:
        removeSpansIf((Spannable) Assertions.checkNotNull(r3.getText()), new q0());
    }

    private static void removeSpansIf(Spannable r5, Predicate<Object> r6) {
        int r3 = 0;
        Object[] r4 = r5.getSpans(0, r5.length(), Object.class);
        int r7 = r4.length;
    L3:
        if (r3 >= r7) goto L8;
        Object r8 = r4[r3];
        if (r6.apply(r8) == false) goto L7;
        r5.removeSpan(r8);
    L7:
        r3 = r3 + 1;
        goto L3
    }

    public static float resolveTextSize(int r3, float r4, int r5, int r6) {
        if (r4 != (-3.4028235E38f)) goto L5;
        return -3.4028235E38f;
    L5:
        if (r3 != 0) goto L7;
        float r7 = r6;
    L14:
        return r4 * r7;
    L7:
        if (r3 != 1) goto L9;
        r7 = r5;
        goto L14
    L9:
        if (r3 == 2) goto L11;
        return -3.4028235E38f;
    L11:
        return r4;
    }
}
