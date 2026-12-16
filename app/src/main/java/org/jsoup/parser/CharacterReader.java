package org.jsoup.parser;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import org.jsoup.UncheckedIOException;
import org.jsoup.helper.Validate;

/* JADX INFO: loaded from: classes6.dex */
public final class CharacterReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[] f99063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Reader f99064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f99065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f99066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f99067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f99068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f99069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String[] f99070h;

    public CharacterReader(Reader r3, int r4) {
        this.f99070h = new String[512];
        Validate.e(r3);
        Validate.b(r3.markSupported());
        this.f99064b = r3;
        if (r4 <= 32768) goto L5;
        r4 = 32768;
    L5:
        this.f99063a = new char[r4];
        b();
    }

    private void b() {
        int r3 = this.f99067e;
        if (r3 < this.f99066d) goto L19;
        this.f99064b.skip(r3);     // Catch: IOException -> L12
        this.f99064b.mark(32768);     // Catch: IOException -> L12
        int r4 = this.f99064b.read(this.f99063a);     // Catch: IOException -> L12
        this.f99064b.reset();     // Catch: IOException -> L12
        if (r4 == (-1)) goto L14;
        this.f99065c = r4;     // Catch: IOException -> L12
        this.f99068f += this.f99067e;     // Catch: IOException -> L12
        this.f99067e = 0;     // Catch: IOException -> L12
        this.f99069g = 0;     // Catch: IOException -> L12
        if (r4 <= 24576) goto L10;
        r4 = 24576;
    L10:
        this.f99066d = r4;     // Catch: IOException -> L12
        return;
    L14:
        return;
    L12:
        e = move-exception;
        throw new UncheckedIOException(e);
    }

    private static String c(char[] r5, String[] r6, int r7, int r8) {
        if (r8 <= 12) goto L7;
        return new String(r5, r7, r8);
    L7:
        if (r8 >= 1) goto L10;
        return "";
    L10:
        int r3 = 0;
        int r4 = r7;
        int r9 = 0;
    L11:
        if (r3 >= r8) goto L13;
        r9 = (r9 * 31) + r5[r4];
        r3 = r3 + 1;
        r4 = r4 + 1;
        goto L11
    L13:
        int r10 = r9 & (r6.length - 1);
        String r11 = r6[r10];
        if (r11 != null) goto L18;
        String r12 = new String(r5, r7, r8);
        r6[r10] = r12;
        return r12;
    L18:
        if (k(r5, r7, r8, r11) == false) goto L20;
        return r11;
    L20:
        String r13 = new String(r5, r7, r8);
        r6[r10] = r13;
        return r13;
    }

    private boolean i() {
        if (this.f99067e < this.f99065c) goto L6;
        return true;
    L6:
        return false;
    }

    static boolean k(char[] r4, int r5, int r6, String r7) {
        if (r6 != r7.length()) goto L13;
        int r3 = 0;
    L5:
        int r8 = r6 - 1;
        if (r6 == 0) goto L11;
        int r9 = r5 + 1;
        int r10 = r3 + 1;
        if (r4[r5] != r7.charAt(r3)) goto L9;
        r5 = r9;
        r6 = r8;
        r3 = r10;
        goto L5
    L9:
        return false;
    L11:
        return true;
    L13:
        return false;
    }

    public void a() {
        this.f99067e++;
    }

    public String d(char r4) {
        int r5 = j(r4);
        if (r5 == (-1)) goto L7;
        String r3 = c(this.f99063a, this.f99070h, this.f99067e, r5);
        this.f99067e += r5;
        return r3;
    L7:
        return f();
    }

    public String e(char... r8) {
        b();
        int r3 = this.f99067e;
        int r4 = this.f99065c;
        char[] r5 = this.f99063a;
    L4:
        if (this.f99067e >= r4) goto L12;
        int r6 = r8.length;
        int r7 = 0;
    L6:
        if (r7 >= r6) goto L11;
        if (r5[this.f99067e] == r8[r7]) goto L12;
        r7 = r7 + 1;
        goto L6
    L11:
        this.f99067e++;
    L12:
        int r9 = this.f99067e;
        if (r9 > r3) goto L15;
        return "";
    L15:
        return c(this.f99063a, this.f99070h, r3, r9 - r3);
    }

    String f() {
        b();
        char[] r3 = this.f99063a;
        String[] r4 = this.f99070h;
        int r5 = this.f99067e;
        String r6 = c(r3, r4, r5, this.f99065c - r5);
        this.f99067e = this.f99065c;
        return r6;
    }

    public char g() {
        b();
        if (i() == false) goto L7;
        return 65535;
    L7:
        return this.f99063a[this.f99067e];
    }

    public boolean h() {
        b();
        if (this.f99067e < this.f99065c) goto L6;
        return true;
    L6:
        return false;
    }

    int j(char r3) {
        b();
        int r4 = this.f99067e;
    L4:
        if (r4 >= this.f99065c) goto L10;
        if (r3 == this.f99063a[r4]) goto L8;
        r4 = r4 + 1;
        goto L4
    L8:
        return r4 - this.f99067e;
    L10:
        return -1;
    }

    public String toString() {
        char[] r3 = this.f99063a;
        int r4 = this.f99067e;
        return new String(r3, r4, this.f99065c - r4);
    }

    public CharacterReader(String r3) {
        this(new StringReader(r3), r3.length());
    }
}
