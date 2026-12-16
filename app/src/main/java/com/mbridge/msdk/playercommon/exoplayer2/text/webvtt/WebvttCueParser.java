package com.mbridge.msdk.playercommon.exoplayer2.text.webvtt;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import androidx.annotation.NonNull;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class WebvttCueParser {
    private static final char CHAR_AMPERSAND = '&';
    private static final char CHAR_GREATER_THAN = '>';
    private static final char CHAR_LESS_THAN = '<';
    private static final char CHAR_SEMI_COLON = ';';
    private static final char CHAR_SLASH = '/';
    private static final char CHAR_SPACE = ' ';
    public static final Pattern CUE_HEADER_PATTERN = null;
    private static final Pattern CUE_SETTING_PATTERN = null;
    private static final String ENTITY_AMPERSAND = "amp";
    private static final String ENTITY_GREATER_THAN = "gt";
    private static final String ENTITY_LESS_THAN = "lt";
    private static final String ENTITY_NON_BREAK_SPACE = "nbsp";
    private static final int STYLE_BOLD = 1;
    private static final int STYLE_ITALIC = 2;
    private static final String TAG = "WebvttCueParser";
    private static final String TAG_BOLD = "b";
    private static final String TAG_CLASS = "c";
    private static final String TAG_ITALIC = "i";
    private static final String TAG_LANG = "lang";
    private static final String TAG_UNDERLINE = "u";
    private static final String TAG_VOICE = "v";
    private final StringBuilder textBuilder;

    private static final class StartTag {
        private static final String[] NO_CLASSES = null;
        public final String[] classes;
        public final String name;
        public final int position;
        public final String voice;

        static {
            NO_CLASSES = new String[0];
        }

        private StartTag(String r3, int r4, String r5, String[] r6) {
            this.position = r4;
            this.name = r3;
            this.voice = r5;
            this.classes = r6;
        }

        public static StartTag buildStartTag(String r4, int r5) {
            String r6 = r4.trim();
            if (r6.isEmpty() == false) goto L6;
            return null;
        L6:
            int r3 = r6.indexOf(" ");
            if (r3 != (-1)) goto L9;
            String r7 = "";
        L10:
            String[] r8 = Util.split(r6, "\\.");
            String r9 = r8[0];
            if (r8.length <= 1) goto L13;
            String[] r10 = (String[]) Arrays.copyOfRange(r8, 1, r8.length);
        L15:
            return new StartTag(r9, r5, r7, r10);
        L13:
            r10 = NO_CLASSES;
            goto L15
        L9:
            String r11 = r6.substring(r3).trim();
            r6 = r6.substring(0, r3);
            r7 = r11;
            goto L10
        }

        public static StartTag buildWholeCueVirtualTag() {
            return new StartTag("", 0, "", new String[0]);
        }
    }

    private static final class StyleMatch implements Comparable<StyleMatch> {
        public final int score;
        public final WebvttCssStyle style;

        public StyleMatch(int r3, WebvttCssStyle r4) {
            this.score = r3;
            this.style = r4;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(@NonNull StyleMatch r3) {
            return compareTo2(r3);
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(@NonNull StyleMatch r3) {
            return this.score - r3.score;
        }
    }

    static {
        CUE_HEADER_PATTERN = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
        CUE_SETTING_PATTERN = Pattern.compile("(\\S+?):(\\S+)");
    }

    public WebvttCueParser() {
        this.textBuilder = new StringBuilder();
    }

    private static void applyEntity(String r3, SpannableStringBuilder r4) {
        r3.getClass();
        byte r5 = -1;
        switch(r3.hashCode()) {
            case 3309: goto L18;
            case 3464: goto L14;
            case 96708: goto L10;
            case 3374865: goto L6;
            default: goto L21;
        };
    L21:
        switch(r5) {
            case 0: goto L30;
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L24;
            default: goto L22;
        };
    L22:
        Log.w(TAG, "ignoring unsupported entity: '&" + r3 + ";'");
        return;
    L24:
        r4.append(' ');
        return;
    L26:
        r4.append(CHAR_AMPERSAND);
        return;
    L28:
        r4.append(CHAR_LESS_THAN);
        return;
    L30:
        r4.append(CHAR_GREATER_THAN);
        return;
    L6:
        if (r3.equals(ENTITY_NON_BREAK_SPACE) == false) goto L21;
        r5 = 3;
        goto L21
    L10:
        if (r3.equals(ENTITY_AMPERSAND) == false) goto L21;
        r5 = 2;
        goto L21
    L14:
        if (r3.equals(ENTITY_LESS_THAN) == false) goto L21;
        r5 = 1;
        goto L21
    L18:
        if (r3.equals(ENTITY_GREATER_THAN) == false) goto L21;
        r5 = 0;
        goto L21
    }

    private static void applySpansForTag(String r8, StartTag r9, SpannableStringBuilder r10, List<WebvttCssStyle> r11, List<StyleMatch> r12) {
        int r3 = r9.position;
        int r4 = r10.length();
        String r5 = r9.name;
        r5.getClass();
        int r6 = 0;
        byte r7 = -1;
        switch(r5.hashCode()) {
            case 0: goto L30;
            case 98: goto L26;
            case 99: goto L22;
            case 105: goto L18;
            case 117: goto L14;
            case 118: goto L10;
            case 3314158: goto L6;
            default: goto L34;
        };
    L6:
        if (r5.equals(TAG_LANG) == false) goto L34;
        r7 = 6;
        goto L34
    L10:
        if (r5.equals("v") == false) goto L34;
        r7 = 5;
        goto L34
    L14:
        if (r5.equals(TAG_UNDERLINE) == false) goto L34;
        r7 = 4;
        goto L34
    L18:
        if (r5.equals("i") == false) goto L34;
        r7 = 3;
        goto L34
    L22:
        if (r5.equals(TAG_CLASS) == false) goto L34;
        r7 = 2;
        goto L34
    L26:
        if (r5.equals("b") == false) goto L34;
        r7 = 1;
        goto L34
    L30:
        if (r5.equals("") == false) goto L34;
        r7 = 0;
    L34:
        switch(r7) {
            case 0: goto L39;
            case 1: goto L38;
            case 2: goto L39;
            case 3: goto L37;
            case 4: goto L36;
            case 5: goto L39;
            case 6: goto L39;
            default: goto L42;
        };
    L36:
        r10.setSpan(new UnderlineSpan(), r3, r4, 33);
        goto L39
    L37:
        r10.setSpan(new StyleSpan(2), r3, r4, 33);
        goto L39
    L38:
        r10.setSpan(new StyleSpan(1), r3, r4, 33);
    L39:
        r12.clear();
        getApplicableStyles(r11, r8, r9, r12);
        int r13 = r12.size();
    L40:
        if (r6 >= r13) goto L44;
        applyStyleToText(r10, r12.get(r6).style, r3, r4);
        r6 = r6 + 1;
        goto L40
    L44:
        return;
    }

    private static void applyStyleToText(SpannableStringBuilder r3, WebvttCssStyle r4, int r5, int r6) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getStyle() == (-1)) goto L8;
        r3.setSpan(new StyleSpan(r4.getStyle()), r5, r6, 33);
    L8:
        if (r4.isLinethrough() == false) goto L11;
        r3.setSpan(new StrikethroughSpan(), r5, r6, 33);
    L11:
        if (r4.isUnderline() == false) goto L14;
        r3.setSpan(new UnderlineSpan(), r5, r6, 33);
    L14:
        if (r4.hasFontColor() == false) goto L17;
        r3.setSpan(new ForegroundColorSpan(r4.getFontColor()), r5, r6, 33);
    L17:
        if (r4.hasBackgroundColor() == false) goto L20;
        r3.setSpan(new BackgroundColorSpan(r4.getBackgroundColor()), r5, r6, 33);
    L20:
        if (r4.getFontFamily() == null) goto L23;
        r3.setSpan(new TypefaceSpan(r4.getFontFamily()), r5, r6, 33);
    L23:
        if (r4.getTextAlign() == null) goto L25;
        r3.setSpan(new AlignmentSpan.Standard(r4.getTextAlign()), r5, r6, 33);
    L25:
        int r7 = r4.getFontSizeUnit();
        if (r7 != 1) goto L28;
        r3.setSpan(new AbsoluteSizeSpan((int) r4.getFontSize(), true), r5, r6, 33);
        return;
    L28:
        if (r7 != 2) goto L30;
        r3.setSpan(new RelativeSizeSpan(r4.getFontSize()), r5, r6, 33);
        return;
    L30:
        if (r7 == 3) goto L32;
        return;
    L32:
        r3.setSpan(new RelativeSizeSpan(r4.getFontSize() / 100.0f), r5, r6, 33);
    }

    private static int findEndOfTag(String r3, int r4) {
        int r5 = r3.indexOf(62, r4);
        if (r5 != (-1)) goto L7;
        return r3.length();
    L7:
        return r5 + 1;
    }

    private static void getApplicableStyles(List<WebvttCssStyle> r6, String r7, StartTag r8, List<StyleMatch> r9) {
        int r3 = r6.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        WebvttCssStyle r5 = r6.get(r4);
        int r10 = r5.getSpecificityScore(r7, r8.name, r8.classes, r8.voice);
        if (r10 <= 0) goto L7;
        r9.add(new StyleMatch(r10, r5));
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        Collections.sort(r9);
    }

    private static String getTagName(String r3) {
        String r4 = r3.trim();
        if (r4.isEmpty() == false) goto L7;
        return null;
    L7:
        return Util.splitAtFirst(r4, "[ \\.]")[0];
    }

    private static boolean isSupportedTag(String r4) {
        r4.getClass();
        byte r3 = -1;
        switch(r4.hashCode()) {
            case 98: goto L26;
            case 99: goto L22;
            case 105: goto L18;
            case 117: goto L14;
            case 118: goto L10;
            case 3314158: goto L6;
            default: goto L29;
        };
    L29:
        switch(r3) {
            case 0: goto L31;
            case 1: goto L31;
            case 2: goto L31;
            case 3: goto L31;
            case 4: goto L31;
            case 5: goto L31;
            default: goto L30;
        };
    L30:
        return false;
    L31:
        return true;
    L6:
        if (r4.equals(TAG_LANG) == false) goto L29;
        r3 = 5;
        goto L29
    L10:
        if (r4.equals("v") == false) goto L29;
        r3 = 4;
        goto L29
    L14:
        if (r4.equals(TAG_UNDERLINE) == false) goto L29;
        r3 = 3;
        goto L29
    L18:
        if (r4.equals("i") == false) goto L29;
        r3 = 2;
        goto L29
    L22:
        if (r4.equals(TAG_CLASS) == false) goto L29;
        r3 = 1;
        goto L29
    L26:
        if (r4.equals("b") == false) goto L29;
        r3 = 0;
        goto L29
    }

    static void parseCueSettingsList(String r5, WebvttCue.Builder r6) {
        Matcher r7 = CUE_SETTING_PATTERN.matcher(r5);
    L4:
        if (r7.find() == false) goto L21;
        String r3 = r7.group(1);
        String r4 = r7.group(2);
        if ("line".equals(r3) == true) goto L8;
        if ("align".equals(r3) == true) goto L11;
        if ("position".equals(r3) == true) goto L14;
        if ("size".equals(r3) == true) goto L17;
        Log.w(TAG, "Unknown cue setting " + r3 + ":" + r4);     // Catch: NumberFormatException -> L20
        goto L4
    L17:
        r6.setWidth(WebvttParserUtil.parsePercentage(r4));     // Catch: NumberFormatException -> L20
        goto L4
    L14:
        parsePositionAttribute(r4, r6);     // Catch: NumberFormatException -> L20
        goto L4
    L11:
        r6.setTextAlignment(parseTextAlignment(r4));     // Catch: NumberFormatException -> L20
        goto L4
    L8:
        parseLineAttribute(r4, r6);     // Catch: NumberFormatException -> L20
    L20:
        Log.w(TAG, "Skipping bad cue setting: " + r7.group());
        goto L4
    }

    static void parseCueText(String r11, String r12, WebvttCue.Builder r13, List<WebvttCssStyle> r14) {
        SpannableStringBuilder r3 = new SpannableStringBuilder();
        ArrayDeque r4 = new ArrayDeque();
        ArrayList r5 = new ArrayList();
        int r6 = 0;
    L4:
        if (r6 >= r12.length()) goto L54;
        char r7 = r12.charAt(r6);
        if (r7 != '&') goto L8;
        r6 = r6 + 1;
        int r8 = r12.indexOf(59, r6);
        int r9 = r12.indexOf(32, r6);
        if (r8 != (-1)) goto L44;
        r8 = r9;
    L47:
        if (r8 != (-1)) goto L48;
        r3.append(r7);
        goto L4
    L48:
        applyEntity(r12.substring(r6, r8), r3);
        if (r8 != r9) goto L51;
        r3.append(" ");
    L51:
        r6 = r8 + 1;
        goto L4
    L44:
        if (r9 == (-1)) goto L47;
        r8 = Math.min(r8, r9);
        goto L47
    L8:
        if (r7 != '<') goto L9;
        int r10 = r6 + 1;
        if (r10 < r12.length()) goto L13;
    L12:
        r6 = r10;
        goto L4
    L13:
        int r15 = 1;
        if (r12.charAt(r10) != '/') goto L16;
        boolean r16 = true;
    L17:
        r10 = findEndOfTag(r12, r10);
        int r17 = r10 - 2;
        if (r12.charAt(r17) != '/') goto L20;
        boolean r18 = true;
    L21:
        if (r16 == false) goto L23;
        r15 = 2;
    L23:
        int r19 = r6 + r15;
        if (r18 == true) goto L27;
        r17 = r10 - 1;
    L27:
        String r20 = r12.substring(r19, r17);
        String r21 = getTagName(r20);
        if (r21 == null) goto L12;
        if (isSupportedTag(r21) == false) goto L12;
        if (r16 == true) goto L34;
        if (r18 == true) goto L12;
        r4.push(StartTag.buildStartTag(r20, r3.length()));
    L34:
        if (r4.isEmpty() == true) goto L12;
        StartTag r22 = (StartTag) r4.pop();
        applySpansForTag(r11, r22, r3, r14, r5);
        if (r22.name.equals(r21) == false) goto L34;
    L20:
        r18 = false;
        goto L21
    L16:
        r16 = false;
        goto L17
    L9:
        r3.append(r7);
        r6 = r6 + 1;
    L54:
        if (r4.isEmpty() == true) goto L56;
        applySpansForTag(r11, (StartTag) r4.pop(), r3, r14, r5);
        goto L54
    L56:
        applySpansForTag(r11, StartTag.buildWholeCueVirtualTag(), r3, r14, r5);
        r13.setText(r3);
    }

    private static void parseLineAttribute(String r3, WebvttCue.Builder r4) throws NumberFormatException {
        int r5 = r3.indexOf(44);
        if (r5 == (-1)) goto L5;
        r4.setLineAnchor(parsePositionAnchor(r3.substring(r5 + 1)));
        r3 = r3.substring(0, r5);
    L7:
        if (r3.endsWith("%") == false) goto L10;
        r4.setLine(WebvttParserUtil.parsePercentage(r3)).setLineType(0);
        return;
    L10:
        int r6 = Integer.parseInt(r3);
        if (r6 >= 0) goto L13;
        r6 = r6 - 1;
    L13:
        r4.setLine(r6).setLineType(1);
        return;
    L5:
        r4.setLineAnchor(Integer.MIN_VALUE);
        goto L7
    }

    private static int parsePositionAnchor(String r5) {
        r5.getClass();
        byte r4 = -1;
        switch(r5.hashCode()) {
            case -1364013995: goto L18;
            case -1074341483: goto L14;
            case 100571: goto L10;
            case 109757538: goto L6;
            default: goto L21;
        };
    L21:
        switch(r4) {
            case 0: goto L26;
            case 1: goto L26;
            case 2: goto L25;
            case 3: goto L24;
            default: goto L22;
        };
    L22:
        Log.w(TAG, "Invalid anchor value: " + r5);
        return Integer.MIN_VALUE;
    L24:
        return 0;
    L25:
        return 2;
    L26:
        return 1;
    L6:
        if (r5.equals("start") == false) goto L21;
        r4 = 3;
        goto L21
    L10:
        if (r5.equals("end") == false) goto L21;
        r4 = 2;
        goto L21
    L14:
        if (r5.equals("middle") == false) goto L21;
        r4 = 1;
        goto L21
    L18:
        if (r5.equals("center") == false) goto L21;
        r4 = 0;
        goto L21
    }

    private static void parsePositionAttribute(String r3, WebvttCue.Builder r4) throws NumberFormatException {
        int r5 = r3.indexOf(44);
        if (r5 == (-1)) goto L5;
        r4.setPositionAnchor(parsePositionAnchor(r3.substring(r5 + 1)));
        r3 = r3.substring(0, r5);
    L6:
        r4.setPosition(WebvttParserUtil.parsePercentage(r3));
        return;
    L5:
        r4.setPositionAnchor(Integer.MIN_VALUE);
        goto L6
    }

    private static Layout.Alignment parseTextAlignment(String r3) {
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -1364013995: goto L26;
            case -1074341483: goto L22;
            case 100571: goto L18;
            case 3317767: goto L14;
            case 108511772: goto L10;
            case 109757538: goto L6;
            default: goto L29;
        };
    L29:
        switch(r4) {
            case 0: goto L37;
            case 1: goto L37;
            case 2: goto L35;
            case 3: goto L33;
            case 4: goto L35;
            case 5: goto L33;
            default: goto L30;
        };
    L30:
        Log.w(TAG, "Invalid alignment value: " + r3);
        return null;
    L33:
        return Layout.Alignment.ALIGN_NORMAL;
    L35:
        return Layout.Alignment.ALIGN_OPPOSITE;
    L37:
        return Layout.Alignment.ALIGN_CENTER;
    L6:
        if (r3.equals("start") == false) goto L29;
        r4 = 5;
        goto L29
    L10:
        if (r3.equals("right") == false) goto L29;
        r4 = 4;
        goto L29
    L14:
        if (r3.equals("left") == false) goto L29;
        r4 = 3;
        goto L29
    L18:
        if (r3.equals("end") == false) goto L29;
        r4 = 2;
        goto L29
    L22:
        if (r3.equals("middle") == false) goto L29;
        r4 = 1;
        goto L29
    L26:
        if (r3.equals("center") == false) goto L29;
        r4 = 0;
        goto L29
    }

    public boolean parseCue(ParsableByteArray r10, WebvttCue.Builder r11, List<WebvttCssStyle> r12) {
        String r3 = r10.readLine();
        if (r3 != null) goto L5;
        return false;
    L5:
        Pattern r4 = CUE_HEADER_PATTERN;
        Matcher r5 = r4.matcher(r3);
        if (r5.matches() == true) goto L8;
        String r13 = r10.readLine();
        if (r13 != null) goto L12;
        return false;
    L12:
        Matcher r14 = r4.matcher(r13);
        if (r14.matches() == true) goto L15;
        return false;
    L15:
        return parseCue(r3.trim(), r14, r10, r11, this.textBuilder, r12);
    L8:
        return parseCue(null, r5, r10, r11, this.textBuilder, r12);
    }

    private static boolean parseCue(String r5, Matcher r6, ParsableByteArray r7, WebvttCue.Builder r8, StringBuilder r9, List<WebvttCssStyle> r10) {
        r8.setStartTime(WebvttParserUtil.parseTimestampUs(r6.group(1))).setEndTime(WebvttParserUtil.parseTimestampUs(r6.group(2)));     // Catch: NumberFormatException -> L13
        parseCueSettingsList(r6.group(3), r8);
        r9.setLength(0);
    L5:
        String r11 = r7.readLine();
        if (TextUtils.isEmpty(r11) == true) goto L11;
        if (r9.length() <= 0) goto L10;
        r9.append("\n");
    L10:
        r9.append(r11.trim());
        goto L5
    L11:
        parseCueText(r5, r9.toString(), r8, r10);
        return true;
    L13:
        Log.w(TAG, "Skipping cue with bad header: " + r6.group());
        return false;
    }
}
