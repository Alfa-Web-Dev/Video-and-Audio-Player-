package androidx.media3.extractor.text.ttml;

import android.text.Layout;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
final class TtmlStyle {
    public static final int FONT_SIZE_UNIT_EM = 2;
    public static final int FONT_SIZE_UNIT_PERCENT = 3;
    public static final int FONT_SIZE_UNIT_PIXEL = 1;
    private static final int OFF = 0;
    private static final int ON = 1;
    public static final int RUBY_TYPE_BASE = 2;
    public static final int RUBY_TYPE_CONTAINER = 1;
    public static final int RUBY_TYPE_DELIMITER = 4;
    public static final int RUBY_TYPE_TEXT = 3;
    public static final int STYLE_BOLD = 1;
    public static final int STYLE_BOLD_ITALIC = 3;
    public static final int STYLE_ITALIC = 2;
    public static final int STYLE_NORMAL = 0;
    public static final int UNSPECIFIED = -1;
    public static final float UNSPECIFIED_SHEAR = Float.MAX_VALUE;
    private int backgroundColor;
    private int bold;

    @Nullable
    private String extent;
    private int fontColor;

    @Nullable
    private String fontFamily;
    private float fontSize;
    private int fontSizeUnit;
    private boolean hasBackgroundColor;
    private boolean hasFontColor;

    @Nullable
    private String id;
    private int italic;
    private int linethrough;

    @Nullable
    private Layout.Alignment multiRowAlign;

    @Nullable
    private String origin;
    private int rubyPosition;
    private int rubyType;
    private float shearPercentage;

    @Nullable
    private Layout.Alignment textAlign;
    private int textCombine;

    @Nullable
    private TextEmphasis textEmphasis;
    private int underline;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FontSizeUnit {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RubyType {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StyleFlags {
    }

    public TtmlStyle() {
        this.linethrough = -1;
        this.underline = -1;
        this.bold = -1;
        this.italic = -1;
        this.fontSizeUnit = -1;
        this.rubyType = -1;
        this.rubyPosition = -1;
        this.textCombine = -1;
        this.shearPercentage = Float.MAX_VALUE;
    }

    @CanIgnoreReturnValue
    public TtmlStyle chain(@Nullable TtmlStyle r3) {
        return inherit(r3, true);
    }

    public int getBackgroundColor() {
        if (this.hasBackgroundColor == false) goto L7;
        return this.backgroundColor;
    L7:
        throw new IllegalStateException("Background color has not been defined.");
    }

    @Nullable
    public String getExtent() {
        return this.extent;
    }

    public int getFontColor() {
        if (this.hasFontColor == false) goto L7;
        return this.fontColor;
    L7:
        throw new IllegalStateException("Font color has not been defined.");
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

    @Nullable
    public String getId() {
        return this.id;
    }

    @Nullable
    public Layout.Alignment getMultiRowAlign() {
        return this.multiRowAlign;
    }

    @Nullable
    public String getOrigin() {
        return this.origin;
    }

    public int getRubyPosition() {
        return this.rubyPosition;
    }

    public int getRubyType() {
        return this.rubyType;
    }

    public float getShearPercentage() {
        return this.shearPercentage;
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

    @Nullable
    public Layout.Alignment getTextAlign() {
        return this.textAlign;
    }

    public boolean getTextCombine() {
        if (this.textCombine != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Nullable
    public TextEmphasis getTextEmphasis() {
        return this.textEmphasis;
    }

    public boolean hasBackgroundColor() {
        return this.hasBackgroundColor;
    }

    public boolean hasFontColor() {
        return this.hasFontColor;
    }

    @CanIgnoreReturnValue
    public TtmlStyle inherit(@Nullable TtmlStyle r3) {
        return inherit(r3, false);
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
    public TtmlStyle setBackgroundColor(int r3) {
        this.backgroundColor = r3;
        this.hasBackgroundColor = true;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setBold(boolean r3) {
        this.bold = r3 ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setExtent(@Nullable String r3) {
        this.extent = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setFontColor(int r3) {
        this.fontColor = r3;
        this.hasFontColor = true;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setFontFamily(@Nullable String r3) {
        this.fontFamily = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setFontSize(float r3) {
        this.fontSize = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setFontSizeUnit(int r3) {
        this.fontSizeUnit = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setId(@Nullable String r3) {
        this.id = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setItalic(boolean r3) {
        this.italic = r3 ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setLinethrough(boolean r3) {
        this.linethrough = r3 ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setMultiRowAlign(@Nullable Layout.Alignment r3) {
        this.multiRowAlign = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setOrigin(@Nullable String r3) {
        this.origin = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setRubyPosition(int r3) {
        this.rubyPosition = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setRubyType(int r3) {
        this.rubyType = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setShearPercentage(float r3) {
        this.shearPercentage = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setTextAlign(@Nullable Layout.Alignment r3) {
        this.textAlign = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setTextCombine(boolean r3) {
        this.textCombine = r3 ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setTextEmphasis(@Nullable TextEmphasis r3) {
        this.textEmphasis = r3;
        return this;
    }

    @CanIgnoreReturnValue
    public TtmlStyle setUnderline(boolean r3) {
        this.underline = r3 ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    private TtmlStyle inherit(@Nullable TtmlStyle r4, boolean r5) {
        if (r4 != null) goto L4;
    L68:
        return this;
    L4:
        if (this.hasFontColor == true) goto L9;
        if (r4.hasFontColor == false) goto L9;
        setFontColor(r4.fontColor);
    L9:
        if (this.bold != (-1)) goto L12;
        this.bold = r4.bold;
    L12:
        if (this.italic != (-1)) goto L15;
        this.italic = r4.italic;
    L15:
        if (this.fontFamily != null) goto L20;
        String r3 = r4.fontFamily;
        if (r3 == null) goto L20;
        this.fontFamily = r3;
    L20:
        if (this.linethrough != (-1)) goto L23;
        this.linethrough = r4.linethrough;
    L23:
        if (this.underline != (-1)) goto L26;
        this.underline = r4.underline;
    L26:
        if (this.rubyPosition != (-1)) goto L29;
        this.rubyPosition = r4.rubyPosition;
    L29:
        if (this.textAlign != null) goto L34;
        Layout.Alignment r6 = r4.textAlign;
        if (r6 == null) goto L34;
        this.textAlign = r6;
    L34:
        if (this.multiRowAlign != null) goto L39;
        Layout.Alignment r7 = r4.multiRowAlign;
        if (r7 == null) goto L39;
        this.multiRowAlign = r7;
    L39:
        if (this.textCombine != (-1)) goto L42;
        this.textCombine = r4.textCombine;
    L42:
        if (this.fontSizeUnit != (-1)) goto L45;
        this.fontSizeUnit = r4.fontSizeUnit;
        this.fontSize = r4.fontSize;
    L45:
        if (this.textEmphasis != null) goto L48;
        this.textEmphasis = r4.textEmphasis;
    L48:
        if (this.shearPercentage != Float.MAX_VALUE) goto L51;
        this.shearPercentage = r4.shearPercentage;
    L51:
        if (this.origin != null) goto L54;
        this.origin = r4.origin;
    L54:
        if (this.extent != null) goto L56;
        this.extent = r4.extent;
    L56:
        if (r5 == true) goto L58;
    L62:
        if (r5 == false) goto L68;
        if (this.rubyType != (-1)) goto L68;
        int r8 = r4.rubyType;
        if (r8 == (-1)) goto L68;
        this.rubyType = r8;
        goto L68
    L58:
        if (this.hasBackgroundColor == true) goto L62;
        if (r4.hasBackgroundColor == false) goto L62;
        setBackgroundColor(r4.backgroundColor);
        goto L62
    }
}
