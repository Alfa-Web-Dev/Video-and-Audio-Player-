package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.annotations.VisibleForTesting;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class CharMatcher implements Predicate<Character> {

    /* JADX INFO: renamed from: com.google.common.base.CharMatcher$1, reason: invalid class name */
    class AnonymousClass1 extends NegatedFastMatcher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f35650b;

        @Override // com.google.common.base.CharMatcher.Negated, com.google.common.base.CharMatcher
        public String toString() {
            return this.f35650b;
        }
    }

    private static final class And extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CharMatcher f35651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final CharMatcher f35652b;

        And(CharMatcher r3, CharMatcher r4) {
            this.f35651a = (CharMatcher) Preconditions.t(r3);
            this.f35652b = (CharMatcher) Preconditions.t(r4);
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.e((Character) r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            if (this.f35651a.o(r3) == true) goto L5;
            return false;
        L5:
            if (this.f35652b.o(r3) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.and(" + this.f35651a + ", " + this.f35652b + ")";
        }
    }

    private static final class Any extends NamedFastMatcher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Any f35653b = null;

        static {
            f35653b = new Any();
        }

        private Any() {
            super("CharMatcher.any()");
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher b(CharMatcher r3) {
            return (CharMatcher) Preconditions.t(r3);
        }

        @Override // com.google.common.base.CharMatcher
        public int g(CharSequence r3) {
            return r3.length();
        }

        @Override // com.google.common.base.CharMatcher
        public int i(CharSequence r3) {
            if (r3.length() != 0) goto L6;
            return -1;
        L6:
            return 0;
        }

        @Override // com.google.common.base.CharMatcher
        public int j(CharSequence r3, int r4) {
            int r5 = r3.length();
            Preconditions.w(r4, r5);
            if (r4 != r5) goto L6;
            return -1;
        L6:
            return r4;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean p(CharSequence r3) {
            Preconditions.t(r3);
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean q(CharSequence r3) {
            if (r3.length() != 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public CharMatcher r() {
            return CharMatcher.s();
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher u(CharMatcher r3) {
            Preconditions.t(r3);
            return this;
        }
    }

    private static final class AnyOf extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char[] f35654a;

        public AnyOf(CharSequence r3) {
            char[] r4 = r3.toString().toCharArray();
            this.f35654a = r4;
            Arrays.sort(r4);
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.e((Character) r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            if (Arrays.binarySearch(this.f35654a, r3) < 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            StringBuilder r3 = new StringBuilder("CharMatcher.anyOf(\"");
            char[] r4 = this.f35654a;
            int r5 = r4.length;
            int r6 = 0;
        L3:
            if (r6 >= r5) goto L5;
            r3.append(CharMatcher.a(r4[r6]));
            r6 = r6 + 1;
            goto L3
        L5:
            r3.append("\")");
            return r3.toString();
        }
    }

    private static final class Ascii extends NamedFastMatcher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Ascii f35655b = null;

        static {
            f35655b = new Ascii();
        }

        Ascii() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            if (r3 > 127) goto L6;
            return true;
        L6:
            return false;
        }
    }

    @J2ktIncompatible
    @GwtIncompatible
    private static final class BitSetMatcher extends NamedFastMatcher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BitSet f35656b;

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            return this.f35656b.get(r3);
        }
    }

    private static final class BreakingWhitespace extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CharMatcher f35657a = null;

        static {
            f35657a = new BreakingWhitespace();
        }

        private BreakingWhitespace() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.e((Character) r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r4) {
            if (r4 != ' ') goto L5;
        L25:
            return true;
        L5:
            if (r4 == 133) goto L25;
            if (r4 == 5760) goto L25;
            if (r4 != 8199) goto L11;
        L24:
            return false;
        L11:
            if (r4 == 8287) goto L25;
            if (r4 == 12288) goto L25;
            if (r4 == 8232) goto L25;
            if (r4 == 8233) goto L25;
            switch(r4) {
                case 9: goto L25;
                case 10: goto L25;
                case 11: goto L25;
                case 12: goto L25;
                case 13: goto L25;
                default: goto L20;
            };
        L20:
            if (r4 < 8192) goto L24;
            if (r4 > 8202) goto L24;
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.breakingWhitespace()";
        }
    }

    private static final class Digit extends RangesMatcher {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final Digit f35658d = null;

        static {
            f35658d = new Digit();
        }

        private Digit() {
            super("CharMatcher.digit()", y(), x());
        }

        private static char[] x() {
            char[] r3 = new char[37];
            int r4 = 0;
        L3:
            if (r4 >= 37) goto L5;
            r3[r4] = (char) ("0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".charAt(r4) + '\t');
            r4 = r4 + 1;
            goto L3
        L5:
            return r3;
        }

        private static char[] y() {
            return "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".toCharArray();
        }
    }

    static abstract class FastMatcher extends CharMatcher {
        FastMatcher() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.e((Character) r3);
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher r() {
            return new NegatedFastMatcher(this);
        }
    }

    private static final class ForPredicate extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Predicate f35659a;

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return e((Character) r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean e(Character r3) {
            return this.f35659a.apply(Preconditions.t(r3));
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            return this.f35659a.apply(Character.valueOf(r3));
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.forPredicate(" + this.f35659a + ")";
        }
    }

    private static final class InRange extends FastMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f35660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f35661b;

        InRange(char r3, char r4) {
            if (r4 < r3) goto L5;
            boolean r5 = true;
        L6:
            Preconditions.d(r5);
            this.f35660a = r3;
            this.f35661b = r4;
            return;
        L5:
            r5 = false;
            goto L6
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            if (this.f35660a <= r3) goto L5;
            return false;
        L5:
            if (r3 > this.f35661b) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.inRange('" + CharMatcher.a(this.f35660a) + "', '" + CharMatcher.a(this.f35661b) + "')";
        }
    }

    private static final class Invisible extends RangesMatcher {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final Invisible f35662d = null;

        static {
            f35662d = new Invisible();
        }

        private Invisible() {
            super("CharMatcher.invisible()", "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u0890\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9".toCharArray(), "  \u00ad\u0605\u061c\u06dd\u070f\u0891\u08e2\u1680\u180e\u200f \u2064\u206f\u3000\uf8ff\ufeff\ufffb".toCharArray());
        }
    }

    private static final class Is extends FastMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f35663a;

        Is(char r3) {
            this.f35663a = r3;
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher b(CharMatcher r3) {
            if (r3.o(this.f35663a) == false) goto L6;
            return this;
        L6:
            return CharMatcher.s();
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            if (r3 != this.f35663a) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public CharMatcher r() {
            return CharMatcher.m(this.f35663a);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.is('" + CharMatcher.a(this.f35663a) + "')";
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher u(CharMatcher r3) {
            if (r3.o(this.f35663a) == false) goto L6;
            return r3;
        L6:
            return super.u(r3);
        }
    }

    private static final class IsEither extends FastMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f35664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f35665b;

        IsEither(char r3, char r4) {
            this.f35664a = r3;
            this.f35665b = r4;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            if (r3 != this.f35664a) goto L5;
            return true;
        L5:
            if (r3 == this.f35665b) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.anyOf(\"" + CharMatcher.a(this.f35664a) + CharMatcher.a(this.f35665b) + "\")";
        }
    }

    private static final class IsNot extends FastMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f35666a;

        IsNot(char r3) {
            this.f35666a = r3;
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher b(CharMatcher r3) {
            if (r3.o(this.f35666a) == true) goto L5;
            return r3;
        L5:
            return super.b(r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            if (r3 == this.f35666a) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public CharMatcher r() {
            return CharMatcher.k(this.f35666a);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.isNot('" + CharMatcher.a(this.f35666a) + "')";
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher u(CharMatcher r3) {
            if (r3.o(this.f35666a) == true) goto L5;
            return this;
        L5:
            return CharMatcher.c();
        }
    }

    private static final class JavaDigit extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final JavaDigit f35667a = null;

        static {
            f35667a = new JavaDigit();
        }

        private JavaDigit() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.e((Character) r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            return Character.isDigit(r3);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaDigit()";
        }
    }

    private static final class JavaIsoControl extends NamedFastMatcher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final JavaIsoControl f35668b = null;

        static {
            f35668b = new JavaIsoControl();
        }

        private JavaIsoControl() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            if (r3 > 31) goto L5;
            return true;
        L5:
            if (r3 >= 127) goto L7;
            return false;
        L7:
            if (r3 <= 159) goto L14;
            return false;
        L14:
            return true;
        }
    }

    private static final class JavaLetter extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final JavaLetter f35669a = null;

        static {
            f35669a = new JavaLetter();
        }

        private JavaLetter() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.e((Character) r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            return Character.isLetter(r3);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLetter()";
        }
    }

    private static final class JavaLetterOrDigit extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final JavaLetterOrDigit f35670a = null;

        static {
            f35670a = new JavaLetterOrDigit();
        }

        private JavaLetterOrDigit() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.e((Character) r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            return Character.isLetterOrDigit(r3);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }
    }

    private static final class JavaLowerCase extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final JavaLowerCase f35671a = null;

        static {
            f35671a = new JavaLowerCase();
        }

        private JavaLowerCase() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.e((Character) r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            return Character.isLowerCase(r3);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLowerCase()";
        }
    }

    private static final class JavaUpperCase extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final JavaUpperCase f35672a = null;

        static {
            f35672a = new JavaUpperCase();
        }

        private JavaUpperCase() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.e((Character) r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            return Character.isUpperCase(r3);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaUpperCase()";
        }
    }

    static abstract class NamedFastMatcher extends FastMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f35673a;

        NamedFastMatcher(String r3) {
            this.f35673a = (String) Preconditions.t(r3);
        }

        @Override // com.google.common.base.CharMatcher
        public final String toString() {
            return this.f35673a;
        }
    }

    private static class Negated extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CharMatcher f35674a;

        Negated(CharMatcher r3) {
            this.f35674a = (CharMatcher) Preconditions.t(r3);
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.e((Character) r3);
        }

        @Override // com.google.common.base.CharMatcher
        public int g(CharSequence r3) {
            return r3.length() - this.f35674a.g(r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            return !this.f35674a.o(r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean p(CharSequence r3) {
            return this.f35674a.q(r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean q(CharSequence r3) {
            return this.f35674a.p(r3);
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher r() {
            return this.f35674a;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return this.f35674a + ".negate()";
        }
    }

    static class NegatedFastMatcher extends Negated {
        NegatedFastMatcher(CharMatcher r3) {
            super(r3);
        }
    }

    private static final class None extends NamedFastMatcher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final None f35675b = null;

        static {
            f35675b = new None();
        }

        private None() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher b(CharMatcher r3) {
            Preconditions.t(r3);
            return this;
        }

        @Override // com.google.common.base.CharMatcher
        public int g(CharSequence r3) {
            Preconditions.t(r3);
            return 0;
        }

        @Override // com.google.common.base.CharMatcher
        public int i(CharSequence r3) {
            Preconditions.t(r3);
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        public int j(CharSequence r3, int r4) {
            Preconditions.w(r4, r3.length());
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            return false;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean p(CharSequence r3) {
            if (r3.length() != 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean q(CharSequence r3) {
            Preconditions.t(r3);
            return true;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public CharMatcher r() {
            return CharMatcher.c();
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher u(CharMatcher r3) {
            return (CharMatcher) Preconditions.t(r3);
        }
    }

    private static final class Or extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CharMatcher f35676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final CharMatcher f35677b;

        Or(CharMatcher r3, CharMatcher r4) {
            this.f35676a = (CharMatcher) Preconditions.t(r3);
            this.f35677b = (CharMatcher) Preconditions.t(r4);
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.e((Character) r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            if (this.f35676a.o(r3) == false) goto L5;
            return true;
        L5:
            if (this.f35677b.o(r3) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.or(" + this.f35676a + ", " + this.f35677b + ")";
        }
    }

    private static class RangesMatcher extends CharMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f35678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char[] f35679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final char[] f35680c;

        RangesMatcher(String r5, char[] r6, char[] r7) {
            this.f35678a = r5;
            this.f35679b = r6;
            this.f35680c = r7;
            if (r6.length != r7.length) goto L5;
            boolean r8 = true;
        L6:
            Preconditions.d(r8);
            int r9 = 0;
        L8:
            if (r9 >= r6.length) goto L21;
            if (r6[r9] > r7[r9]) goto L12;
            boolean r3 = true;
        L13:
            Preconditions.d(r3);
            int r4 = r9 + 1;
            if (r4 >= r6.length) goto L20;
            if (r7[r9] >= r6[r4]) goto L18;
            boolean r10 = true;
        L19:
            Preconditions.d(r10);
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

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object r3) {
            return super.e((Character) r3);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r4) {
            int r3 = Arrays.binarySearch(this.f35679b, r4);
            if (r3 < 0) goto L5;
            return true;
        L5:
            int r5 = (~r3) - 1;
            if (r5 >= 0) goto L8;
            return false;
        L8:
            if (r4 > this.f35680c[r5]) goto L12;
            return true;
        L12:
            return false;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return this.f35678a;
        }
    }

    private static final class SingleWidth extends RangesMatcher {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final SingleWidth f35681d = null;

        static {
            f35681d = new SingleWidth();
        }

        private SingleWidth() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺﷿\ufeffￜ".toCharArray());
        }
    }

    @VisibleForTesting
    static final class Whitespace extends NamedFastMatcher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int f35682b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final Whitespace f35683c = null;

        static {
            f35682b = Integer.numberOfLeadingZeros(31);
            f35683c = new Whitespace();
        }

        Whitespace() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.google.common.base.CharMatcher
        public boolean o(char r3) {
            if ("\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * r3) >>> f35682b) != r3) goto L6;
            return true;
        L6:
            return false;
        }
    }

    protected CharMatcher() {
    }

    static /* synthetic */ String a(char r3) {
        return v(r3);
    }

    public static CharMatcher c() {
        return Any.f35653b;
    }

    public static CharMatcher d(CharSequence r4) {
        int r3 = r4.length();
        if (r3 == 0) goto L15;
        if (r3 == 1) goto L13;
        if (r3 == 2) goto L11;
        return new AnyOf(r4);
    L11:
        return l(r4.charAt(0), r4.charAt(1));
    L13:
        return k(r4.charAt(0));
    L15:
        return s();
    }

    public static CharMatcher f() {
        return Ascii.f35655b;
    }

    public static CharMatcher h(char r3, char r4) {
        return new InRange(r3, r4);
    }

    public static CharMatcher k(char r3) {
        return new Is(r3);
    }

    private static IsEither l(char r3, char r4) {
        return new IsEither(r3, r4);
    }

    public static CharMatcher m(char r3) {
        return new IsNot(r3);
    }

    public static CharMatcher n() {
        return JavaIsoControl.f35668b;
    }

    public static CharMatcher s() {
        return None.f35675b;
    }

    public static CharMatcher t(CharSequence r3) {
        return d(r3).r();
    }

    private static String v(char r6) {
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

    public static CharMatcher w() {
        return Whitespace.f35683c;
    }

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object r3) {
        return e((Character) r3);
    }

    public CharMatcher b(CharMatcher r3) {
        return new And(this, r3);
    }

    public boolean e(Character r3) {
        return o(r3.charValue());
    }

    public int g(CharSequence r4) {
        int r3 = 0;
        int r5 = 0;
    L4:
        if (r3 >= r4.length()) goto L9;
        if (o(r4.charAt(r3)) == false) goto L8;
        r5 = r5 + 1;
    L8:
        r3 = r3 + 1;
        goto L4
    L9:
        return r5;
    }

    public int i(CharSequence r3) {
        return j(r3, 0);
    }

    public int j(CharSequence r3, int r4) {
        int r5 = r3.length();
        Preconditions.w(r4, r5);
    L3:
        if (r4 >= r5) goto L8;
        if (o(r3.charAt(r4)) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return r4;
    L8:
        return -1;
    }

    public abstract boolean o(char r3);

    public boolean p(CharSequence r4) {
        int r3 = r4.length() - 1;
    L3:
        if (r3 < 0) goto L9;
        if (o(r4.charAt(r3)) == false) goto L6;
        r3 = r3 - 1;
        goto L3
    L6:
        return false;
    L9:
        return true;
    }

    public boolean q(CharSequence r3) {
        if (i(r3) != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public CharMatcher r() {
        return new Negated(this);
    }

    public String toString() {
        return super.toString();
    }

    public CharMatcher u(CharMatcher r3) {
        return new Or(this, r3);
    }
}
