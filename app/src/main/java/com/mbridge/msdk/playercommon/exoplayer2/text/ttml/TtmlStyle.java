package com.mbridge.msdk.playercommon.exoplayer2.text.ttml;

import android.text.Layout;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
final class TtmlStyle {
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
    private int fontColor;
    private String fontFamily;
    private float fontSize;
    private int fontSizeUnit;
    private boolean hasBackgroundColor;
    private boolean hasFontColor;
    private String id;
    private TtmlStyle inheritableStyle;
    private int italic;
    private int linethrough;
    private Layout.Alignment textAlign;
    private int underline;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FontSizeUnit {
    }

    @Retention(RetentionPolicy.SOURCE)
    private @interface OptionalBoolean {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface StyleFlags {
    }

    public TtmlStyle() {
        this.linethrough = -1;
        this.underline = -1;
        this.bold = -1;
        this.italic = -1;
        this.fontSizeUnit = -1;
    }

    public TtmlStyle chain(TtmlStyle r3) {
        return inherit(r3, true);
    }

    public int getBackgroundColor() {
        if (this.hasBackgroundColor == false) goto L7;
        return this.backgroundColor;
    L7:
        throw new IllegalStateException("Background color has not been defined.");
    }

    public int getFontColor() {
        if (this.hasFontColor == false) goto L7;
        return this.fontColor;
    L7:
        throw new IllegalStateException("Font color has not been defined.");
    }

    public String getFontFamily() {
        return this.fontFamily;
    }

    public float getFontSize() {
        return this.fontSize;
    }

    public int getFontSizeUnit() {
        return this.fontSizeUnit;
    }

    public String getId() {
        return this.id;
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

    public Layout.Alignment getTextAlign() {
        return this.textAlign;
    }

    public boolean hasBackgroundColor() {
        return this.hasBackgroundColor;
    }

    public boolean hasFontColor() {
        return this.hasFontColor;
    }

    public TtmlStyle inherit(TtmlStyle r3) {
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

    public TtmlStyle setBackgroundColor(int r3) {
        this.backgroundColor = r3;
        this.hasBackgroundColor = true;
        return this;
    }

    public TtmlStyle setBold(boolean r3) {
        if (this.inheritableStyle != null) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkState(r4);
        this.bold = r3 ? 1 : 0;
        return this;
    L5:
        r4 = false;
        goto L6
    }

    public TtmlStyle setFontColor(int r3) {
        if (this.inheritableStyle != null) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkState(r4);
        this.fontColor = r3;
        this.hasFontColor = true;
        return this;
    L5:
        r4 = false;
        goto L6
    }

    public TtmlStyle setFontFamily(String r3) {
        if (this.inheritableStyle != null) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkState(r4);
        this.fontFamily = r3;
        return this;
    L5:
        r4 = false;
        goto L6
    }

    public TtmlStyle setFontSize(float r3) {
        this.fontSize = r3;
        return this;
    }

    public TtmlStyle setFontSizeUnit(int r3) {
        this.fontSizeUnit = r3;
        return this;
    }

    public TtmlStyle setId(String r3) {
        this.id = r3;
        return this;
    }

    public TtmlStyle setItalic(boolean r3) {
        if (this.inheritableStyle != null) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkState(r4);
        this.italic = r3 ? 1 : 0;
        return this;
    L5:
        r4 = false;
        goto L6
    }

    public TtmlStyle setLinethrough(boolean r3) {
        if (this.inheritableStyle != null) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkState(r4);
        this.linethrough = r3 ? 1 : 0;
        return this;
    L5:
        r4 = false;
        goto L6
    }

    public TtmlStyle setTextAlign(Layout.Alignment r3) {
        this.textAlign = r3;
        return this;
    }

    public TtmlStyle setUnderline(boolean r3) {
        if (this.inheritableStyle != null) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkState(r4);
        this.underline = r3 ? 1 : 0;
        return this;
    L5:
        r4 = false;
        goto L6
    }

    private TtmlStyle inherit(TtmlStyle r3, boolean r4) {
        if (r3 != null) goto L4;
    L35:
        return this;
    L4:
        if (this.hasFontColor == true) goto L9;
        if (r3.hasFontColor == false) goto L9;
        setFontColor(r3.fontColor);
    L9:
        if (this.bold != (-1)) goto L12;
        this.bold = r3.bold;
    L12:
        if (this.italic != (-1)) goto L15;
        this.italic = r3.italic;
    L15:
        if (this.fontFamily != null) goto L18;
        this.fontFamily = r3.fontFamily;
    L18:
        if (this.linethrough != (-1)) goto L21;
        this.linethrough = r3.linethrough;
    L21:
        if (this.underline != (-1)) goto L24;
        this.underline = r3.underline;
    L24:
        if (this.textAlign != null) goto L27;
        this.textAlign = r3.textAlign;
    L27:
        if (this.fontSizeUnit != (-1)) goto L29;
        this.fontSizeUnit = r3.fontSizeUnit;
        this.fontSize = r3.fontSize;
    L29:
        if (r4 == false) goto L35;
        if (this.hasBackgroundColor == true) goto L35;
        if (r3.hasBackgroundColor == false) goto L35;
        setBackgroundColor(r3.backgroundColor);
        goto L35
    }
}
