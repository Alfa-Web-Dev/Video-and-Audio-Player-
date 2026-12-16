package com.bytedance.sdk.openadsdk.as;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class jdl {
    private static final List<CharsetEncoder> nf = null;
    static final /* synthetic */ boolean qam = true;
    private final CharsetEncoder[] lej;
    private final int sh;

    static {
        nf = new ArrayList();
    }

    public jdl(String r10, Charset r11, int r12) {
        ArrayList r3 = new ArrayList();
        r3.add(StandardCharsets.ISO_8859_1.newEncoder());
        if (r11 != null) goto L5;
    L7:
        boolean r4 = false;
    L8:
        int r5 = 0;
    L10:
        if (r5 >= r10.length()) goto L31;
        Iterator r6 = r3.iterator();
    L13:
        if (r6.hasNext() == false) goto L19;
        CharsetEncoder r7 = (CharsetEncoder) r6.next();
        char r8 = r10.charAt(r5);
        if (r8 == r12) goto L18;
        if (r7.canEncode(r8) == false) goto L13;
    L18:
        boolean r9 = true;
    L20:
        if (r9 == true) goto L27;
        Iterator<CharsetEncoder> r13 = nf.iterator();
    L23:
        if (r13.hasNext() == false) goto L27;
        CharsetEncoder r14 = r13.next();
        if (r14.canEncode(r10.charAt(r5)) == false) goto L23;
        r3.add(r14);
        r9 = true;
    L27:
        if (r9 == true) goto L29;
        r4 = true;
    L29:
        r5 = r5 + 1;
        goto L10
    L19:
        r9 = false;
        goto L20
    L31:
        if (r3.size() != 1) goto L34;
        if (r4 == true) goto L34;
        this.lej = new CharsetEncoder[]{(CharsetEncoder) r3.get(0)};
    L39:
        if (r11 == null) goto L49;
        int r15 = 0;
    L41:
        CharsetEncoder[] r16 = this.lej;
        if (r15 >= r16.length) goto L49;
        if (r16[r15] == null) goto L48;
        if (r11.name().equals(this.lej[r15].charset().name()) == false) goto L48;
    L50:
        this.sh = r15;
        if (qam == false) goto L53;
        return;
    L53:
        if (this.lej[0].charset().equals(StandardCharsets.ISO_8859_1) == false) goto L56;
        return;
    L56:
        throw new AssertionError();
    L48:
        r15 = r15 + 1;
    L49:
        r15 = -1;
    L34:
        this.lej = new CharsetEncoder[r3.size() + 2];
        Iterator r17 = r3.iterator();
        int r18 = 0;
    L36:
        if (r17.hasNext() == false) goto L38;
        this.lej[r18] = (CharsetEncoder) r17.next();
        r18 = r18 + 1;
        goto L36
    L38:
        this.lej[r18] = StandardCharsets.UTF_8.newEncoder();
        this.lej[r18 + 1] = StandardCharsets.UTF_16BE.newEncoder();
        goto L39
    L5:
        if (r11.name().startsWith("UTF") == false) goto L7;
        r4 = true;
        goto L8
    }

    public int nf(int r3) {
        return sh.qam(this.lej[r3].charset()).qam();
    }

    public int qam() {
        return this.lej.length;
    }

    public int nf() {
        return this.sh;
    }

    public Charset qam(int r3) {
        if (qam == true) goto L10;
        if (r3 < qam()) goto L10;
        throw new AssertionError();
    L10:
        return this.lej[r3].charset();
    }

    public boolean qam(char r3, int r4) {
        if (qam == true) goto L10;
        if (r4 < qam()) goto L10;
        throw new AssertionError();
    L10:
        return this.lej[r4].canEncode(String.valueOf(r3));
    }

    public byte[] qam(String r3, int r4) {
        if (qam == true) goto L10;
        if (r4 < qam()) goto L10;
        throw new AssertionError();
    L10:
        return r3.getBytes(this.lej[r4].charset());
    }
}
