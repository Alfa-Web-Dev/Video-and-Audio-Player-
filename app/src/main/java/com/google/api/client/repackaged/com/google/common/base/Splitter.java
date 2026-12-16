package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.Beta;
import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
public final class Splitter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharMatcher f35416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f35417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Strategy f35418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f35419d;

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.Splitter$2, reason: invalid class name */
    final class AnonymousClass2 implements Strategy {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f35422a;

        @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.Strategy
        public /* bridge */ /* synthetic */ Iterator a(Splitter r3, CharSequence r4) {
            return b(r3, r4);
        }

        public SplittingIterator b(final Splitter r3, final CharSequence r4) {
            return new AnonymousClass1(this, r3, r4);
        }
    }

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.Splitter$3, reason: invalid class name */
    final class AnonymousClass3 implements Strategy {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Pattern f35424a;

        @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.Strategy
        public /* bridge */ /* synthetic */ Iterator a(Splitter r3, CharSequence r4) {
            return b(r3, r4);
        }

        public SplittingIterator b(final Splitter r3, final CharSequence r4) {
            final Matcher r5 = this.f35424a.matcher(r4);
            return new AnonymousClass1(this, r3, r4, r5);
        }
    }

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.Splitter$4, reason: invalid class name */
    final class AnonymousClass4 implements Strategy {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f35427a;

        @Override // com.google.api.client.repackaged.com.google.common.base.Splitter.Strategy
        public /* bridge */ /* synthetic */ Iterator a(Splitter r3, CharSequence r4) {
            return b(r3, r4);
        }

        public SplittingIterator b(final Splitter r3, final CharSequence r4) {
            return new AnonymousClass1(this, r3, r4);
        }
    }

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.Splitter$5, reason: invalid class name */
    class AnonymousClass5 implements Iterable<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharSequence f35429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Splitter f35430b;

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return Splitter.a(this.f35430b, this.f35429a);
        }

        public String toString() {
            Joiner r3 = Joiner.h(", ");
            StringBuilder r4 = new StringBuilder();
            r4.append('[');
            StringBuilder r5 = r3.c(r4, this);
            r5.append(']');
            return r5.toString();
        }
    }

    @Beta
    public static final class MapSplitter {
    }

    private static abstract class SplittingIterator extends AbstractIterator<String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final CharSequence f35431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final CharMatcher f35432d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f35433e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f35434f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f35435g;

        protected SplittingIterator(Splitter r3, CharSequence r4) {
            this.f35434f = 0;
            this.f35432d = Splitter.b(r3);
            this.f35433e = Splitter.c(r3);
            this.f35435g = Splitter.d(r3);
            this.f35431c = r4;
        }

        @Override // com.google.api.client.repackaged.com.google.common.base.AbstractIterator
        protected /* bridge */ /* synthetic */ Object b() {
            return e();
        }

        protected String e() {
            int r3 = this.f35434f;
        L3:
            int r4 = this.f35434f;
            if (r4 == (-1)) goto L37;
            int r5 = g(r4);
            if (r5 != (-1)) goto L8;
            r5 = this.f35431c.length();
            this.f35434f = -1;
        L9:
            int r6 = this.f35434f;
            if (r6 == r3) goto L11;
        L14:
            if (r3 >= r5) goto L18;
            if (this.f35432d.f(this.f35431c.charAt(r3)) == false) goto L18;
            r3 = r3 + 1;
        L18:
            if (r5 <= r3) goto L23;
            if (this.f35432d.f(this.f35431c.charAt(r5 - 1)) == false) goto L23;
            r5 = r5 - 1;
        L23:
            if (this.f35433e == false) goto L26;
            if (r3 != r5) goto L26;
            r3 = this.f35434f;
        L26:
            int r7 = this.f35435g;
            if (r7 != 1) goto L33;
            r5 = this.f35431c.length();
            this.f35434f = -1;
        L29:
            if (r5 <= r3) goto L35;
            if (this.f35432d.f(this.f35431c.charAt(r5 - 1)) == false) goto L35;
            r5 = r5 - 1;
        L35:
            return this.f35431c.subSequence(r3, r5).toString();
        L33:
            this.f35435g = r7 - 1;
            goto L35
        L11:
            int r8 = r6 + 1;
            this.f35434f = r8;
            if (r8 < this.f35431c.length()) goto L3;
            this.f35434f = -1;
            goto L3
        L8:
            this.f35434f = f(r5);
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
        this(r4, false, CharMatcher.f35362o, Integer.MAX_VALUE);
    }

    static /* synthetic */ Iterator a(Splitter r3, CharSequence r4) {
        return r3.h(r4);
    }

    static /* synthetic */ CharMatcher b(Splitter r3) {
        return r3.f35416a;
    }

    static /* synthetic */ boolean c(Splitter r3) {
        return r3.f35417b;
    }

    static /* synthetic */ int d(Splitter r3) {
        return r3.f35419d;
    }

    public static Splitter e(char r3) {
        return f(CharMatcher.e(r3));
    }

    public static Splitter f(final CharMatcher r3) {
        Preconditions.e(r3);
        return new Splitter(new AnonymousClass1(r3));
    }

    private Iterator h(CharSequence r3) {
        return this.f35418c.a(this, r3);
    }

    public List g(CharSequence r3) {
        Preconditions.e(r3);
        Iterator r4 = h(r3);
        ArrayList r5 = new ArrayList();
    L4:
        if (r4.hasNext() == false) goto L7;
        r5.add(r4.next());
        goto L4
    L7:
        return Collections.unmodifiableList(r5);
    }

    private Splitter(Strategy r3, boolean r4, CharMatcher r5, int r6) {
        this.f35418c = r3;
        this.f35417b = r4;
        this.f35416a = r5;
        this.f35419d = r6;
    }
}
