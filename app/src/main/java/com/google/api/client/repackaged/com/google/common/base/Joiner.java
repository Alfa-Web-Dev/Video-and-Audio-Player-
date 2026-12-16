package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;
import java.io.IOException;
import java.util.AbstractList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
public class Joiner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35396a;

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.Joiner$1, reason: invalid class name */
    class AnonymousClass1 extends Joiner {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f35397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Joiner f35398c;

        @Override // com.google.api.client.repackaged.com.google.common.base.Joiner
        CharSequence i(Object r3) {
            if (r3 != null) goto L6;
            return this.f35397b;
        L6:
            return this.f35398c.i(r3);
        }
    }

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.Joiner$2, reason: invalid class name */
    class AnonymousClass2 extends Joiner {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Joiner f35399b;

        @Override // com.google.api.client.repackaged.com.google.common.base.Joiner
        public Appendable b(Appendable r3, Iterator r4) {
            Preconditions.f(r3, "appendable");
            Preconditions.f(r4, "parts");
        L4:
            if (r4.hasNext() == false) goto L9;
            Object r5 = r4.next();
            if (r5 == null) goto L4;
            r3.append(this.f35399b.i(r5));
        L9:
            if (r4.hasNext() == false) goto L13;
            Object r6 = r4.next();
            if (r6 == null) goto L9;
            r3.append(Joiner.a(this.f35399b));
            r3.append(this.f35399b.i(r6));
            goto L9
        L13:
            return r3;
        }
    }

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.Joiner$3, reason: invalid class name */
    final class AnonymousClass3 extends AbstractList<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object[] f35400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f35401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f35402c;

        @Override // java.util.AbstractList, java.util.List
        public Object get(int r3) {
            if (r3 == 0) goto L10;
            if (r3 == 1) goto L8;
            return this.f35400a[r3 - 2];
        L8:
            return this.f35402c;
        L10:
            return this.f35401b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f35400a.length + 2;
        }
    }

    public static final class MapJoiner {
    }

    private Joiner(String r3) {
        this.f35396a = (String) Preconditions.e(r3);
    }

    static /* synthetic */ String a(Joiner r3) {
        return r3.f35396a;
    }

    public static Joiner g(char r3) {
        return new Joiner(String.valueOf(r3));
    }

    public static Joiner h(String r3) {
        return new Joiner(r3);
    }

    public Appendable b(Appendable r3, Iterator r4) {
        Preconditions.e(r3);
        if (r4.hasNext() == false) goto L8;
        r3.append(i(r4.next()));
    L6:
        if (r4.hasNext() == false) goto L8;
        r3.append(this.f35396a);
        r3.append(i(r4.next()));
    L8:
        return r3;
    }

    public final StringBuilder c(StringBuilder r3, Iterable r4) {
        return d(r3, r4.iterator());
    }

    public final StringBuilder d(StringBuilder r3, Iterator r4) {
        b(r3, r4);     // Catch: IOException -> L4
        return r3;
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    public final String e(Iterable r3) {
        return f(r3.iterator());
    }

    public final String f(Iterator r3) {
        return d(new StringBuilder(), r3).toString();
    }

    CharSequence i(Object r3) {
        Preconditions.e(r3);
        if ((r3 instanceof CharSequence) == false) goto L7;
        return (CharSequence) r3;
    L7:
        return r3.toString();
    }
}
