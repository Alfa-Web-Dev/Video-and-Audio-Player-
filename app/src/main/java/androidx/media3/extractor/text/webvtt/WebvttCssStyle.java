package androidx.media3.extractor.text.webvtt;

import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Ascii;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class WebvttCssStyle {
    public static final int FONT_SIZE_UNIT_EM = 2;
    public static final int FONT_SIZE_UNIT_PERCENT = 3;
    public static final int FONT_SIZE_UNIT_PIXEL = 1;
    private static final int OFF = 0;
    private static final int ON = 1;
    public static final int STYLE_BOLD = 1;
    public static final int STYLE_BOLD_ITALIC = 3;
    public static final int STYLE_ITALIC = 2;
    public static final int STYLE_NORMAL = 0;
    public static final int UNSPECIFIED = -1;
    private int backgroundColor;
    private int bold;
    private boolean combineUpright;

    @ColorInt
    private int fontColor;

    @Nullable
    private String fontFamily;
    private float fontSize;
    private int fontSizeUnit;
    private boolean hasBackgroundColor;
    private boolean hasFontColor;
    private int italic;
    private int linethrough;
    private int rubyPosition;
    private Set<String> targetClasses;
    private String targetId;
    private String targetTag;
    private String targetVoice;
    private int underline;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FontSizeUnit {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StyleFlags {
    }

    public WebvttCssStyle() {
        this.targetId = "";
        this.targetTag = "";
        this.targetClasses = Collections.EMPTY_SET;
        this.targetVoice = "";
        this.fontFamily = null;
        this.hasFontColor = false;
        this.hasBackgroundColor = false;
        this.linethrough = -1;
        this.underline = -1;
        this.bold = -1;
        this.italic = -1;
        this.fontSizeUnit = -1;
        this.rubyPosition = -1;
        this.combineUpright = false;
    }

    private static int updateScoreForMatch(int r3, String r4, @Nullable String r5, int r6) {
        if (r4.isEmpty() == false) goto L5;
    L12:
        return r3;
    L5:
        if (r3 == (-1)) goto L12;
        if (r4.equals(r5) == true) goto L10;
        return -1;
    L10:
        return r3 + r6;
    }

    public int getBackgroundColor() {
        if (this.hasBackgroundColor == false) goto L7;
        return this.backgroundColor;
    L7:
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean getCombineUpright() {
        return this.combineUpright;
    }

    public int getFontColor() {
        if (this.hasFontColor == false) goto L7;
        return this.fontColor;
    L7:
        throw new IllegalStateException("Font color not defined");
    }

    @Nullable
    public String getFontFamily() {
        return this.fontFamily;
    }

    public float getFontSize() {
        return this.fontSize;
    }

    public int getFontSizeUnit() {
        return this.fontSizeUnit;
    }

    public int getRubyPosition() {
        return this.rubyPosition;
    }

    public int getSpecificityScore(@Nullable String r4, @Nullable String r5, Set<String> r6, @Nullable String r7) {
        if (this.targetId.isEmpty() == true) goto L5;
    L12:
        int r8 = updateScoreForMatch(updateScoreForMatch(updateScoreForMatch(0, this.targetId, r4, 1073741824), this.targetTag, r5, 2), this.targetVoice, r7, 4);
        if (r8 != (-1)) goto L15;
    L19:
        return 0;
    L15:
        if (r6.containsAll(this.targetClasses) == false) goto L19;
        return r8 + (this.targetClasses.size() * 4);
    L5:
        if (this.targetTag.isEmpty() == false) goto L12;
        if (this.targetClasses.isEmpty() == false) goto L12;
        if (this.targetVoice.isEmpty() == false) goto L12;
        return TextUtils.isEmpty(r5) ? 1 : 0;
    }

    public int getStyle() {
        int r3 = this.bold;
        if (r3 == (-1)) goto L5;
    L7:
        int r4 = 0;
        if (r3 != 1) goto L10;
        int r5 = 1;
    L12:
        if (this.italic != 1) goto L15;
        r4 = 2;
    L15:
        return r5 | r4;
    L10:
        r5 = 0;
        goto L12
    L5:
        if (this.italic != (-1)) goto L7;
        return -1;
    }

    public boolean hasBackgroundColor() {
        return this.hasBackgroundColor;
    }

    public boolean hasFontColor() {
        return this.hasFontColor;
    }

    public boolean isLinethrough() {
        if (this.linethrough != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isUnderline() {
        if (this.underline != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @CanIgnoreReturnValue
    public WebvttCssStyle setBackgroundColor(int r3) {
        this.backgroundColor = r3;
        this.hasBackgroundColor = true;
        return this;
    }

    @CanIgnoreReturnValue
    public WebvttCssStyle setBold(boolean r3) {
        this.bold = r3 ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    public WebvttCssStyle setCombineUpright(boolean r3) {
        this.combineUpright = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public WebvttCssStyle setFontColor(int r3) {
        this.fontColor = r3;
        this.hasFontColor = true;
        return this;
    }

    @CanIgnoreReturnValue
    public WebvttCssStyle setFontFamily(@Nullable String r3) {
        if (r3 != null) goto L4;
        String r4 = null;
    L5:
        this.fontFamily = r4;
        return this;
    L4:
        r4 = Ascii.f(r3);
        goto L5
    }

    @CanIgnoreReturnValue
    public WebvttCssStyle setFontSize(float r3) {
        this.fontSize = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public WebvttCssStyle setFontSizeUnit(int r3) {
        this.fontSizeUnit = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public WebvttCssStyle setItalic(boolean r3) {
        this.italic = r3 ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    public WebvttCssStyle setLinethrough(boolean r3) {
        this.linethrough = r3 ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    public WebvttCssStyle setRubyPosition(int r3) {
        this.rubyPosition = r3;
        return this;
    }

    public void setTargetClasses(String[] r3) {
        this.targetClasses = new HashSet(Arrays.asList(r3));
    }

    public void setTargetId(String r3) {
        this.targetId = r3;
    }

    public void setTargetTagName(String r3) {
        this.targetTag = r3;
    }

    public void setTargetVoice(String r3) {
        this.targetVoice = r3;
    }

    @CanIgnoreReturnValue
    public WebvttCssStyle setUnderline(boolean r3) {
        this.underline = r3 ? 1 : 0;
        return this;
    }
}
