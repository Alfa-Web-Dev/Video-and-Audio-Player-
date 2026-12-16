package com.mbridge.msdk.playercommon.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.ColorParser;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
final class CssParser {
    private static final String BLOCK_END = "}";
    private static final String BLOCK_START = "{";
    private static final String PROPERTY_BGCOLOR = "background-color";
    private static final String PROPERTY_FONT_FAMILY = "font-family";
    private static final String PROPERTY_FONT_STYLE = "font-style";
    private static final String PROPERTY_FONT_WEIGHT = "font-weight";
    private static final String PROPERTY_TEXT_DECORATION = "text-decoration";
    private static final String VALUE_BOLD = "bold";
    private static final String VALUE_ITALIC = "italic";
    private static final String VALUE_UNDERLINE = "underline";
    private static final Pattern VOICE_NAME_PATTERN = null;
    private final StringBuilder stringBuilder;
    private final ParsableByteArray styleInput;

    static {
        VOICE_NAME_PATTERN = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    }

    public CssParser() {
        this.styleInput = new ParsableByteArray();
        this.stringBuilder = new StringBuilder();
    }

    private void applySelectorToStyle(WebvttCssStyle r7, String r8) {
        if ("".equals(r8) == true) goto L20;
        int r3 = r8.indexOf(91);
        if (r3 == (-1)) goto L11;
        Matcher r4 = VOICE_NAME_PATTERN.matcher(r8.substring(r3));
        if (r4.matches() == false) goto L10;
        r7.setTargetVoice(r4.group(1));
    L10:
        r8 = r8.substring(0, r3);
    L11:
        String[] r9 = Util.split(r8, "\\.");
        String r5 = r9[0];
        int r6 = r5.indexOf(35);
        if (r6 == (-1)) goto L14;
        r7.setTargetTagName(r5.substring(0, r6));
        r7.setTargetId(r5.substring(r6 + 1));
    L16:
        if (r9.length <= 1) goto L19;
        r7.setTargetClasses((String[]) Arrays.copyOfRange(r9, 1, r9.length));
        return;
    L19:
        return;
    L14:
        r7.setTargetTagName(r5);
        goto L16
    }

    private static boolean maybeSkipComment(ParsableByteArray r7) {
        int r3 = r7.getPosition();
        int r4 = r7.limit();
        byte[] r5 = r7.data;
        if ((r3 + 2) > r4) goto L18;
        int r6 = r3 + 1;
        if (r5[r3] != 47) goto L27;
        int r8 = r3 + 2;
        if (r5[r6] != 42) goto L28;
    L8:
        int r9 = r8 + 1;
        if (r9 >= r4) goto L16;
        if (((char) r5[r8]) != '*') goto L15;
        if (((char) r5[r9]) != '/') goto L15;
        r4 = r8 + 2;
        r8 = r4;
    L15:
        r8 = r9;
        goto L8
    L16:
        r7.skipBytes(r4 - r7.getPosition());
        return true;
    L28:
        return false;
    L27:
        return false;
    L18:
        return false;
    }

    private static boolean maybeSkipWhitespace(ParsableByteArray r3) {
        char r4 = peekCharAtPosition(r3, r3.getPosition());
        if (r4 != '\t') goto L5;
    L14:
        r3.skipBytes(1);
        return true;
    L5:
        if (r4 == '\n') goto L14;
        if (r4 == '\f') goto L14;
        if (r4 == '\r') goto L14;
        if (r4 == ' ') goto L14;
        return false;
    }

    private static String parseIdentifier(ParsableByteArray r5, StringBuilder r6) {
        boolean r3 = false;
        r6.setLength(0);
        int r4 = r5.getPosition();
        int r7 = r5.limit();
    L3:
        if (r4 >= r7) goto L28;
        if (r3 == true) goto L28;
        char r8 = (char) r5.data[r4];
        if (r8 < 'A') goto L10;
        if (r8 > 'Z') goto L10;
    L27:
        r4 = r4 + 1;
        r6.append(r8);
    L10:
        if (r8 < 'a') goto L14;
        if (r8 <= 'z') goto L27;
    L14:
        if (r8 < '0') goto L18;
        if (r8 <= '9') goto L27;
    L18:
        if (r8 == '#') goto L27;
        if (r8 == '-') goto L27;
        if (r8 == '.') goto L27;
        if (r8 == '_') goto L27;
        r3 = true;
    L28:
        r5.skipBytes(r4 - r5.getPosition());
        return r6.toString();
    }

    static String parseNextToken(ParsableByteArray r3, StringBuilder r4) {
        skipWhitespaceAndComments(r3);
        if (r3.bytesLeft() != 0) goto L6;
        return null;
    L6:
        String r5 = parseIdentifier(r3, r4);
        if ("".equals(r5) == true) goto L10;
        return r5;
    L10:
        return "" + ((char) r3.readUnsignedByte());
    }

    private static String parsePropertyValue(ParsableByteArray r5, StringBuilder r6) {
        StringBuilder r3 = new StringBuilder();
        boolean r4 = false;
    L3:
        if (r4 == true) goto L16;
        int r7 = r5.getPosition();
        String r8 = parseNextToken(r5, r6);
        if (r8 == null) goto L6;
        if (BLOCK_END.equals(r8) == true) goto L14;
        if (";".equals(r8) == true) goto L14;
        r3.append(r8);
    L14:
        r5.setPosition(r7);
        r4 = true;
        goto L3
    L6:
        return null;
    L16:
        return r3.toString();
    }

    private static String parseSelector(ParsableByteArray r4, StringBuilder r5) {
        skipWhitespaceAndComments(r4);
        if (r4.bytesLeft() >= 5) goto L6;
        return null;
    L6:
        if ("::cue".equals(r4.readString(5)) == true) goto L8;
        return null;
    L8:
        int r3 = r4.getPosition();
        String r6 = parseNextToken(r4, r5);
        if (r6 != null) goto L12;
        return null;
    L12:
        if (BLOCK_START.equals(r6) == false) goto L16;
        r4.setPosition(r3);
        return "";
    L16:
        if ("(".equals(r6) == false) goto L18;
        String r7 = readCueTarget(r4);
    L19:
        String r8 = parseNextToken(r4, r5);
        if (")".equals(r8) == false) goto L24;
        if (r8 == null) goto L24;
        return r7;
    L24:
        return null;
    L18:
        r7 = null;
        goto L19
    }

    private static void parseStyleDeclaration(ParsableByteArray r4, WebvttCssStyle r5, StringBuilder r6) {
        skipWhitespaceAndComments(r4);
        String r3 = parseIdentifier(r4, r6);
        if ("".equals(r3) == false) goto L6;
        return;
    L6:
        if (":".equals(parseNextToken(r4, r6)) == false) goto L56;
        skipWhitespaceAndComments(r4);
        String r7 = parsePropertyValue(r4, r6);
        if (r7 != null) goto L11;
        return;
    L11:
        if ("".equals(r7) == true) goto L57;
        int r8 = r4.getPosition();
        String r9 = parseNextToken(r4, r6);
        if (";".equals(r9) == true) goto L20;
        if (BLOCK_END.equals(r9) == false) goto L50;
        r4.setPosition(r8);
        goto L20
    L50:
        return;
    L20:
        if ("color".equals(r3) == false) goto L24;
        r5.setFontColor(ColorParser.parseCssColor(r7));
        return;
    L24:
        if (PROPERTY_BGCOLOR.equals(r3) == false) goto L28;
        r5.setBackgroundColor(ColorParser.parseCssColor(r7));
        return;
    L28:
        if (PROPERTY_TEXT_DECORATION.equals(r3) == false) goto L34;
        if ("underline".equals(r7) == false) goto L51;
        r5.setUnderline(true);
        return;
    L51:
        return;
    L34:
        if (PROPERTY_FONT_FAMILY.equals(r3) == false) goto L38;
        r5.setFontFamily(r7);
        return;
    L38:
        if (PROPERTY_FONT_WEIGHT.equals(r3) == false) goto L44;
        if ("bold".equals(r7) == false) goto L52;
        r5.setBold(true);
        return;
    L52:
        return;
    L44:
        if (PROPERTY_FONT_STYLE.equals(r3) == true) goto L46;
        return;
    L46:
        if ("italic".equals(r7) == false) goto L54;
        r5.setItalic(true);
        return;
    L54:
        return;
    L57:
        return;
    }

    private static char peekCharAtPosition(ParsableByteArray r3, int r4) {
        return (char) r3.data[r4];
    }

    private static String readCueTarget(ParsableByteArray r5) {
        int r3 = r5.getPosition();
        int r4 = r5.limit();
        boolean r6 = false;
    L3:
        if (r3 >= r4) goto L11;
        if (r6 == true) goto L11;
        int r7 = r3 + 1;
        if (((char) r5.data[r3]) != ')') goto L9;
        r6 = true;
    L8:
        r3 = r7;
        goto L3
    L9:
        r6 = false;
    L11:
        return r5.readString((r3 - 1) - r5.getPosition()).trim();
    }

    static void skipStyleBlock(ParsableByteArray r3) {
    L3:
        if (TextUtils.isEmpty(r3.readLine()) == false) goto L3;
    }

    static void skipWhitespaceAndComments(ParsableByteArray r3) {
    L3:
        boolean r4 = true;
    L5:
        if (r3.bytesLeft() <= 0) goto L13;
        if (r4 == false) goto L19;
        if (maybeSkipWhitespace(r3) == true) goto L3;
        if (maybeSkipComment(r3) == true) goto L3;
        r4 = false;
        goto L5
    L19:
        return;
    }

    public WebvttCssStyle parseBlock(ParsableByteArray r7) {
        this.stringBuilder.setLength(0);
        int r3 = r7.getPosition();
        skipStyleBlock(r7);
        this.styleInput.reset(r7.data, r7.getPosition());
        this.styleInput.setPosition(r3);
        String r8 = parseSelector(this.styleInput, this.stringBuilder);
        if (r8 != null) goto L5;
    L23:
        return null;
    L5:
        if (BLOCK_START.equals(parseNextToken(this.styleInput, this.stringBuilder)) == false) goto L23;
        WebvttCssStyle r4 = new WebvttCssStyle();
        applySelectorToStyle(r4, r8);
        String r5 = null;
        boolean r9 = false;
    L9:
        if (r9 == true) goto L21;
        int r10 = this.styleInput.getPosition();
        r5 = parseNextToken(this.styleInput, this.stringBuilder);
        if (r5 != null) goto L13;
    L16:
        boolean r6 = true;
    L17:
        if (r6 == true) goto L19;
        this.styleInput.setPosition(r10);
        parseStyleDeclaration(this.styleInput, r4, this.stringBuilder);
    L19:
        r9 = r6;
        goto L9
    L13:
        if (BLOCK_END.equals(r5) == true) goto L16;
        r6 = false;
        goto L17
    L21:
        if (BLOCK_END.equals(r5) == false) goto L23;
        return r4;
    }
}
