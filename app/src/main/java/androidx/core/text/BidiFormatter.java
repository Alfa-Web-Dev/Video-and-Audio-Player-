package androidx.core.text;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class BidiFormatter {
    private static final int DEFAULT_FLAGS = 2;
    static final BidiFormatter DEFAULT_LTR_INSTANCE = null;
    static final BidiFormatter DEFAULT_RTL_INSTANCE = null;
    static final TextDirectionHeuristicCompat DEFAULT_TEXT_DIRECTION_HEURISTIC = null;
    private static final int DIR_LTR = -1;
    private static final int DIR_RTL = 1;
    private static final int DIR_UNKNOWN = 0;
    private static final String EMPTY_STRING = "";
    private static final int FLAG_STEREO_RESET = 2;
    private static final char LRE = 8234;
    private static final char LRM = 8206;
    private static final String LRM_STRING = null;
    private static final char PDF = 8236;
    private static final char RLE = 8235;
    private static final char RLM = 8207;
    private static final String RLM_STRING = null;
    private final TextDirectionHeuristicCompat mDefaultTextDirectionHeuristicCompat;
    private final int mFlags;
    private final boolean mIsRtlContext;

    public static final class Builder {
        private int mFlags;
        private boolean mIsRtlContext;
        private TextDirectionHeuristicCompat mTextDirectionHeuristicCompat;

        public Builder() {
            initialize(BidiFormatter.isRtlLocale(Locale.getDefault()));
        }

        private static BidiFormatter getDefaultInstanceFromContext(boolean r3) {
            if (r3 == false) goto L6;
            return BidiFormatter.DEFAULT_RTL_INSTANCE;
        L6:
            return BidiFormatter.DEFAULT_LTR_INSTANCE;
        }

        private void initialize(boolean r3) {
            this.mIsRtlContext = r3;
            this.mTextDirectionHeuristicCompat = BidiFormatter.DEFAULT_TEXT_DIRECTION_HEURISTIC;
            this.mFlags = 2;
        }

        public BidiFormatter build() {
            if (this.mFlags != 2) goto L9;
            if (this.mTextDirectionHeuristicCompat != BidiFormatter.DEFAULT_TEXT_DIRECTION_HEURISTIC) goto L9;
            return getDefaultInstanceFromContext(this.mIsRtlContext);
        L9:
            return new BidiFormatter(this.mIsRtlContext, this.mFlags, this.mTextDirectionHeuristicCompat);
        }

        public Builder setTextDirectionHeuristic(TextDirectionHeuristicCompat r3) {
            this.mTextDirectionHeuristicCompat = r3;
            return this;
        }

        public Builder stereoReset(boolean r3) {
            if (r3 == false) goto L5;
            this.mFlags |= 2;
            return this;
        L5:
            this.mFlags &= -3;
            return this;
        }

        public Builder(boolean r3) {
            initialize(r3);
        }

        public Builder(Locale r3) {
            initialize(BidiFormatter.isRtlLocale(r3));
        }
    }

    private static class DirectionalityEstimator {
        private static final byte[] DIR_TYPE_CACHE = null;
        private static final int DIR_TYPE_CACHE_SIZE = 1792;
        private int charIndex;
        private final boolean isHtml;
        private char lastChar;
        private final int length;
        private final CharSequence text;

        static {
            DIR_TYPE_CACHE = new byte[DIR_TYPE_CACHE_SIZE];
            int r3 = 0;
        L3:
            if (r3 >= DIR_TYPE_CACHE_SIZE) goto L5;
            DIR_TYPE_CACHE[r3] = Character.getDirectionality(r3);
            r3 = r3 + 1;
            goto L3
        }

        DirectionalityEstimator(CharSequence r3, boolean r4) {
            this.text = r3;
            this.isHtml = r4;
            this.length = r3.length();
        }

        private static byte getCachedDirectionality(char r3) {
            if (r3 >= DIR_TYPE_CACHE_SIZE) goto L7;
            return DIR_TYPE_CACHE[r3];
        L7:
            return Character.getDirectionality(r3);
        }

        private byte skipEntityBackward() {
            int r3 = this.charIndex;
        L3:
            int r4 = this.charIndex;
            if (r4 <= 0) goto L10;
            CharSequence r5 = this.text;
            int r6 = r4 - 1;
            this.charIndex = r6;
            char r7 = r5.charAt(r6);
            this.lastChar = r7;
            if (r7 == '&') goto L7;
            if (r7 != ';') goto L3;
        L7:
            return 12;
        L10:
            this.charIndex = r3;
            this.lastChar = ';';
            return 13;
        }

        private byte skipEntityForward() {
        L2:
            int r3 = this.charIndex;
            if (r3 >= this.length) goto L7;
            CharSequence r4 = this.text;
            this.charIndex = r3 + 1;
            char r5 = r4.charAt(r3);
            this.lastChar = r5;
            if (r5 != ';') goto L2;
            return 12;
        L7:
            return 12;
        }

        private byte skipTagBackward() {
            int r3 = this.charIndex;
        L3:
            int r4 = this.charIndex;
            if (r4 <= 0) goto L20;
            CharSequence r5 = this.text;
            int r6 = r4 - 1;
            this.charIndex = r6;
            char r7 = r5.charAt(r6);
            this.lastChar = r7;
            if (r7 == '<') goto L7;
            if (r7 == '>') goto L20;
            if (r7 == '\"') goto L15;
            if (r7 != '\'') goto L3;
        L15:
            int r8 = this.charIndex;
            if (r8 <= 0) goto L3;
            CharSequence r9 = this.text;
            int r10 = r8 - 1;
            this.charIndex = r10;
            char r11 = r9.charAt(r10);
            this.lastChar = r11;
            if (r11 == r7) goto L3;
        L7:
            return 12;
        L20:
            this.charIndex = r3;
            this.lastChar = '>';
            return 13;
        }

        private byte skipTagForward() {
            int r3 = this.charIndex;
        L3:
            int r4 = this.charIndex;
            if (r4 >= this.length) goto L18;
            CharSequence r5 = this.text;
            this.charIndex = r4 + 1;
            char r6 = r5.charAt(r4);
            this.lastChar = r6;
            if (r6 == '>') goto L7;
            if (r6 == '\"') goto L13;
            if (r6 != '\'') goto L3;
        L13:
            int r7 = this.charIndex;
            if (r7 >= this.length) goto L3;
            CharSequence r8 = this.text;
            this.charIndex = r7 + 1;
            char r9 = r8.charAt(r7);
            this.lastChar = r9;
            if (r9 == r6) goto L3;
        L7:
            return 12;
        L18:
            this.charIndex = r3;
            this.lastChar = '<';
            return 13;
        }

        byte dirTypeBackward() {
            char r3 = this.text.charAt(this.charIndex - 1);
            this.lastChar = r3;
            if (Character.isLowSurrogate(r3) == false) goto L6;
            int r4 = Character.codePointBefore(this.text, this.charIndex);
            this.charIndex -= Character.charCount(r4);
            return Character.getDirectionality(r4);
        L6:
            this.charIndex--;
            byte r5 = getCachedDirectionality(this.lastChar);
            if (this.isHtml == false) goto L16;
            char r6 = this.lastChar;
            if (r6 != '>') goto L13;
            return skipTagBackward();
        L13:
            if (r6 == ';') goto L15;
            return r5;
        L15:
            return skipEntityBackward();
        L16:
            return r5;
        }

        byte dirTypeForward() {
            char r3 = this.text.charAt(this.charIndex);
            this.lastChar = r3;
            if (Character.isHighSurrogate(r3) == false) goto L6;
            int r4 = Character.codePointAt(this.text, this.charIndex);
            this.charIndex += Character.charCount(r4);
            return Character.getDirectionality(r4);
        L6:
            this.charIndex++;
            byte r5 = getCachedDirectionality(this.lastChar);
            if (this.isHtml == false) goto L16;
            char r6 = this.lastChar;
            if (r6 != '<') goto L13;
            return skipTagForward();
        L13:
            if (r6 == '&') goto L15;
            return r5;
        L15:
            return skipEntityForward();
        L16:
            return r5;
        }

        int getEntryDir() {
            this.charIndex = 0;
            int r3 = 0;
            int r4 = 0;
            int r5 = 0;
        L4:
            if (this.charIndex >= this.length) goto L23;
            if (r3 != 0) goto L23;
            byte r6 = dirTypeForward();
            if (r6 == 0) goto L20;
            if (r6 == 1) goto L18;
            if (r6 == 2) goto L18;
            if (r6 == 9) goto L4;
            switch(r6) {
                case 14: goto L17;
                case 15: goto L17;
                case 16: goto L16;
                case 17: goto L16;
                case 18: goto L15;
                default: goto L22;
            };
        L16:
            r5 = r5 + 1;
            r4 = 1;
            goto L4
        L17:
            r5 = r5 + 1;
            r4 = -1;
        L22:
            r3 = r5;
            goto L4
        L15:
            r5 = r5 - 1;
            r4 = 0;
        L18:
            if (r5 != 0) goto L22;
            return 1;
        L20:
            if (r5 != 0) goto L22;
            return -1;
        L23:
            if (r3 != 0) goto L25;
            return 0;
        L25:
            if (r4 == 0) goto L28;
            return r4;
        L28:
            if (this.charIndex <= 0) goto L38;
            switch(dirTypeBackward()) {
                case 14: goto L36;
                case 15: goto L36;
                case 16: goto L33;
                case 17: goto L33;
                case 18: goto L32;
                default: goto L28;
            };
        L32:
            r5 = r5 + 1;
            goto L28
        L33:
            if (r3 == r5) goto L34;
        L35:
            r5 = r5 - 1;
            goto L28
        L34:
            return 1;
        L36:
            if (r3 != r5) goto L35;
            return -1;
        L38:
            return 0;
        }

        int getExitDir() {
            this.charIndex = this.length;
            int r3 = 0;
        L3:
            int r4 = r3;
        L5:
            if (this.charIndex <= 0) goto L31;
            byte r5 = dirTypeBackward();
            if (r5 != 0) goto L9;
            if (r3 == 0) goto L28;
            if (r4 != 0) goto L5;
        L28:
            return -1;
        L9:
            if (r5 == 1) goto L23;
            if (r5 == 2) goto L23;
            if (r5 == 9) goto L5;
            switch(r5) {
                case 14: goto L21;
                case 15: goto L21;
                case 16: goto L18;
                case 17: goto L18;
                case 18: goto L17;
                default: goto L15;
            };
        L17:
            r3 = r3 + 1;
            goto L5
        L18:
            if (r4 == r3) goto L19;
        L20:
            r3 = r3 - 1;
            goto L5
        L19:
            return 1;
        L21:
            if (r4 != r3) goto L20;
            return -1;
        L15:
            if (r4 != 0) goto L5;
        L23:
            if (r3 == 0) goto L24;
            if (r4 != 0) goto L5;
        L24:
            return 1;
        L31:
            return 0;
        }
    }

    static {
        TextDirectionHeuristicCompat r3 = TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR;
        DEFAULT_TEXT_DIRECTION_HEURISTIC = r3;
        LRM_STRING = Character.toString(LRM);
        RLM_STRING = Character.toString(RLM);
        DEFAULT_LTR_INSTANCE = new BidiFormatter(false, 2, r3);
        DEFAULT_RTL_INSTANCE = new BidiFormatter(true, 2, r3);
    }

    BidiFormatter(boolean r3, int r4, TextDirectionHeuristicCompat r5) {
        this.mIsRtlContext = r3;
        this.mFlags = r4;
        this.mDefaultTextDirectionHeuristicCompat = r5;
    }

    private static int getEntryDir(CharSequence r3) {
        return new DirectionalityEstimator(r3, false).getEntryDir();
    }

    private static int getExitDir(CharSequence r3) {
        return new DirectionalityEstimator(r3, false).getExitDir();
    }

    public static BidiFormatter getInstance() {
        return new Builder().build();
    }

    static boolean isRtlLocale(Locale r3) {
        if (TextUtilsCompat.getLayoutDirectionFromLocale(r3) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    private String markAfter(CharSequence r3, TextDirectionHeuristicCompat r4) {
        boolean r5 = r4.isRtl(r3, 0, r3.length());
        if (this.mIsRtlContext == true) goto L10;
        if (r5 == true) goto L8;
        if (getExitDir(r3) != 1) goto L10;
    L8:
        return LRM_STRING;
    L10:
        if (this.mIsRtlContext == false) goto L16;
        if (r5 == false) goto L15;
        if (getExitDir(r3) == (-1)) goto L15;
        return "";
    L15:
        return RLM_STRING;
    L16:
        return "";
    }

    private String markBefore(CharSequence r3, TextDirectionHeuristicCompat r4) {
        boolean r5 = r4.isRtl(r3, 0, r3.length());
        if (this.mIsRtlContext == true) goto L10;
        if (r5 == true) goto L8;
        if (getEntryDir(r3) != 1) goto L10;
    L8:
        return LRM_STRING;
    L10:
        if (this.mIsRtlContext == false) goto L16;
        if (r5 == false) goto L15;
        if (getEntryDir(r3) == (-1)) goto L15;
        return "";
    L15:
        return RLM_STRING;
    L16:
        return "";
    }

    public boolean getStereoReset() {
        if ((this.mFlags & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isRtl(String r3) {
        return isRtl(r3);
    }

    public boolean isRtlContext() {
        return this.mIsRtlContext;
    }

    public String unicodeWrap(String r3, TextDirectionHeuristicCompat r4, boolean r5) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return unicodeWrap(r3, r4, r5).toString();
    }

    public static BidiFormatter getInstance(boolean r3) {
        return new Builder(r3).build();
    }

    public boolean isRtl(CharSequence r4) {
        return this.mDefaultTextDirectionHeuristicCompat.isRtl(r4, 0, r4.length());
    }

    public CharSequence unicodeWrap(CharSequence r3, TextDirectionHeuristicCompat r4, boolean r5) {
        if (r3 != null) goto L5;
        return null;
    L5:
        boolean r6 = r4.isRtl(r3, 0, r3.length());
        SpannableStringBuilder r7 = new SpannableStringBuilder();
        if (getStereoReset() == false) goto L13;
        if (r5 == false) goto L13;
        if (r6 == false) goto L10;
        TextDirectionHeuristicCompat r8 = TextDirectionHeuristicsCompat.RTL;
    L11:
        r7.append(markBefore(r3, r8));
        goto L13
    L10:
        r8 = TextDirectionHeuristicsCompat.LTR;
    L13:
        if (r6 == this.mIsRtlContext) goto L18;
        if (r6 == false) goto L16;
        char r9 = RLE;
    L17:
        r7.append(r9);
        r7.append(r3);
        r7.append(PDF);
    L19:
        if (r5 == false) goto L24;
        if (r6 == false) goto L22;
        TextDirectionHeuristicCompat r10 = TextDirectionHeuristicsCompat.RTL;
    L23:
        r7.append(markAfter(r3, r10));
        goto L24
    L22:
        r10 = TextDirectionHeuristicsCompat.LTR;
    L24:
        return r7;
    L16:
        r9 = LRE;
        goto L17
    L18:
        r7.append(r3);
        goto L19
    }

    public static BidiFormatter getInstance(Locale r3) {
        return new Builder(r3).build();
    }

    public String unicodeWrap(String r3, TextDirectionHeuristicCompat r4) {
        return unicodeWrap(r3, r4, true);
    }

    public CharSequence unicodeWrap(CharSequence r3, TextDirectionHeuristicCompat r4) {
        return unicodeWrap(r3, r4, true);
    }

    public String unicodeWrap(String r3, boolean r4) {
        return unicodeWrap(r3, this.mDefaultTextDirectionHeuristicCompat, r4);
    }

    public CharSequence unicodeWrap(CharSequence r3, boolean r4) {
        return unicodeWrap(r3, this.mDefaultTextDirectionHeuristicCompat, r4);
    }

    public String unicodeWrap(String r3) {
        return unicodeWrap(r3, this.mDefaultTextDirectionHeuristicCompat, true);
    }

    public CharSequence unicodeWrap(CharSequence r3) {
        return unicodeWrap(r3, this.mDefaultTextDirectionHeuristicCompat, true);
    }
}
