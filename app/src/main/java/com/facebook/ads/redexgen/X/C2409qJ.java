package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2409qJ extends Writer {
    public static String[] A03;
    public int A00;
    public char[] A01;
    public final InterfaceC2408qI A02;

    static {
        A03 = new String[]{"m3VYVt1tyYlWEg8H2HS3pUr0VsrhpbIN", "rEdvzR", "IUQqTrakmjCy7RtoUebGZ8YLkwuKbv7t", "x1ufNW", "e7NtJ1", "AK7iWzpXctzvcUrQA38QQTSmPkrm2HP", "25DCnOqD1cr08G9nl6wTfczykol7NaSA", "0bM1VBntYb2o4FFsMu8yzxmwObMsLmHM"};
    }

    public C2409qJ(InterfaceC2408qI r3) {
        this.A02 = r3;
        this.A01 = new char[1024];
    }

    private void A00() {
        this.A02.AIM(new String(this.A01, 0, this.A00));
        this.A00 = 0;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        flush();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        if (this.A00 <= 0) goto L6;
        A00();
        return;
    }

    @Override // java.io.Writer
    public final void write(char[] r6, int r7, int r8) throws IOException {
        int r3 = r7;
    L3:
        int r4 = r7 + r8;
        String[] r5 = A03;
        String r9 = r5[3];
        String r10 = r5[1];
        int r11 = r9.length();
        int i3 = r10.length();
        if (r11 != i3) goto L6;
        A03[5] = "5m1TKypG4e5yu";
        if (r3 >= r4) goto L16;
        if (r6[r3] == '\n') goto L13;
        int r12 = this.A00;
        int i4 = this.A01.length;
        if (r12 == i4) goto L13;
        this.A01[this.A00] = r6[r3];
        int i5 = this.A00;
        this.A00 = i5 + 1;
    L14:
        r3 = r3 + 1;
    L13:
        A00();
        goto L14
    L16:
        return;
    L6:
        throw new RuntimeException();
    }
}
