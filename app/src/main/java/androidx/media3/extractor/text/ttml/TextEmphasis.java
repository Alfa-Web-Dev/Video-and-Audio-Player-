package androidx.media3.extractor.text.ttml;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.Sets;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class TextEmphasis {
    private static final ImmutableSet<String> MARK_FILL_VALUES = null;
    public static final int MARK_SHAPE_AUTO = -1;
    private static final ImmutableSet<String> MARK_SHAPE_VALUES = null;
    public static final int POSITION_OUTSIDE = -2;
    private static final ImmutableSet<String> POSITION_VALUES = null;
    private static final ImmutableSet<String> SINGLE_STYLE_VALUES = null;
    private static final Pattern WHITESPACE_PATTERN = null;
    public final int markFill;
    public final int markShape;
    public final int position;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Position {
    }

    static {
        WHITESPACE_PATTERN = Pattern.compile("\\s+");
        SINGLE_STYLE_VALUES = ImmutableSet.H("auto", "none");
        MARK_SHAPE_VALUES = ImmutableSet.I(TtmlNode.TEXT_EMPHASIS_MARK_DOT, TtmlNode.TEXT_EMPHASIS_MARK_SESAME, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
        MARK_FILL_VALUES = ImmutableSet.H(TtmlNode.TEXT_EMPHASIS_MARK_FILLED, TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
        POSITION_VALUES = ImmutableSet.I(TtmlNode.ANNOTATION_POSITION_AFTER, TtmlNode.ANNOTATION_POSITION_BEFORE, TtmlNode.ANNOTATION_POSITION_OUTSIDE);
    }

    private TextEmphasis(int r3, int r4, int r5) {
        this.markShape = r3;
        this.markFill = r4;
        this.position = r5;
    }

    @Nullable
    public static TextEmphasis parse(@Nullable String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r4 = Ascii.f(r3.trim());
        if (r4.isEmpty() == false) goto L9;
        return null;
    L9:
        return parseWords(ImmutableSet.A(TextUtils.split(r4, WHITESPACE_PATTERN)));
    }

    private static TextEmphasis parseWords(ImmutableSet<String> r7) {
        String r3 = (String) Iterables.i(Sets.g(POSITION_VALUES, r7), TtmlNode.ANNOTATION_POSITION_OUTSIDE);
        int r4 = r3.hashCode();
        int r5 = 1;
        if (r4 != (-1392885889)) goto L5;
        r3.equals(TtmlNode.ANNOTATION_POSITION_BEFORE);
    L16:
        int r6 = 1;
    L17:
        Sets.SetView r8 = Sets.g(SINGLE_STYLE_VALUES, r7);
        int r9 = -1;
        if (r8.isEmpty() == true) goto L30;
        String r10 = (String) r8.iterator().next();
        int r11 = r10.hashCode();
        if (r11 != 3005871) goto L22;
        r10.equals("auto");
    L29:
        return new TextEmphasis(r9, 0, r6);
    L22:
        if (r11 != 3387192) goto L29;
        if (r10.equals("none") == false) goto L29;
        r9 = 0;
        goto L29
    L30:
        Sets.SetView r12 = Sets.g(MARK_FILL_VALUES, r7);
        Sets.SetView r13 = Sets.g(MARK_SHAPE_VALUES, r7);
        if (r12.isEmpty() == true) goto L33;
    L36:
        String r14 = (String) Iterables.i(r12, TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
        int r15 = r14.hashCode();
        if (r15 != (-1274499742)) goto L39;
        r14.equals(TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
    L45:
        int r16 = 1;
    L46:
        String r17 = (String) Iterables.i(r13, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
        int r18 = r17.hashCode();
        if (r18 != (-1360216880)) goto L49;
        r17.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
    L61:
        return new TextEmphasis(r5, r16, r6);
    L49:
        if (r18 == (-905816648)) goto L57;
        if (r18 != 99657) goto L61;
        if (r17.equals(TtmlNode.TEXT_EMPHASIS_MARK_DOT) == false) goto L61;
        r5 = 2;
        goto L61
    L57:
        if (r17.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME) == false) goto L61;
        r5 = 3;
        goto L61
    L39:
        if (r15 != 3417674) goto L45;
        if (r14.equals(TtmlNode.TEXT_EMPHASIS_MARK_OPEN) == false) goto L45;
        r16 = 2;
        goto L46
    L33:
        if (r13.isEmpty() == false) goto L36;
        return new TextEmphasis(-1, 0, r6);
    L5:
        if (r4 == (-1106037339)) goto L13;
        if (r4 != 92734940) goto L16;
        if (r3.equals(TtmlNode.ANNOTATION_POSITION_AFTER) == false) goto L16;
        r6 = 2;
        goto L17
    L13:
        if (r3.equals(TtmlNode.ANNOTATION_POSITION_OUTSIDE) == false) goto L16;
        r6 = -2;
        goto L17
    }
}
