package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public abstract class CharSource {

    private final class AsByteSource extends ByteSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Charset f37608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSource f37609b;

        @Override // com.google.common.io.ByteSource
        public CharSource a(Charset r3) {
            if (r3.equals(this.f37608a) == false) goto L7;
            return this.f37609b;
        L7:
            return super.a(r3);
        }

        @Override // com.google.common.io.ByteSource
        public InputStream c() {
            return new ReaderInputStream(this.f37609b.b(), this.f37608a, 8192);
        }

        public String toString() {
            return this.f37609b.toString() + ".asByteSource(" + this.f37608a + ")";
        }
    }

    private static class CharSequenceCharSource extends CharSource {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Splitter f37610b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final CharSequence f37611a;

        static {
            f37610b = Splitter.j("\r\n|\n|\r");
        }

        protected CharSequenceCharSource(CharSequence r3) {
            this.f37611a = (CharSequence) Preconditions.t(r3);
        }

        static /* synthetic */ Splitter e() {
            return f37610b;
        }

        private Iterator f() {
            return new AnonymousClass1(this);
        }

        @Override // com.google.common.io.CharSource
        public Reader b() {
            return new CharSequenceReader(this.f37611a);
        }

        @Override // com.google.common.io.CharSource
        public String c() {
            return this.f37611a.toString();
        }

        @Override // com.google.common.io.CharSource
        public Object d(LineProcessor r3) {
            Iterator r4 = f();
        L4:
            if (r4.hasNext() == false) goto L8;
            if (r3.a((String) r4.next()) == true) goto L4;
        L8:
            return r3.getResult();
        }

        public String toString() {
            return "CharSource.wrap(" + Ascii.i(this.f37611a, 30, "...") + ")";
        }
    }

    private static final class ConcatenatedCharSource extends CharSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterable f37614a;

        @Override // com.google.common.io.CharSource
        public Reader b() {
            return new MultiReader(this.f37614a.iterator());
        }

        public String toString() {
            return "CharSource.concat(" + this.f37614a + ")";
        }
    }

    private static final class EmptyCharSource extends StringCharSource {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final EmptyCharSource f37615c = null;

        static {
            f37615c = new EmptyCharSource();
        }

        private EmptyCharSource() {
            super("");
        }

        static /* synthetic */ EmptyCharSource g() {
            return f37615c;
        }

        @Override // com.google.common.io.CharSource.CharSequenceCharSource
        public String toString() {
            return "CharSource.empty()";
        }
    }

    private static class StringCharSource extends CharSequenceCharSource {
        protected StringCharSource(String r3) {
            super(r3);
        }

        @Override // com.google.common.io.CharSource.CharSequenceCharSource, com.google.common.io.CharSource
        public Reader b() {
            return new StringReader((String) this.f37611a);
        }
    }

    protected CharSource() {
    }

    public static CharSource a() {
        return EmptyCharSource.g();
    }

    public abstract Reader b();

    public String c() {
        Closer r3 = Closer.d();
        String r4 = CharStreams.g((Reader) r3.e(b()));     // Catch: Throwable -> L6
        r3.close();
        return r4;
    L6:
        th = move-exception;
    L9:
        th = move-exception;
        r3.close();
        throw th;
    L8:
        throw r3.g(th);     // Catch: Throwable -> L9
    }

    public Object d(LineProcessor r3) {
        Preconditions.t(r3);
        Closer r4 = Closer.d();
        Object r5 = CharStreams.f((Reader) r4.e(b()), r3);     // Catch: Throwable -> L6
        r4.close();
        return r5;
    L6:
        th = move-exception;
    L9:
        th = move-exception;
        r4.close();
        throw th;
    L8:
        throw r4.g(th);     // Catch: Throwable -> L9
    }
}
