package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Ascii;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public abstract class ByteSource {

    class AsCharSource extends CharSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Charset f37590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ByteSource f37591b;

        AsCharSource(ByteSource r3, Charset r4) {
            this.f37591b = r3;
            this.f37590a = (Charset) Preconditions.t(r4);
        }

        @Override // com.google.common.io.CharSource
        public Reader b() {
            return new InputStreamReader(this.f37591b.c(), this.f37590a);
        }

        @Override // com.google.common.io.CharSource
        public String c() {
            return new String(this.f37591b.d(), this.f37590a);
        }

        public String toString() {
            return this.f37591b.toString() + ".asCharSource(" + this.f37590a + ")";
        }
    }

    private static class ByteArrayByteSource extends ByteSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final byte[] f37592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f37593b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f37594c;

        ByteArrayByteSource(byte[] r3) {
            this(r3, 0, r3.length);
        }

        @Override // com.google.common.io.ByteSource
        public long b(OutputStream r4) {
            r4.write(this.f37592a, this.f37593b, this.f37594c);
            return this.f37594c;
        }

        @Override // com.google.common.io.ByteSource
        public InputStream c() {
            return new ByteArrayInputStream(this.f37592a, this.f37593b, this.f37594c);
        }

        @Override // com.google.common.io.ByteSource
        public byte[] d() {
            byte[] r3 = this.f37592a;
            int r4 = this.f37593b;
            return Arrays.copyOfRange(r3, r4, this.f37594c + r4);
        }

        @Override // com.google.common.io.ByteSource
        public Optional e() {
            return Optional.i(Long.valueOf(this.f37594c));
        }

        public String toString() {
            return "ByteSource.wrap(" + Ascii.i(BaseEncoding.a().i(this.f37592a, this.f37593b, this.f37594c), 30, "...") + ")";
        }

        ByteArrayByteSource(byte[] r3, int r4, int r5) {
            this.f37592a = r3;
            this.f37593b = r4;
            this.f37594c = r5;
        }
    }

    private static final class ConcatenatedByteSource extends ByteSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterable f37595a;

        @Override // com.google.common.io.ByteSource
        public InputStream c() {
            return new MultiInputStream(this.f37595a.iterator());
        }

        @Override // com.google.common.io.ByteSource
        public Optional e() {
            Iterable r3 = this.f37595a;
            if ((r3 instanceof Collection) == false) goto L5;
            Iterator r4 = r3.iterator();
            long r5 = 0;
        L8:
            if (r4.hasNext() == false) goto L18;
            Optional r6 = ((ByteSource) r4.next()).e();
            if (r6.h() == false) goto L12;
            r5 = r5 + ((Long) r6.g()).longValue();
            if (r5 >= 0) goto L8;
            return Optional.i(Long.MAX_VALUE);
        L12:
            return Optional.d();
        L18:
            return Optional.i(Long.valueOf(r5));
        L5:
            return Optional.d();
        }

        public String toString() {
            return "ByteSource.concat(" + this.f37595a + ")";
        }
    }

    private static final class EmptyByteSource extends ByteArrayByteSource {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final EmptyByteSource f37596d = null;

        static {
            f37596d = new EmptyByteSource();
        }

        EmptyByteSource() {
            super(new byte[0]);
        }

        @Override // com.google.common.io.ByteSource
        public CharSource a(Charset r3) {
            Preconditions.t(r3);
            return CharSource.a();
        }

        @Override // com.google.common.io.ByteSource.ByteArrayByteSource, com.google.common.io.ByteSource
        public byte[] d() {
            return this.f37592a;
        }

        @Override // com.google.common.io.ByteSource.ByteArrayByteSource
        public String toString() {
            return "ByteSource.empty()";
        }
    }

    private final class SlicedByteSource extends ByteSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f37597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f37598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ByteSource f37599c;

        private InputStream f(InputStream r5) {
            long r3 = this.f37597a;
            if (r3 <= 0) goto L17;
            if (ByteStreams.i(r5, r3) >= this.f37597a) goto L17;
            r5.close();
            return new ByteArrayInputStream(new byte[0]);
        L9:
            th = move-exception;
            Closer r4 = Closer.d();
            r4.e(r5);
        L13:
            th = move-exception;
            r4.close();
            throw th;
        L12:
            throw r4.g(th);     // Catch: Throwable -> L13
        L17:
            return ByteStreams.d(r5, this.f37598b);
        }

        @Override // com.google.common.io.ByteSource
        public InputStream c() {
            return f(this.f37599c.c());
        }

        @Override // com.google.common.io.ByteSource
        public Optional e() {
            Optional r3 = this.f37599c.e();
            if (r3.h() == false) goto L7;
            long r4 = ((Long) r3.g()).longValue();
            long r5 = Math.min(this.f37597a, r4);
            return Optional.i(Long.valueOf(Math.min(this.f37598b, r4 - r5)));
        L7:
            return Optional.d();
        }

        public String toString() {
            return this.f37599c.toString() + ".slice(" + this.f37597a + ", " + this.f37598b + ")";
        }
    }

    protected ByteSource() {
    }

    public CharSource a(Charset r3) {
        return new AsCharSource(this, r3);
    }

    public long b(OutputStream r4) {
        Preconditions.t(r4);
        Closer r3 = Closer.d();
        long r5 = ByteStreams.b((InputStream) r3.e(c()), r4);     // Catch: Throwable -> L6
        r3.close();
        return r5;
    L6:
        th = move-exception;
    L9:
        th = move-exception;
        r3.close();
        throw th;
    L8:
        throw r3.g(th);     // Catch: Throwable -> L9
    }

    public abstract InputStream c();

    public byte[] d() {
        Closer r3 = Closer.d();
        InputStream r4 = (InputStream) r3.e(c());     // Catch: Throwable -> L6
        Optional r5 = e();     // Catch: Throwable -> L6
        if (r5.h() == false) goto L8;
        byte[] r6 = ByteStreams.k(r4, ((Long) r5.g()).longValue());     // Catch: Throwable -> L6
    L9:
        r3.close();
        return r6;
    L8:
        r6 = ByteStreams.j(r4);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
    L13:
        th = move-exception;
        r3.close();
        throw th;
    L12:
        throw r3.g(th);     // Catch: Throwable -> L13
    }

    public Optional e() {
        return Optional.d();
    }
}
