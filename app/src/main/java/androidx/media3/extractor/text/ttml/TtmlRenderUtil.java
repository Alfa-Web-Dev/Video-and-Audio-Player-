package androidx.media3.extractor.text.ttml;

import android.annotation.SuppressLint;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import androidx.media3.common.text.HorizontalTextInVerticalContextSpan;
import androidx.media3.common.text.RubySpan;
import androidx.media3.common.text.SpanUtil;
import androidx.media3.common.text.TextEmphasisSpan;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class TtmlRenderUtil {
    private static final String TAG = "TtmlRenderUtil";

    private TtmlRenderUtil() {
    }

    @SuppressLint({"WrongConstant"})
    public static void applyStylesToSpan(Spannable r8, int r9, int r10, TtmlStyle r11, @Nullable TtmlNode r12, Map<String, TtmlStyle> r13, int r14) {
        if (r11.getStyle() == (-1)) goto L6;
        r8.setSpan(new StyleSpan(r11.getStyle()), r9, r10, 33);
    L6:
        if (r11.isLinethrough() == false) goto L9;
        r8.setSpan(new StrikethroughSpan(), r9, r10, 33);
    L9:
        if (r11.isUnderline() == false) goto L12;
        r8.setSpan(new UnderlineSpan(), r9, r10, 33);
    L12:
        if (r11.hasFontColor() == false) goto L15;
        SpanUtil.addOrReplaceSpan(r8, new ForegroundColorSpan(r11.getFontColor()), r9, r10, 33);
    L15:
        if (r11.hasBackgroundColor() == false) goto L18;
        SpanUtil.addOrReplaceSpan(r8, new BackgroundColorSpan(r11.getBackgroundColor()), r9, r10, 33);
    L18:
        if (r11.getFontFamily() == null) goto L21;
        SpanUtil.addOrReplaceSpan(r8, new TypefaceSpan(r11.getFontFamily()), r9, r10, 33);
    L21:
        if (r11.getTextEmphasis() == null) goto L35;
        TextEmphasis r3 = (TextEmphasis) Preconditions.t(r11.getTextEmphasis());
        int r6 = r3.markShape;
        if (r6 != (-1)) goto L30;
        if (r14 == 2) goto L28;
        if (r14 == 1) goto L28;
        r6 = 1;
    L29:
        int r15 = 1;
    L31:
        int r4 = r3.position;
        if (r4 != (-2)) goto L34;
        r4 = 1;
    L34:
        SpanUtil.addOrReplaceSpan(r8, new TextEmphasisSpan(r6, r15, r4), r9, r10, 33);
    L28:
        r6 = 3;
        goto L29
    L30:
        r15 = r3.markFill;
    L35:
        int r16 = r11.getRubyType();
        if (r16 == 2) goto L42;
        if (r16 != 3) goto L39;
    L41:
        r8.setSpan(new DeleteTextSpan(), r9, r10, 33);
    L63:
        if (r11.getTextCombine() == false) goto L65;
        SpanUtil.addOrReplaceSpan(r8, new HorizontalTextInVerticalContextSpan(), r9, r10, 33);
    L65:
        int r17 = r11.getFontSizeUnit();
        if (r17 == 1) goto L74;
        if (r17 == 2) goto L72;
        if (r17 == 3) goto L70;
        return;
    L70:
        SpanUtil.addInheritedRelativeSizeSpan(r8, r11.getFontSize() / 100.0f, r9, r10, 33);
        return;
    L72:
        SpanUtil.addOrReplaceSpan(r8, new RelativeSizeSpan(r11.getFontSize()), r9, r10, 33);
        return;
    L74:
        SpanUtil.addOrReplaceSpan(r8, new AbsoluteSizeSpan((int) r11.getFontSize(), true), r9, r10, 33);
        return;
    L39:
        if (r16 == 4) goto L41;
    L42:
        TtmlNode r18 = findRubyContainerNode(r12, r13);
        if (r18 == null) goto L63;
        TtmlNode r19 = findRubyTextNode(r18, r13);
        if (r19 == null) goto L63;
        if (r19.getChildCount() == 1) goto L51;
    L61:
        Log.i(TAG, "Skipping rubyText node without exactly one text child.");
        goto L63
    L51:
        if (r19.getChild(0).text == null) goto L61;
        String r5 = (String) Util.castNonNull(r19.getChild(0).text);
        TtmlStyle r110 = resolveStyle(r19.style, r19.getStyleIds(), r13);
        if (r110 == null) goto L55;
        int r111 = r110.getRubyPosition();
    L56:
        if (r111 != (-1)) goto L60;
        TtmlStyle r112 = resolveStyle(r18.style, r18.getStyleIds(), r13);
        if (r112 == null) goto L60;
        r111 = r112.getRubyPosition();
    L60:
        r8.setSpan(new RubySpan(r5, r111), r9, r10, 33);
        goto L63
    L55:
        r111 = -1;
        goto L56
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

    @Nullable
    private static TtmlNode findRubyContainerNode(@Nullable TtmlNode r3, Map<String, TtmlStyle> r4) {
    L2:
        if (r3 == null) goto L9;
        TtmlStyle r5 = resolveStyle(r3.style, r3.getStyleIds(), r4);
        if (r5 == null) goto L8;
        if (r5.getRubyType() != 1) goto L8;
        return r3;
    L8:
        r3 = r3.parent;
        goto L2
    L9:
        return null;
    }

    @Nullable
    private static TtmlNode findRubyTextNode(TtmlNode r3, Map<String, TtmlStyle> r4) {
        ArrayDeque r5 = new ArrayDeque();
        r5.push(r3);
    L4:
        if (r5.isEmpty() == true) goto L13;
        TtmlNode r6 = (TtmlNode) r5.pop();
        TtmlStyle r7 = resolveStyle(r6.style, r6.getStyleIds(), r4);
        if (r7 != null) goto L8;
    L10:
        int r8 = r6.getChildCount() - 1;
    L11:
        if (r8 < 0) goto L4;
        r5.push(r6.getChild(r8));
        r8 = r8 - 1;
        goto L11
    L8:
        if (r7.getRubyType() != 3) goto L10;
        return r6;
    L13:
        return null;
    }

    @Nullable
    public static TtmlStyle resolveStyle(@Nullable TtmlStyle r3, @Nullable String[] r4, Map<String, TtmlStyle> r5) {
        int r6 = 0;
        if (r3 != null) goto L17;
        if (r4 != null) goto L8;
        return null;
    L8:
        if (r4.length != 1) goto L12;
        return r5.get(r4[0]);
    L12:
        if (r4.length <= 1) goto L28;
        TtmlStyle r7 = new TtmlStyle();
        int r8 = r4.length;
    L14:
        if (r6 >= r8) goto L16;
        r7.chain(r5.get(r4[r6]));
        r6 = r6 + 1;
        goto L14
    L16:
        return r7;
    L28:
        return r3;
    L17:
        if (r4 != null) goto L19;
    L22:
        if (r4 == null) goto L28;
        if (r4.length <= 1) goto L28;
        int r9 = r4.length;
    L26:
        if (r6 >= r9) goto L28;
        r3.chain(r5.get(r4[r6]));
        r6 = r6 + 1;
        goto L26
    L19:
        if (r4.length != 1) goto L22;
        return r3.chain(r5.get(r4[0]));
    }
}
