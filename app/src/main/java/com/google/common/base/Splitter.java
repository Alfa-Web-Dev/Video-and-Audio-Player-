package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Splitter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharMatcher f35769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f35770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Strategy f35771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f35772d;

    public static final class MapSplitter {
    }

    private static abstract class SplittingIterator extends AbstractIterator<String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final CharSequence f35783c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final CharMatcher f35784d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f35785e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f35786f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f35787g;

        protected SplittingIterator(Splitter r3, CharSequence r4) {
            this.f35786f = 0;
            this.f35784d = Splitter.b(r3);
            this.f35785e = Splitter.c(r3);
            this.f35787g = Splitter.d(r3);
            this.f35783c = r4;
        }

        @Override // com.google.common.base.AbstractIterator
        protected /* bridge */ /* synthetic */ Object b() {
            return e();
        }

        protected String e() {
            int r3 = this.f35786f;
        L3:
            int r4 = this.f35786f;
            if (r4 == (-1)) goto L37;
            int r5 = g(r4);
            if (r5 != (-1)) goto L8;
            r5 = this.f35783c.length();
            this.f35786f = -1;
        L9:
            int r6 = this.f35786f;
            if (r6 == r3) goto L11;
        L14:
            if (r3 >= r5) goto L18;
            if (this.f35784d.o(this.f35783c.charAt(r3)) == false) goto L18;
            r3 = r3 + 1;
        L18:
            if (r5 <= r3) goto L23;
            if (this.f35784d.o(this.f35783c.charAt(r5 - 1)) == false) goto L23;
            r5 = r5 - 1;
        L23:
            if (this.f35785e == false) goto L26;
            if (r3 != r5) goto L26;
            r3 = this.f35786f;
        L26:
            int r7 = this.f35787g;
            if (r7 != 1) goto L33;
            r5 = this.f35783c.length();
            this.f35786f = -1;
        L29:
            if (r5 <= r3) goto L35;
            if (this.f35784d.o(this.f35783c.charAt(r5 - 1)) == false) goto L35;
            r5 = r5 - 1;
        L35:
            return this.f35783c.subSequence(r3, r5).toString();
        L33:
            this.f35787g = r7 - 1;
            goto L35
        L11:
            int r8 = r6 + 1;
            this.f35786f = r8;
            if (r8 <= this.f35783c.length()) goto L3;
            this.f35786f = -1;
            goto L3
        L8:
            this.f35786f = f(r5);
            goto L9
        L37:
            return (String) c();
        }

        abstract int f(int r3);

        abstract int g(int r3);
    }

    private interface Strategy {
        Iterator a(Splitter r3, CharSequence r4);
    }

    private Splitter(Strategy r4) {
        this(r4, false, CharMatcher.s(), Integer.MAX_VALUE);
    }

    static /* synthetic */ Iterator a(Splitter r3, CharSequence r4) {
        return r3.n(r4);
    }

    static /* synthetic */ CharMatcher b(Splitter r3) {
        return r3.f35769a;
    }

    static /* synthetic */ boolean c(Splitter r3) {
        return r3.f35770b;
    }

    static /* synthetic */ int d(Splitter r3) {
        return r3.f35772d;
    }

    public static Splitter e(final int r3) {
        if (r3 <= 0) goto L4;
        boolean r4 = true;
    L5:
        Preconditions.e(r4, "The length may not be less than 1");
        return new Splitter(new AnonymousClass4(r3));
    L4:
        r4 = false;
        goto L5
    }

    public static Splitter g(char r3) {
        return h(CharMatcher.k(r3));
    }

    public static Splitter h(final CharMatcher r3) {
        Preconditions.t(r3);
        return new Splitter(new AnonymousClass1(r3));
    }

    public static Splitter i(final String r4) {
        if (r4.length() == 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.e(r3, "The separator may not be the empty string.");
        if (r4.length() != 1) goto L11;
        return g(r4.charAt(0));
    L11:
        return new Splitter(new AnonymousClass2(r4));
    L5:
        r3 = false;
        goto L6
    }

    public static Splitter j(String r3) {
        return k(Platform.a(r3));
    }

    static Splitter k(final CommonPattern r3) {
        Preconditions.l(!r3.f("").d(), "The pattern may not match the empty string: %s", r3);
        return new Splitter(new AnonymousClass3(r3));
    }

    private Iterator n(CharSequence r3) {
        return this.f35771c.a(this, r3);
    }

    public Splitter f() {
        return new Splitter(this.f35771c, true, this.f35769a, this.f35772d);
    }

    public Iterable l(final CharSequence r3) {
        Preconditions.t(r3);
        return new AnonymousClass5(this, r3);
    }

    public List m(CharSequence r3) {
        Preconditions.t(r3);
        Iterator r4 = n(r3);
        ArrayList r5 = new ArrayList();
    L4:
        if (r4.hasNext() == false) goto L7;
        r5.add((String) r4.next());
        goto L4
    L7:
        return Collections.unmodifiableList(r5);
    }

    public Splitter o() {
        return p(CharMatcher.w());
    }

    public Splitter p(CharMatcher r5) {
        Preconditions.t(r5);
        return new Splitter(this.f35771c, this.f35770b, r5, this.f35772d);
    }

    private Splitter(Strategy r3, boolean r4, CharMatcher r5, int r6) {
        this.f35771c = r3;
        this.f35770b = r4;
        this.f35769a = r5;
        this.f35772d = r6;
    }
}
