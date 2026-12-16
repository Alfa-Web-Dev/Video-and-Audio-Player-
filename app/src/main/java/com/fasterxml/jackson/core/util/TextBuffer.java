package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.io.NumberInput;
import java.math.BigDecimal;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class TextBuffer {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final char[] f32084l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BufferRecycler f32085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private char[] f32086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f32088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f32089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f32090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f32091g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char[] f32092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f32093i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f32094j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private char[] f32095k;

    static {
        f32084l = new char[0];
    }

    public TextBuffer(BufferRecycler r3) {
        this.f32090f = false;
        this.f32085a = r3;
    }

    private void A(int r6) {
        int r3 = this.f32088d;
        this.f32088d = 0;
        char[] r4 = this.f32086b;
        this.f32086b = null;
        int r5 = this.f32087c;
        this.f32087c = -1;
        int r7 = r6 + r3;
        char[] r8 = this.f32092h;
        if (r8 != null) goto L5;
    L6:
        this.f32092h = n(r7);
    L7:
        if (r3 <= 0) goto L9;
        System.arraycopy(r4, r5, this.f32092h, 0, r3);
    L9:
        this.f32091g = 0;
        this.f32093i = r3;
        return;
    L5:
        if (r7 <= r8.length) goto L7;
        goto L6
    }

    private char[] a(int r3) {
        return new char[r3];
    }

    private char[] e() {
        String r3 = this.f32094j;
        if (r3 == null) goto L7;
        return r3.toCharArray();
    L7:
        if (this.f32087c < 0) goto L14;
        int r4 = this.f32088d;
        if (r4 < 1) goto L11;
        char[] r5 = a(r4);
        System.arraycopy(this.f32086b, this.f32087c, r5, 0, this.f32088d);
        return r5;
    L11:
        return f32084l;
    L14:
        int r6 = z();
        if (r6 < 1) goto L17;
        char[] r7 = a(r6);
        ArrayList r8 = this.f32089e;
        if (r8 == null) goto L23;
        int r9 = r8.size();
        int r10 = 0;
        int r11 = 0;
    L21:
        if (r10 >= r9) goto L24;
        char[] r12 = (char[]) this.f32089e.get(r10);
        int r13 = r12.length;
        System.arraycopy(r12, 0, r7, r11, r13);
        r11 = r11 + r13;
        r10 = r10 + 1;
    L24:
        System.arraycopy(this.f32092h, 0, r7, r11, this.f32093i);
        return r7;
    L23:
        r11 = 0;
        goto L24
    L17:
        return f32084l;
    }

    private void f() {
        this.f32090f = false;
        this.f32089e.clear();
        this.f32091g = 0;
        this.f32093i = 0;
    }

    private void l(int r4) {
        if (this.f32089e != null) goto L5;
        this.f32089e = new ArrayList();
    L5:
        char[] r3 = this.f32092h;
        this.f32090f = true;
        this.f32089e.add(r3);
        this.f32091g += r3.length;
        int r5 = r3.length;
        int r6 = r5 >> 1;
        if (r6 < r4) goto L9;
        r4 = r6;
    L9:
        char[] r7 = a(Math.min(262144, r5 + r4));
        this.f32093i = 0;
        this.f32092h = r7;
    }

    private char[] n(int r3) {
        BufferRecycler r4 = this.f32085a;
        if (r4 == null) goto L7;
        return r4.c(BufferRecycler.CharBufferType.f32057d, r3);
    L7:
        return new char[Math.max(r3, 1000)];
    }

    public void b(char r4) {
        if (this.f32087c < 0) goto L5;
        A(16);
    L5:
        this.f32094j = null;
        this.f32095k = null;
        char[] r3 = this.f32092h;
        if (this.f32093i < r3.length) goto L8;
        l(1);
        r3 = this.f32092h;
    L8:
        int r5 = this.f32093i;
        this.f32093i = r5 + 1;
        r3[r5] = r4;
    }

    public void c(String r5, int r6, int r7) {
        if (this.f32087c < 0) goto L5;
        A(r7);
    L5:
        this.f32094j = null;
        this.f32095k = null;
        char[] r3 = this.f32092h;
        int r4 = r3.length;
        int r8 = this.f32093i;
        int r9 = r4 - r8;
        if (r9 < r7) goto L9;
        r5.getChars(r6, r6 + r7, r3, r8);
        this.f32093i += r7;
        return;
    L9:
        if (r9 <= 0) goto L11;
        int r10 = r6 + r9;
        r5.getChars(r6, r10, r3, r8);
        r7 = r7 - r9;
        r6 = r10;
    L11:
        l(r7);
        int r11 = Math.min(this.f32092h.length, r7);
        int r12 = r6 + r11;
        r5.getChars(r6, r12, this.f32092h, 0);
        this.f32093i += r11;
        r7 = r7 - r11;
        if (r7 <= 0) goto L13;
        r6 = r12;
        goto L11
    }

    public void d(char[] r4, int r5, int r6) {
        if (this.f32087c < 0) goto L5;
        A(r6);
    L5:
        this.f32094j = null;
        this.f32095k = null;
        char[] r3 = this.f32092h;
        int r7 = r3.length;
        int r8 = this.f32093i;
        int r9 = r7 - r8;
        if (r9 < r6) goto L9;
        System.arraycopy(r4, r5, r3, r8, r6);
        this.f32093i += r6;
        return;
    L9:
        if (r9 <= 0) goto L11;
        System.arraycopy(r4, r5, r3, r8, r9);
        r5 = r5 + r9;
        r6 = r6 - r9;
    L11:
        l(r6);
        int r10 = Math.min(this.f32092h.length, r6);
        System.arraycopy(r4, r5, this.f32092h, 0, r10);
        this.f32093i += r10;
        r5 = r5 + r10;
        r6 = r6 - r10;
        if (r6 > 0) goto L11;
    }

    public char[] g() {
        char[] r3 = this.f32095k;
        if (r3 != null) goto L6;
        char[] r4 = e();
        this.f32095k = r4;
        return r4;
    L6:
        return r3;
    }

    public BigDecimal h() {
        if (this.f32095k == null) goto L7;
        return new BigDecimal(this.f32095k);
    L7:
        if (this.f32087c < 0) goto L11;
        return new BigDecimal(this.f32086b, this.f32087c, this.f32088d);
    L11:
        if (this.f32091g != 0) goto L15;
        return new BigDecimal(this.f32092h, 0, this.f32093i);
    L15:
        return new BigDecimal(g());
    }

    public double i() {
        return NumberInput.b(j());
    }

    public String j() {
        if (this.f32094j != null) goto L27;
        char[] r3 = this.f32095k;
        if (r3 == null) goto L7;
        this.f32094j = new String(r3);
        goto L27
    L7:
        int r4 = this.f32087c;
        String r5 = "";
        if (r4 < 0) goto L14;
        int r6 = this.f32088d;
        if (r6 >= 1) goto L13;
        this.f32094j = "";
        return "";
    L13:
        this.f32094j = new String(this.f32086b, r4, r6);
        goto L27
    L14:
        int r7 = this.f32091g;
        int r8 = this.f32093i;
        if (r7 != 0) goto L20;
        if (r8 == 0) goto L19;
        r5 = new String(this.f32092h, 0, r8);
    L19:
        this.f32094j = r5;
        goto L27
    L20:
        StringBuilder r9 = new StringBuilder(r7 + r8);
        ArrayList r10 = this.f32089e;
        if (r10 == null) goto L25;
        int r11 = r10.size();
        int r12 = 0;
    L23:
        if (r12 >= r11) goto L25;
        char[] r13 = (char[]) this.f32089e.get(r12);
        r9.append(r13, 0, r13.length);
        r12 = r12 + 1;
    L25:
        r9.append(this.f32092h, 0, this.f32093i);
        this.f32094j = r9.toString();
    L27:
        return this.f32094j;
    }

    public char[] k() {
        this.f32087c = -1;
        this.f32093i = 0;
        this.f32088d = 0;
        this.f32086b = null;
        this.f32094j = null;
        this.f32095k = null;
        if (this.f32090f == false) goto L5;
        f();
    L5:
        char[] r3 = this.f32092h;
        if (r3 != null) goto L9;
        char[] r4 = n(0);
        this.f32092h = r4;
        return r4;
    L9:
        return r3;
    }

    public char[] m() {
        char[] r3 = this.f32092h;
        int r4 = r3.length;
        if (r4 != 262144) goto L5;
        int r5 = 262145;
    L6:
        char[] r6 = a(r5);
        this.f32092h = r6;
        System.arraycopy(r3, 0, r6, 0, r4);
        return this.f32092h;
    L5:
        r5 = Math.min(262144, (r4 >> 1) + r4);
        goto L6
    }

    public char[] o() {
        if (this.f32089e != null) goto L5;
        this.f32089e = new ArrayList();
    L5:
        this.f32090f = true;
        this.f32089e.add(this.f32092h);
        int r3 = this.f32092h.length;
        this.f32091g += r3;
        char[] r4 = a(Math.min(r3 + (r3 >> 1), 262144));
        this.f32093i = 0;
        this.f32092h = r4;
        return r4;
    }

    public char[] p() {
        if (this.f32087c < 0) goto L5;
        A(1);
    L12:
        return this.f32092h;
    L5:
        char[] r3 = this.f32092h;
        if (r3 != null) goto L9;
        this.f32092h = n(0);
        goto L12
    L9:
        if (this.f32093i < r3.length) goto L12;
        l(1);
        goto L12
    }

    public int q() {
        return this.f32093i;
    }

    public char[] r() {
        if (this.f32087c >= 0) goto L5;
        char[] r3 = this.f32095k;
        if (r3 == null) goto L9;
        return r3;
    L9:
        String r4 = this.f32094j;
        if (r4 == null) goto L14;
        char[] r5 = r4.toCharArray();
        this.f32095k = r5;
        return r5;
    L14:
        if (this.f32090f == true) goto L18;
        return this.f32092h;
    L18:
        return g();
    L5:
        return this.f32086b;
    }

    public int s() {
        int r3 = this.f32087c;
        if (r3 < 0) goto L5;
        return r3;
    L5:
        return 0;
    }

    public void t() {
        if (this.f32085a != null) goto L7;
        v();
        return;
    L7:
        if (this.f32092h == null) goto L10;
        v();
        char[] r3 = this.f32092h;
        this.f32092h = null;
        this.f32085a.g(BufferRecycler.CharBufferType.f32057d, r3);
        return;
    }

    public String toString() {
        return j();
    }

    public void u(char[] r3, int r4, int r5) {
        this.f32086b = null;
        this.f32087c = -1;
        this.f32088d = 0;
        this.f32094j = null;
        this.f32095k = null;
        if (this.f32090f == false) goto L6;
        f();
    L8:
        this.f32091g = 0;
        this.f32093i = 0;
        d(r3, r4, r5);
        return;
    L6:
        if (this.f32092h != null) goto L8;
        this.f32092h = n(r5);
        goto L8
    }

    public void v() {
        this.f32087c = -1;
        this.f32093i = 0;
        this.f32088d = 0;
        this.f32086b = null;
        this.f32094j = null;
        this.f32095k = null;
        if (this.f32090f == false) goto L6;
        f();
        return;
    }

    public void w(char[] r3, int r4, int r5) {
        this.f32094j = null;
        this.f32095k = null;
        this.f32086b = r3;
        this.f32087c = r4;
        this.f32088d = r5;
        if (this.f32090f == false) goto L6;
        f();
        return;
    }

    public void x(String r3) {
        this.f32086b = null;
        this.f32087c = -1;
        this.f32088d = 0;
        this.f32094j = r3;
        this.f32095k = null;
        if (this.f32090f == false) goto L5;
        f();
    L5:
        this.f32093i = 0;
    }

    public void y(int r3) {
        this.f32093i = r3;
    }

    public int z() {
        if (this.f32087c >= 0) goto L5;
        char[] r3 = this.f32095k;
        if (r3 != null) goto L9;
        String r4 = this.f32094j;
        if (r4 == null) goto L15;
        return r4.length();
    L15:
        return this.f32091g + this.f32093i;
    L9:
        return r3.length;
    L5:
        return this.f32088d;
    }
}
