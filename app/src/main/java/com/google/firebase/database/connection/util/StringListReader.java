package com.google.firebase.database.connection.util;

import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class StringListReader extends Reader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f43137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f43138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f43139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f43140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f43141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f43142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f43143g;

    public StringListReader() {
        this.f43137a = null;
        this.f43138b = false;
        this.f43141e = this.f43139c;
        this.f43142f = this.f43140d;
        this.f43143g = false;
        this.f43137a = new ArrayList();
    }

    private long g(long r8) {
        long r3 = 0;
    L4:
        if (this.f43140d >= this.f43137a.size()) goto L11;
        if (r3 >= r8) goto L11;
        long r4 = r8 - r3;
        long r5 = l();
        if (r4 < r5) goto L9;
        r3 = r3 + r5;
        this.f43139c = 0;
        this.f43140d++;
        goto L4
    L9:
        this.f43139c = (int) (((long) this.f43139c) + r4);
        r3 = r3 + r4;
    L11:
        return r3;
    }

    private void h() {
        if (this.f43138b == true) goto L10;
        if (this.f43143g == false) goto L8;
        return;
    L8:
        throw new IOException("Reader needs to be frozen before read operations can be called");
    L10:
        throw new IOException("Stream already closed");
    }

    private String k() {
        if (this.f43140d < this.f43137a.size()) goto L5;
        return null;
    L5:
        return (String) this.f43137a.get(this.f43140d);
    }

    private int l() {
        String r3 = k();
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.length() - this.f43139c;
    }

    public void b(String r3) {
        if (this.f43143g == true) goto L9;
        if (r3.length() <= 0) goto L10;
        this.f43137a.add(r3);
        return;
    L10:
        return;
    L9:
        throw new IllegalStateException("Trying to add string after reading");
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        h();
        this.f43138b = true;
    }

    public void m() {
        if (this.f43143g == true) goto L7;
        this.f43143g = true;
        return;
    L7:
        throw new IllegalStateException("Trying to freeze frozen StringListReader");
    }

    @Override // java.io.Reader
    public void mark(int r3) {
        h();
        this.f43141e = this.f43139c;
        this.f43142f = this.f43140d;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader, java.lang.Readable
    public int read(CharBuffer r7) {
        h();
        int r3 = r7.remaining();
        String r4 = k();
        int r5 = 0;
    L3:
        if (r3 <= 0) goto L6;
        if (r4 == null) goto L6;
        int r6 = Math.min(r4.length() - this.f43139c, r3);
        String r8 = (String) this.f43137a.get(this.f43140d);
        int r9 = this.f43139c;
        r7.put(r8, r9, r9 + r6);
        r3 = r3 - r6;
        r5 = r5 + r6;
        g(r6);
        r4 = k();
    L6:
        if (r5 > 0) goto L11;
        if (r4 != null) goto L11;
        return -1;
    L11:
        return r5;
    }

    @Override // java.io.Reader
    public boolean ready() {
        h();
        return true;
    }

    @Override // java.io.Reader
    public void reset() {
        this.f43139c = this.f43141e;
        this.f43140d = this.f43142f;
    }

    @Override // java.io.Reader
    public long skip(long r3) {
        h();
        return g(r3);
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        Iterator r4 = this.f43137a.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        r3.append((String) r4.next());
        goto L4
    L7:
        return r3.toString();
    }

    @Override // java.io.Reader
    public int read() {
        h();
        String r3 = k();
        if (r3 != null) goto L6;
        return -1;
    L6:
        char r4 = r3.charAt(this.f43139c);
        g(1);
        return r4;
    }

    @Override // java.io.Reader
    public int read(char[] r7, int r8, int r9) {
        h();
        String r3 = k();
        int r4 = 0;
    L3:
        if (r3 == null) goto L6;
        if (r4 >= r9) goto L6;
        int r5 = Math.min(l(), r9 - r4);
        int r6 = this.f43139c;
        r3.getChars(r6, r6 + r5, r7, r8 + r4);
        r4 = r4 + r5;
        g(r5);
        r3 = k();
    L6:
        if (r4 > 0) goto L11;
        if (r3 != null) goto L11;
        return -1;
    L11:
        return r4;
    }
}
