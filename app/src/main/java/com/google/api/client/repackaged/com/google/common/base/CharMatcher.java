package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.Beta;
import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;
import com.google.api.client.repackaged.com.google.common.annotations.GwtIncompatible;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@GwtCompatible
public abstract class CharMatcher implements Predicate<Character> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CharMatcher f35349b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CharMatcher f35350c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f35351d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CharMatcher f35352e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CharMatcher f35353f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CharMatcher f35354g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final CharMatcher f35355h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final CharMatcher f35356i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final CharMatcher f35357j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final CharMatcher f35358k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final CharMatcher f35359l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final CharMatcher f35360m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final CharMatcher f35361n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final CharMatcher f35362o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f35363p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final CharMatcher f35364q = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f35365a;

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.CharMatcher$10, reason: invalid class name */
    final class AnonymousClass10 extends FastMatcher {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ char f35366r;

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
        public boolean f(char r3) {
            if (r3 == this.f35366r) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
        public CharMatcher g(CharMatcher r3) {
            if (r3.f(this.f35366r) == true) goto L5;
            return this;
        L5:
            return CharMatcher.f35361n;
        }
    }

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.CharMatcher$11, reason: invalid class name */
    final class AnonymousClass11 extends CharMatcher {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ char[] f35367r;

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher, com.google.api.client.repackaged.com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.a((Character) r3);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
        public boolean f(char r3) {
            if (Arrays.binarySearch(this.f35367r, r3) < 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.CharMatcher$12, reason: invalid class name */
    final class AnonymousClass12 extends FastMatcher {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ char f35368r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ char f35369s;

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
        public boolean f(char r3) {
            if (r3 != this.f35368r) goto L5;
            return true;
        L5:
            if (r3 == this.f35369s) goto L11;
            return false;
        L11:
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.CharMatcher$14, reason: invalid class name */
    final class AnonymousClass14 extends CharMatcher {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Predicate f35372r;

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
        public boolean a(Character r3) {
            return this.f35372r.apply(Preconditions.e(r3));
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher, com.google.api.client.repackaged.com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return a((Character) r3);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
        public boolean f(char r3) {
            return this.f35372r.apply(Character.valueOf(r3));
        }
    }

    private static class And extends CharMatcher {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final CharMatcher f35374r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final CharMatcher f35375s;

        And(CharMatcher r3, CharMatcher r4, String r5) {
            super(r5);
            this.f35374r = (CharMatcher) Preconditions.e(r3);
            this.f35375s = (CharMatcher) Preconditions.e(r4);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher, com.google.api.client.repackaged.com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.a((Character) r3);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
        public boolean f(char r3) {
            if (this.f35374r.f(r3) == true) goto L5;
            return false;
        L5:
            if (this.f35375s.f(r3) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
        CharMatcher i(String r4) {
            return new And(this.f35374r, this.f35375s, r4);
        }
    }

    @GwtIncompatible
    private static class BitSetMatcher extends FastMatcher {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final BitSet f35376r;

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
        public boolean f(char r3) {
            return this.f35376r.get(r3);
        }
    }

    static abstract class FastMatcher extends CharMatcher {
        FastMatcher(String r3) {
            super(r3);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher, com.google.api.client.repackaged.com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.a((Character) r3);
        }
    }

    static final class NegatedFastMatcher extends NegatedMatcher {
        NegatedFastMatcher(String r3, CharMatcher r4) {
            super(r3, r4);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher.NegatedMatcher, com.google.api.client.repackaged.com.google.common.base.CharMatcher
        CharMatcher i(String r3) {
            return new NegatedFastMatcher(r3, this.f35377r);
        }
    }

    private static class NegatedMatcher extends CharMatcher {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final CharMatcher f35377r;

        NegatedMatcher(String r3, CharMatcher r4) {
            super(r3);
            this.f35377r = r4;
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher, com.google.api.client.repackaged.com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.a((Character) r3);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
        public boolean f(char r3) {
            return !this.f35377r.f(r3);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
        CharMatcher i(String r3) {
            return new NegatedMatcher(r3, this.f35377r);
        }
    }

    private static class Or extends CharMatcher {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final CharMatcher f35378r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final CharMatcher f35379s;

        Or(CharMatcher r3, CharMatcher r4, String r5) {
            super(r5);
            this.f35378r = (CharMatcher) Preconditions.e(r3);
            this.f35379s = (CharMatcher) Preconditions.e(r4);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher, com.google.api.client.repackaged.com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.a((Character) r3);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
        public boolean f(char r3) {
            if (this.f35378r.f(r3) == false) goto L5;
            return true;
        L5:
            if (this.f35379s.f(r3) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
        CharMatcher i(String r4) {
            return new Or(this.f35378r, this.f35379s, r4);
        }

        Or(CharMatcher r3, CharMatcher r4) {
            this(r3, r4, "CharMatcher.or(" + r3 + ", " + r4 + ")");
        }
    }

    private static class RangesMatcher extends CharMatcher {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final char[] f35380r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final char[] f35381s;

        RangesMatcher(String r5, char[] r6, char[] r7) {
            super(r5);
            this.f35380r = r6;
            this.f35381s = r7;
            if (r6.length != r7.length) goto L5;
            boolean r8 = true;
        L6:
            Preconditions.b(r8);
            int r9 = 0;
        L8:
            if (r9 >= r6.length) goto L21;
            if (r6[r9] > r7[r9]) goto L12;
            boolean r3 = true;
        L13:
            Preconditions.b(r3);
            int r4 = r9 + 1;
            if (r4 >= r6.length) goto L20;
            if (r7[r9] >= r6[r4]) goto L18;
            boolean r10 = true;
        L19:
            Preconditions.b(r10);
            goto L20
        L18:
            r10 = false;
        L20:
            r9 = r4;
            goto L8
        L12:
            r3 = false;
            goto L13
        L21:
            return;
        L5:
            r8 = false;
            goto L6
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher, com.google.api.client.repackaged.com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.a((Character) r3);
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
        public boolean f(char r4) {
            int r3 = Arrays.binarySearch(this.f35380r, r4);
            if (r3 < 0) goto L5;
            return true;
        L5:
            int r5 = (~r3) - 1;
            if (r5 >= 0) goto L8;
            return false;
        L8:
            if (r4 > this.f35381s[r5]) goto L12;
            return true;
        L12:
            return false;
        }
    }

    static {
        f35349b = new AnonymousClass1();
        f35350c = c(0, 127, "CharMatcher.ASCII");
        StringBuilder r3 = new StringBuilder(31);
        int r4 = 0;
    L4:
        if (r4 >= 31) goto L6;
        r3.append((char) ("0٠۰߀०০੦૦୦௦౦೦൦๐໐༠၀႐០᠐᥆᧐᭐᮰᱀᱐꘠꣐꤀꩐０".charAt(r4) + '\t'));
        r4 = r4 + 1;
        goto L4
    L6:
        String r5 = r3.toString();
        f35351d = r5;
        f35352e = new RangesMatcher("CharMatcher.DIGIT", "0٠۰߀०০੦૦୦௦౦೦൦๐໐༠၀႐០᠐᥆᧐᭐᮰᱀᱐꘠꣐꤀꩐０".toCharArray(), r5.toCharArray());
        final String r6 = "CharMatcher.JAVA_DIGIT";
        f35353f = new AnonymousClass2(r6);
        final String r7 = "CharMatcher.JAVA_LETTER";
        f35354g = new AnonymousClass3(r7);
        final String r8 = "CharMatcher.JAVA_LETTER_OR_DIGIT";
        f35355h = new AnonymousClass4(r8);
        final String r9 = "CharMatcher.JAVA_UPPER_CASE";
        f35356i = new AnonymousClass5(r9);
        final String r10 = "CharMatcher.JAVA_LOWER_CASE";
        f35357j = new AnonymousClass6(r10);
        f35358k = b(0, 31).g(b(127, 159)).i("CharMatcher.JAVA_ISO_CONTROL");
        f35359l = new RangesMatcher("CharMatcher.INVISIBLE", "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u1680\u180e\u2000\u2028\u205f\u2066\u2067\u2068\u2069\u206a\u3000\ud800\ufeff\ufff9\ufffa".toCharArray(), "  \u00ad\u0604\u061c\u06dd\u070f\u1680\u180e\u200f \u2064\u2066\u2067\u2068\u2069\u206f\u3000\uf8ff\ufeff\ufff9\ufffb".toCharArray());
        f35360m = new RangesMatcher("CharMatcher.SINGLE_WIDTH", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺﷿\ufeffￜ".toCharArray());
        final String r11 = "CharMatcher.ANY";
        f35361n = new AnonymousClass7(r11);
        final String r12 = "CharMatcher.NONE";
        f35362o = new AnonymousClass8(r12);
        f35363p = Integer.numberOfLeadingZeros(31);
        final String r13 = "WHITESPACE";
        f35364q = new AnonymousClass15(r13);
    }

    CharMatcher(String r3) {
        this.f35365a = r3;
    }

    public static CharMatcher b(char r3, char r4) {
        if (r4 < r3) goto L4;
        boolean r5 = true;
    L5:
        Preconditions.b(r5);
        return c(r3, r4, "CharMatcher.inRange('" + h(r3) + "', '" + h(r4) + "')");
    L4:
        r5 = false;
        goto L5
    }

    static CharMatcher c(final char r3, final char r4, final String r5) {
        return new AnonymousClass13(r5, r3, r4);
    }

    public static CharMatcher e(final char r3) {
        final String r4 = "CharMatcher.is('" + h(r3) + "')";
        return new AnonymousClass9(r4, r3);
    }

    private static String h(char r6) {
        char[] r3 = new char[6];
        int r4 = 0;
        r3[0] = TokenParser.ESCAPE;
        r3[1] = 'u';
        r3[2] = 0;
        r3[3] = 0;
        r3[4] = 0;
        r3[5] = 0;
    L3:
        if (r4 >= 4) goto L6;
        r3[5 - r4] = "0123456789ABCDEF".charAt(r6 & 15);
        r6 = (char) (r6 >> 4);
        r4 = r4 + 1;
        goto L3
    L6:
        return String.copyValueOf(r3);
    }

    public boolean a(Character r3) {
        return f(r3.charValue());
    }

    @Override // com.google.api.client.repackaged.com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object r3) {
        return a((Character) r3);
    }

    public int d(CharSequence r3, int r4) {
        int r5 = r3.length();
        Preconditions.h(r4, r5);
    L3:
        if (r4 >= r5) goto L8;
        if (f(r3.charAt(r4)) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return r4;
    L8:
        return -1;
    }

    public abstract boolean f(char r3);

    public CharMatcher g(CharMatcher r3) {
        return new Or(this, (CharMatcher) Preconditions.e(r3));
    }

    CharMatcher i(String r3) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return this.f35365a;
    }

    protected CharMatcher() {
        this.f35365a = super.toString();
    }
}
