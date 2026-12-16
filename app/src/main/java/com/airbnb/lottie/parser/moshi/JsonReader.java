package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public abstract class JsonReader implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f23164g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f23165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f23166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String[] f23167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f23168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f23169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f23170f;

    public static final class Options {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String[] f23171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final okio.Options f23172b;

        private Options(String[] r3, okio.Options r4) {
            this.f23171a = r3;
            this.f23172b = r4;
        }

        public static Options a(String... r4) {
            ByteString[] r3 = new ByteString[r4.length];     // Catch: IOException -> L8
            Buffer r5 = new Buffer();     // Catch: IOException -> L8
            int r6 = 0;
        L4:
            if (r6 >= r4.length) goto L6;
            JsonReader.a(r5, r4[r6]);     // Catch: IOException -> L8
            r5.readByte();     // Catch: IOException -> L8
            r3[r6] = r5.S();     // Catch: IOException -> L8
            r6 = r6 + 1;     // Catch: IOException -> L8
            goto L4
        L6:
            return new Options((String[]) r4.clone(), okio.Options.s(r3));
        L8:
            e = move-exception;
            throw new AssertionError(e);
        }
    }

    public static final enum Token extends Enum<Token> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Token f23173a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Token f23174b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Token f23175c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Token f23176d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Token f23177e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Token f23178f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Token f23179g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Token f23180h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Token f23181i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Token f23182j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final /* synthetic */ Token[] f23183k = null;

        static {
            f23173a = new Token("BEGIN_ARRAY", 0);
            f23174b = new Token("END_ARRAY", 1);
            f23175c = new Token("BEGIN_OBJECT", 2);
            f23176d = new Token("END_OBJECT", 3);
            f23177e = new Token("NAME", 4);
            f23178f = new Token("STRING", 5);
            f23179g = new Token("NUMBER", 6);
            f23180h = new Token("BOOLEAN", 7);
            f23181i = new Token("NULL", 8);
            f23182j = new Token("END_DOCUMENT", 9);
            f23183k = d();
        }

        private Token(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Token[] d() {
            return new Token[]{f23173a, f23174b, f23175c, f23176d, f23177e, f23178f, f23179g, f23180h, f23181i, f23182j};
        }

        public static Token valueOf(String r3) {
            return (Token) Enum.valueOf(Token.class, r3);
        }

        public static Token[] values() {
            return (Token[]) f23183k.clone();
        }
    }

    static {
        f23164g = new String[128];
        int r3 = 0;
    L4:
        if (r3 > 31) goto L6;
        f23164g[r3] = String.format("\\u%04x", new Object[]{Integer.valueOf(r3)});
        r3 = r3 + 1;
        goto L4
    L6:
        String[] r4 = f23164g;
        r4[34] = "\\\"";
        r4[92] = "\\\\";
        r4[9] = "\\t";
        r4[8] = "\\b";
        r4[10] = "\\n";
        r4[13] = "\\r";
        r4[12] = "\\f";
    }

    JsonReader() {
        this.f23166b = new int[32];
        this.f23167c = new String[32];
        this.f23168d = new int[32];
    }

    private static void K(BufferedSink r7, String r8) {
        String[] r3 = f23164g;
        r7.writeByte(34);
        int r4 = r8.length();
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r4) goto L19;
        char r9 = r8.charAt(r5);
        if (r9 >= 128) goto L10;
        String r10 = r3[r9];
        if (r10 == null) goto L18;
    L15:
        if (r6 >= r5) goto L17;
        r7.o(r8, r6, r5);
    L17:
        r7.o0(r10);
        r6 = r5 + 1;
    L18:
        r5 = r5 + 1;
        goto L3
    L10:
        if (r9 != 8232) goto L13;
        r10 = "\\u2028";
        goto L15
    L13:
        if (r9 != 8233) goto L18;
        r10 = "\\u2029";
        goto L15
    L19:
        if (r6 >= r4) goto L21;
        r7.o(r8, r6, r4);
    L21:
        r7.writeByte(34);
    }

    static /* synthetic */ void a(BufferedSink r3, String r4) {
        K(r3, r4);
    }

    public static JsonReader y(BufferedSource r3) {
        return new JsonUtf8Reader(r3);
    }

    public abstract Token B();

    final void D(int r4) {
        int r3 = this.f23165a;
        int[] r5 = this.f23166b;
        if (r3 == r5.length) goto L5;
    L9:
        int[] r6 = this.f23166b;
        int r7 = this.f23165a;
        this.f23165a = r7 + 1;
        r6[r7] = r4;
        return;
    L5:
        if (r3 == 256) goto L8;
        this.f23166b = Arrays.copyOf(r5, r5.length * 2);
        String[] r8 = this.f23167c;
        this.f23167c = (String[]) Arrays.copyOf(r8, r8.length * 2);
        int[] r9 = this.f23168d;
        this.f23168d = Arrays.copyOf(r9, r9.length * 2);
        goto L9
    L8:
        throw new JsonDataException("Nesting too deep at " + getPath());
    }

    public abstract int H(Options r3);

    public abstract void I();

    public abstract void J();

    final JsonEncodingException M(String r3) {
        throw new JsonEncodingException(r3 + " at path " + getPath());
    }

    public abstract void d();

    public final String getPath() {
        return JsonScope.a(this.f23165a, this.f23166b, this.f23167c, this.f23168d);
    }

    public abstract void h();

    public abstract void k();

    public abstract void l();

    public abstract boolean m();

    public abstract boolean n();

    public abstract double p();

    public abstract int q();

    public abstract String r();

    public abstract String t();
}
