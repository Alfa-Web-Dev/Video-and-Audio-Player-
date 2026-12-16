package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.io.Reader;
import java.io.Writer;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final class CharStreams {

    private static final class NullWriter extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final NullWriter f37616a = null;

        static {
            f37616a = new NullWriter();
        }

        private NullWriter() {
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(char r3) {
            return this;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return "CharStreams.nullWriter()";
        }

        @Override // java.io.Writer
        public void write(int r3) {
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence r3) {
            return this;
        }

        @Override // java.io.Writer
        public void write(char[] r3) {
            Preconditions.t(r3);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public /* bridge */ /* synthetic */ Appendable append(char r3) {
            return append(r3);
        }

        @Override // java.io.Writer
        public void write(char[] r3, int r4, int r5) {
            Preconditions.y(r4, r5 + r4, r3.length);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public /* bridge */ /* synthetic */ Appendable append(CharSequence r3) {
            return append(r3);
        }

        @Override // java.io.Writer
        public void write(String r3) {
            Preconditions.t(r3);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public /* bridge */ /* synthetic */ Appendable append(CharSequence r3, int r4, int r5) {
            return append(r3, r4, r5);
        }

        @Override // java.io.Writer
        public void write(String r3, int r4, int r5) {
            Preconditions.y(r4, r5 + r4, r3.length());
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence r3, int r4, int r5) {
            if (r3 != null) goto L4;
            int r6 = 4;
        L5:
            Preconditions.y(r4, r5, r6);
            return this;
        L4:
            r6 = r3.length();
            goto L5
        }
    }

    public static Writer a(Appendable r3) {
        if ((r3 instanceof Writer) == false) goto L7;
        return (Writer) r3;
    L7:
        return new AppendableWriter(r3);
    }

    public static long b(Readable r5, Appendable r6) {
        if ((r5 instanceof Reader) == true) goto L5;
        Preconditions.t(r5);
        Preconditions.t(r6);
        CharBuffer r3 = e();
        long r4 = 0;
    L12:
        if (r5.read(r3) == (-1)) goto L14;
        Java8Compatibility.b(r3);
        r6.append(r3);
        r4 = r4 + ((long) r3.remaining());
        Java8Compatibility.a(r3);
        goto L12
    L14:
        return r4;
    L5:
        if ((r6 instanceof StringBuilder) == false) goto L9;
        return c((Reader) r5, (StringBuilder) r6);
    L9:
        return d((Reader) r5, a(r6));
    }

    static long c(Reader r5, StringBuilder r6) {
        Preconditions.t(r5);
        Preconditions.t(r6);
        char[] r3 = new char[2048];
        long r4 = 0;
    L3:
        int r7 = r5.read(r3);
        if (r7 == (-1)) goto L6;
        r6.append(r3, 0, r7);
        r4 = r4 + ((long) r7);
        goto L3
    L6:
        return r4;
    }

    static long d(Reader r5, Writer r6) {
        Preconditions.t(r5);
        Preconditions.t(r6);
        char[] r3 = new char[2048];
        long r4 = 0;
    L3:
        int r7 = r5.read(r3);
        if (r7 == (-1)) goto L6;
        r6.write(r3, 0, r7);
        r4 = r4 + ((long) r7);
        goto L3
    L6:
        return r4;
    }

    static CharBuffer e() {
        return CharBuffer.allocate(2048);
    }

    public static Object f(Readable r3, LineProcessor r4) {
        Preconditions.t(r3);
        Preconditions.t(r4);
        LineReader r5 = new LineReader(r3);
    L3:
        String r6 = r5.b();
        if (r6 == null) goto L8;
        if (r4.a(r6) == true) goto L3;
    L8:
        return r4.getResult();
    }

    public static String g(Readable r3) {
        return h(r3).toString();
    }

    private static StringBuilder h(Readable r3) {
        StringBuilder r4 = new StringBuilder();
        if ((r3 instanceof Reader) == false) goto L6;
        c((Reader) r3, r4);
        return r4;
    L6:
        b(r3, r4);
        return r4;
    }
}
