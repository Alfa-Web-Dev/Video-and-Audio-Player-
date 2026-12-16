package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class Joiner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35727a;

    /* JADX INFO: renamed from: com.google.common.base.Joiner$2, reason: invalid class name */
    class AnonymousClass2 extends Joiner {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Joiner f35730b;

        @Override // com.google.common.base.Joiner
        public Appendable b(Appendable r3, Iterator r4) {
            Preconditions.u(r3, "appendable");
            Preconditions.u(r4, "parts");
        L4:
            if (r4.hasNext() == false) goto L9;
            Object r5 = r4.next();
            if (r5 == null) goto L4;
            r3.append(this.f35730b.h(r5));
        L9:
            if (r4.hasNext() == false) goto L13;
            Object r6 = r4.next();
            if (r6 == null) goto L9;
            r3.append(Joiner.a(this.f35730b));
            r3.append(this.f35730b.h(r6));
            goto L9
        L13:
            return r3;
        }

        @Override // com.google.common.base.Joiner
        public Joiner i(String r3) {
            throw new UnsupportedOperationException("already specified skipNulls");
        }

        @Override // com.google.common.base.Joiner
        public MapJoiner j(String r3) {
            throw new UnsupportedOperationException("can't use .skipNulls() with maps");
        }
    }

    public static final class MapJoiner {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Joiner f35734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f35735b;

        /* synthetic */ MapJoiner(Joiner r3, String r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        public Appendable a(Appendable r4, Iterator r5) {
            Preconditions.t(r4);
            if (r5.hasNext() == false) goto L8;
            Map.Entry r3 = (Map.Entry) r5.next();
            r4.append(this.f35734a.h(r3.getKey()));
            r4.append(this.f35735b);
            r4.append(this.f35734a.h(r3.getValue()));
        L6:
            if (r5.hasNext() == false) goto L8;
            r4.append(Joiner.a(this.f35734a));
            Map.Entry r6 = (Map.Entry) r5.next();
            r4.append(this.f35734a.h(r6.getKey()));
            r4.append(this.f35735b);
            r4.append(this.f35734a.h(r6.getValue()));
        L8:
            return r4;
        }

        public StringBuilder b(StringBuilder r3, Iterable r4) {
            return c(r3, r4.iterator());
        }

        public StringBuilder c(StringBuilder r3, Iterator r4) {
            a(r3, r4);     // Catch: IOException -> L4
            return r3;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        private MapJoiner(Joiner r3, String r4) {
            this.f35734a = r3;
            this.f35735b = (String) Preconditions.t(r4);
        }
    }

    /* synthetic */ Joiner(Joiner r3, AnonymousClass1 r4) {
        this(r3);
    }

    static /* synthetic */ String a(Joiner r3) {
        return r3.f35727a;
    }

    private static Iterable e(final Object r3, final Object r4, final Object[] r5) {
        Preconditions.t(r5);
        return new AnonymousClass3(r5, r3, r4);
    }

    public static Joiner f(char r3) {
        return new Joiner(String.valueOf(r3));
    }

    public static Joiner g(String r3) {
        return new Joiner(r3);
    }

    public Appendable b(Appendable r3, Iterator r4) {
        Preconditions.t(r3);
        if (r4.hasNext() == false) goto L8;
        r3.append(h(r4.next()));
    L6:
        if (r4.hasNext() == false) goto L8;
        r3.append(this.f35727a);
        r3.append(h(r4.next()));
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

    CharSequence h(Object r3) {
        java.util.Objects.requireNonNull(r3);
        if ((r3 instanceof CharSequence) == false) goto L7;
        return (CharSequence) r3;
    L7:
        return r3.toString();
    }

    public Joiner i(final String r3) {
        Preconditions.t(r3);
        return new AnonymousClass1(this, this, r3);
    }

    public MapJoiner j(String r3) {
        return new MapJoiner(this, r3, null);
    }

    public final String join(Iterable<? extends Object> r3) {
        return join(r3.iterator());
    }

    private Joiner(String r3) {
        this.f35727a = (String) Preconditions.t(r3);
    }

    public final String join(Iterator<? extends Object> r3) {
        return d(new StringBuilder(), r3).toString();
    }

    public final String join(Object[] r3) {
        return join(Arrays.asList(r3));
    }

    private Joiner(Joiner r3) {
        this.f35727a = r3.f35727a;
    }

    public final String join(@CheckForNull Object r3, @CheckForNull Object r4, Object... r5) {
        return join(e(r3, r4, r5));
    }
}
