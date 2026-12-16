package com.mbridge.msdk.playercommon.exoplayer2.text.webvtt;

import android.text.Layout;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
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
    private int fontColor;
    private String fontFamily;
    private float fontSize;
    private int fontSizeUnit;
    private boolean hasBackgroundColor;
    private boolean hasFontColor;
    private int italic;
    private int linethrough;
    private List<String> targetClasses;
    private String targetId;
    private String targetTag;
    private String targetVoice;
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

    public WebvttCssStyle() {
        reset();
    }

    private static int updateScoreForMatch(int r3, String r4, String r5, int r6) {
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

    public void cascadeFrom(WebvttCssStyle r3) {
        if (r3.hasFontColor == false) goto L5;
        setFontColor(r3.fontColor);
    L5:
        int r4 = r3.bold;
        if (r4 == (-1)) goto L8;
        this.bold = r4;
    L8:
        int r5 = r3.italic;
        if (r5 == (-1)) goto L11;
        this.italic = r5;
    L11:
        String r6 = r3.fontFamily;
        if (r6 == null) goto L15;
        this.fontFamily = r6;
    L15:
        if (this.linethrough != (-1)) goto L18;
        this.linethrough = r3.linethrough;
    L18:
        if (this.underline != (-1)) goto L21;
        this.underline = r3.underline;
    L21:
        if (this.textAlign != null) goto L24;
        this.textAlign = r3.textAlign;
    L24:
        if (this.fontSizeUnit != (-1)) goto L27;
        this.fontSizeUnit = r3.fontSizeUnit;
        this.fontSize = r3.fontSize;
    L27:
        if (r3.hasBackgroundColor == false) goto L30;
        setBackgroundColor(r3.backgroundColor);
        return;
    }

    public int getBackgroundColor() {
        if (this.hasBackgroundColor == false) goto L7;
        return this.backgroundColor;
    L7:
        throw new IllegalStateException("Background color not defined.");
    }

    public int getFontColor() {
        if (this.hasFontColor == false) goto L7;
        return this.fontColor;
    L7:
        throw new IllegalStateException("Font color not defined");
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

    public int getSpecificityScore(String r4, String r5, String[] r6, String r7) {
        if (this.targetId.isEmpty() == true) goto L5;
    L12:
        int r8 = updateScoreForMatch(updateScoreForMatch(updateScoreForMatch(0, this.targetId, r4, 1073741824), this.targetTag, r5, 2), this.targetVoice, r7, 4);
        if (r8 != (-1)) goto L15;
    L19:
        return 0;
    L15:
        if (Arrays.asList(r6).containsAll(this.targetClasses) == false) goto L19;
        return r8 + (this.targetClasses.size() * 4);
    L5:
        if (this.targetTag.isEmpty() == false) goto L12;
        if (this.targetClasses.isEmpty() == false) goto L12;
        if (this.targetVoice.isEmpty() == false) goto L12;
        return r5.isEmpty() ? 1 : 0;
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

    public void reset() {
        this.targetId = "";
        this.targetTag = "";
        this.targetClasses = Collections.EMPTY_LIST;
        this.targetVoice = "";
        this.fontFamily = null;
        this.hasFontColor = false;
        this.hasBackgroundColor = false;
        this.linethrough = -1;
        this.underline = -1;
        this.bold = -1;
        this.italic = -1;
        this.fontSizeUnit = -1;
        this.textAlign = null;
    }

    public WebvttCssStyle setBackgroundColor(int r3) {
        this.backgroundColor = r3;
        this.hasBackgroundColor = true;
        return this;
    }

    public WebvttCssStyle setBold(boolean r3) {
        this.bold = r3 ? 1 : 0;
        return this;
    }

    public WebvttCssStyle setFontColor(int r3) {
        this.fontColor = r3;
        this.hasFontColor = true;
        return this;
    }

    public WebvttCssStyle setFontFamily(String r3) {
        this.fontFamily = Util.toLowerInvariant(r3);
        return this;
    }

    public WebvttCssStyle setFontSize(float r3) {
        this.fontSize = r3;
        return this;
    }

    public WebvttCssStyle setFontSizeUnit(short r3) {
        this.fontSizeUnit = r3;
        return this;
    }

    public WebvttCssStyle setItalic(boolean r3) {
        this.italic = r3 ? 1 : 0;
        return this;
    }

    public WebvttCssStyle setLinethrough(boolean r3) {
        this.linethrough = r3 ? 1 : 0;
        return this;
    }

    public void setTargetClasses(String[] r3) {
        this.targetClasses = Arrays.asList(r3);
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

    public WebvttCssStyle setTextAlign(Layout.Alignment r3) {
        this.textAlign = r3;
        return this;
    }

    public WebvttCssStyle setUnderline(boolean r3) {
        this.underline = r3 ? 1 : 0;
        return this;
    }
}
