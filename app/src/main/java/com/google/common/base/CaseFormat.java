package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract enum CaseFormat extends Enum<CaseFormat> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CaseFormat f35640c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CaseFormat f35641d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CaseFormat f35642e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CaseFormat f35643f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CaseFormat f35644g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ CaseFormat[] f35645h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharMatcher f35646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f35647b;

    private static final class StringConverter extends Converter<String, String> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CaseFormat f35648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CaseFormat f35649c;

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object d(Object r3) {
            return i((String) r3);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object r4) {
            if ((r4 instanceof StringConverter) == false) goto L10;
            StringConverter r5 = (StringConverter) r4;
            if (this.f35648b.equals(r5.f35648b) == false) goto L10;
            if (this.f35649c.equals(r5.f35649c) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Object f(Object r3) {
            return j((String) r3);
        }

        public int hashCode() {
            return this.f35648b.hashCode() ^ this.f35649c.hashCode();
        }

        protected String i(String r3) {
            return this.f35649c.p(this.f35648b, r3);
        }

        protected String j(String r3) {
            return this.f35648b.p(this.f35649c, r3);
        }

        public String toString() {
            return this.f35648b + ".converterTo(" + this.f35649c + ")";
        }
    }

    static {
        final CharMatcher r3 = CharMatcher.k('-');
        final String r4 = "-";
        final String r5 = "LOWER_HYPHEN";
        final int r6 = 0;
        f35640c = new AnonymousClass1(r5, r6, r3, r4);
        final CharMatcher r7 = CharMatcher.k('_');
        final String r8 = "LOWER_UNDERSCORE";
        final int r9 = 1;
        final String r10 = "_";
        f35641d = new AnonymousClass2(r8, r9, r7, r10);
        final CharMatcher r11 = CharMatcher.h('A', 'Z');
        final String r12 = "LOWER_CAMEL";
        final int r13 = 2;
        final String r14 = "";
        f35642e = new AnonymousClass3(r12, r13, r11, r14);
        final int r15 = 3;
        final CharMatcher r16 = CharMatcher.h('A', 'Z');
        final String r17 = "UPPER_CAMEL";
        f35643f = new AnonymousClass4(r17, r15, r16, r14);
        final int r18 = 4;
        final CharMatcher r19 = CharMatcher.k('_');
        final String r20 = "UPPER_UNDERSCORE";
        f35644g = new AnonymousClass5(r20, r18, r19, r10);
        f35645h = d();
    }

    /* synthetic */ CaseFormat(String r3, int r4, CharMatcher r5, String r6, AnonymousClass1 r7) {
        this(r3, r4, r5, r6);
    }

    private static /* synthetic */ CaseFormat[] d() {
        return new CaseFormat[]{f35640c, f35641d, f35642e, f35643f, f35644g};
    }

    static /* synthetic */ String f(String r3) {
        return i(r3);
    }

    private static String i(String r3) {
        if (r3.isEmpty() == false) goto L6;
        return r3;
    L6:
        return Ascii.g(r3.charAt(0)) + Ascii.f(r3.substring(1));
    }

    public static CaseFormat valueOf(String r3) {
        return (CaseFormat) Enum.valueOf(CaseFormat.class, r3);
    }

    public static CaseFormat[] values() {
        return (CaseFormat[]) f35645h.clone();
    }

    String h(CaseFormat r7, String r8) {
        StringBuilder r3 = null;
        int r4 = 0;
        int r5 = -1;
    L3:
        r5 = this.f35646a.j(r8, r5 + 1);
        if (r5 == (-1)) goto L9;
        if (r4 != 0) goto L7;
        r3 = new StringBuilder(r8.length() + (r7.f35647b.length() * 4));
        r3.append(r7.k(r8.substring(r4, r5)));
    L8:
        r3.append(r7.f35647b);
        r4 = this.f35647b.length() + r5;
        goto L3
    L7:
        java.util.Objects.requireNonNull(r3);
        r3.append(r7.o(r8.substring(r4, r5)));
        goto L8
    L9:
        if (r4 == 0) goto L11;
        java.util.Objects.requireNonNull(r3);
        r3.append(r7.o(r8.substring(r4)));
        return r3.toString();
    L11:
        return r7.k(r8);
    }

    String k(String r3) {
        return o(r3);
    }

    abstract String o(String r3);

    public final String p(CaseFormat r3, String r4) {
        Preconditions.t(r3);
        Preconditions.t(r4);
        if (r3 != this) goto L6;
        return r4;
    L6:
        return h(r3, r4);
    }

    private CaseFormat(String r3, int r4, CharMatcher r5, String r6) {
        super(r3, r4);
        this.f35646a = r5;
        this.f35647b = r6;
    }
}
