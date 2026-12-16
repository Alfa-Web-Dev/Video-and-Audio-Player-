package androidx.core.text;

import java.nio.CharBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class TextDirectionHeuristicsCompat {
    public static final TextDirectionHeuristicCompat ANYRTL_LTR = null;
    public static final TextDirectionHeuristicCompat FIRSTSTRONG_LTR = null;
    public static final TextDirectionHeuristicCompat FIRSTSTRONG_RTL = null;
    public static final TextDirectionHeuristicCompat LOCALE = null;
    public static final TextDirectionHeuristicCompat LTR = null;
    public static final TextDirectionHeuristicCompat RTL = null;
    private static final int STATE_FALSE = 1;
    private static final int STATE_TRUE = 0;
    private static final int STATE_UNKNOWN = 2;

    private static class AnyStrong implements TextDirectionAlgorithm {
        static final AnyStrong INSTANCE_RTL = null;
        private final boolean mLookForRtl;

        static {
            INSTANCE_RTL = new AnyStrong(true);
        }

        private AnyStrong(boolean r3) {
            this.mLookForRtl = r3;
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionAlgorithm
        public int checkRtl(CharSequence r5, int r6, int r7) {
            int r8 = r7 + r6;
            boolean r3 = false;
        L3:
            if (r6 >= r8) goto L16;
            int r4 = TextDirectionHeuristicsCompat.isRtlText(Character.getDirectionality(r5.charAt(r6)));
            if (r4 == 0) goto L13;
            if (r4 != 1) goto L15;
            if (this.mLookForRtl == false) goto L10;
        L11:
            r3 = true;
            goto L15
        L10:
            return 1;
        L15:
            r6 = r6 + 1;
            r3 = r3;
            goto L3
        L13:
            if (this.mLookForRtl == false) goto L11;
            return 0;
        L16:
            if (r3 == true) goto L18;
            return 2;
        L18:
            return this.mLookForRtl ? 1 : 0;
        }
    }

    private static class FirstStrong implements TextDirectionAlgorithm {
        static final FirstStrong INSTANCE = null;

        static {
            INSTANCE = new FirstStrong();
        }

        private FirstStrong() {
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionAlgorithm
        public int checkRtl(CharSequence r3, int r4, int r5) {
            int r6 = r5 + r4;
            int r7 = 2;
        L3:
            if (r4 >= r6) goto L6;
            if (r7 != 2) goto L6;
            r7 = TextDirectionHeuristicsCompat.isRtlTextOrFormat(Character.getDirectionality(r3.charAt(r4)));
            r4 = r4 + 1;
        L6:
            return r7;
        }
    }

    private interface TextDirectionAlgorithm {
        int checkRtl(CharSequence r3, int r4, int r5);
    }

    private static abstract class TextDirectionHeuristicImpl implements TextDirectionHeuristicCompat {
        private final TextDirectionAlgorithm mAlgorithm;

        TextDirectionHeuristicImpl(TextDirectionAlgorithm r3) {
            this.mAlgorithm = r3;
        }

        private boolean doCheck(CharSequence r3, int r4, int r5) {
            int r6 = this.mAlgorithm.checkRtl(r3, r4, r5);
            if (r6 == 0) goto L9;
            if (r6 != 1) goto L6;
            return false;
        L6:
            return defaultIsRtl();
        L9:
            return true;
        }

        protected abstract boolean defaultIsRtl();

        @Override // androidx.core.text.TextDirectionHeuristicCompat
        public boolean isRtl(char[] r3, int r4, int r5) {
            return isRtl(CharBuffer.wrap(r3), r4, r5);
        }

        @Override // androidx.core.text.TextDirectionHeuristicCompat
        public boolean isRtl(CharSequence r3, int r4, int r5) {
            if (r3 == null) goto L14;
            if (r4 < 0) goto L14;
            if (r5 < 0) goto L14;
            if ((r3.length() - r5) < r4) goto L14;
            if (this.mAlgorithm != null) goto L12;
            return defaultIsRtl();
        L12:
            return doCheck(r3, r4, r5);
        L14:
            throw new IllegalArgumentException();
        }
    }

    private static class TextDirectionHeuristicInternal extends TextDirectionHeuristicImpl {
        private final boolean mDefaultIsRtl;

        TextDirectionHeuristicInternal(TextDirectionAlgorithm r3, boolean r4) {
            super(r3);
            this.mDefaultIsRtl = r4;
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionHeuristicImpl
        protected boolean defaultIsRtl() {
            return this.mDefaultIsRtl;
        }
    }

    private static class TextDirectionHeuristicLocale extends TextDirectionHeuristicImpl {
        static final TextDirectionHeuristicLocale INSTANCE = null;

        static {
            INSTANCE = new TextDirectionHeuristicLocale();
        }

        TextDirectionHeuristicLocale() {
            super(null);
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionHeuristicImpl
        protected boolean defaultIsRtl() {
            if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) != 1) goto L5;
            return true;
        L5:
            return false;
        }
    }

    static {
        LTR = new TextDirectionHeuristicInternal(null, false);
        RTL = new TextDirectionHeuristicInternal(null, true);
        FirstStrong r3 = FirstStrong.INSTANCE;
        FIRSTSTRONG_LTR = new TextDirectionHeuristicInternal(r3, false);
        FIRSTSTRONG_RTL = new TextDirectionHeuristicInternal(r3, true);
        ANYRTL_LTR = new TextDirectionHeuristicInternal(AnyStrong.INSTANCE_RTL, false);
        LOCALE = TextDirectionHeuristicLocale.INSTANCE;
    }

    private TextDirectionHeuristicsCompat() {
    }

    static int isRtlText(int r3) {
        if (r3 == 0) goto L10;
        if (r3 != 1) goto L6;
        return 0;
    L6:
        if (r3 == 2) goto L11;
        return 2;
    L11:
        return 0;
    L10:
        return 1;
    }

    static int isRtlTextOrFormat(int r3) {
        if (r3 == 0) goto L11;
        if (r3 != 1) goto L6;
        return 0;
    L6:
        if (r3 == 2) goto L12;
        switch(r3) {
            case 14: goto L11;
            case 15: goto L11;
            case 16: goto L13;
            case 17: goto L13;
            default: goto L8;
        };
    L8:
        return 2;
    L13:
        return 0;
    L12:
        return 0;
    L11:
        return 1;
    }
}
