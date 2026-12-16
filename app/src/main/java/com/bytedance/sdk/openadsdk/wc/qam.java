package com.bytedance.sdk.openadsdk.wc;

import com.bytedance.sdk.openadsdk.core.cd;
import com.bytedance.sdk.openadsdk.gow.lej;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    private static volatile qam qam;
    private boolean cd;
    private boolean dvi;
    private int[] jdl;
    private boolean lej;
    private boolean mug;
    private boolean nf;
    private boolean nih;
    private int[] no;
    private int[] oe;
    private int[] qgq;
    private int qi;
    private boolean rmk;
    private boolean sh;
    private int[] wc;
    private int[] xi;
    private boolean xp;

    static {
    }

    private qam() {
        nf();
    }

    static /* synthetic */ boolean jdl(qam r3, boolean r4) {
        r3.lej = r4;
        return r4;
    }

    static /* synthetic */ boolean lej(qam r3, boolean r4) {
        r3.rmk = r4;
        return r4;
    }

    static /* synthetic */ boolean nf(qam r3, boolean r4) {
        r3.xp = r4;
        return r4;
    }

    static /* synthetic */ boolean no(qam r3, boolean r4) {
        r3.nih = r4;
        return r4;
    }

    static /* synthetic */ int qam(qam r3, int r4) {
        r3.qi = r4;
        return r4;
    }

    static /* synthetic */ boolean qgq(qam r3, boolean r4) {
        r3.dvi = r4;
        return r4;
    }

    static /* synthetic */ boolean sh(qam r3, boolean r4) {
        r3.nf = r4;
        return r4;
    }

    static /* synthetic */ boolean wc(qam r3, boolean r4) {
        r3.sh = r4;
        return r4;
    }

    static /* synthetic */ boolean xi(qam r3, boolean r4) {
        r3.mug = r4;
        return r4;
    }

    public boolean cd() {
        return this.nih;
    }

    public int[] dvi() {
        return this.no;
    }

    public int[] mug() {
        return this.xi;
    }

    public int[] nih() {
        return this.wc;
    }

    public int[] oe() {
        return this.qgq;
    }

    public boolean qi() {
        return this.dvi;
    }

    public boolean qz() {
        return this.xp;
    }

    public int[] rmk() {
        return this.oe;
    }

    public boolean xp() {
        return this.mug;
    }

    static /* synthetic */ int[] jdl(qam r3, int[] r4) {
        r3.qgq = r4;
        return r4;
    }

    static /* synthetic */ int[] lej(qam r3, int[] r4) {
        r3.no = r4;
        return r4;
    }

    static /* synthetic */ int[] nf(qam r3, int[] r4) {
        r3.wc = r4;
        return r4;
    }

    static /* synthetic */ boolean qam(qam r3) {
        return r3.cd;
    }

    static /* synthetic */ int[] sh(qam r3, int[] r4) {
        r3.oe = r4;
        return r4;
    }

    static /* synthetic */ int[] wc(qam r3, int[] r4) {
        r3.xi = r4;
        return r4;
    }

    public boolean no() {
        return this.lej;
    }

    public boolean qgq() {
        return this.sh;
    }

    public int[] xi() {
        return this.jdl;
    }

    static /* synthetic */ int[] lej(qam r3, String[] r4) {
        return r3.lej(r4);
    }

    static /* synthetic */ int[] nf(qam r3, String[] r4) {
        return r3.nf(r4);
    }

    static /* synthetic */ boolean qam(qam r3, boolean r4) {
        r3.cd = r4;
        return r4;
    }

    public boolean jdl() {
        return this.rmk;
    }

    public int sh() {
        return this.qi;
    }

    public boolean wc() {
        return this.nf;
    }

    private int[] lej(String[] r12) {
        int r3 = r12.length;
        int[] r4 = new int[r3];
        int r5 = r12.length;
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r6 >= r5) goto L12;
        int r8 = Integer.parseInt(r12[r6]);     // Catch: NumberFormatException -> L9
        r4[r7] = r8;     // Catch: NumberFormatException -> L9
        if (r8 <= 0) goto L11;
        r7 = r7 + 1;
    L11:
        r6 = r6 + 1;
    L9:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4oUoTxO/Cg=", "fessgRaubOSBScJRjQWlC1TgK5wE", "WOYolgidZ8OwS8VOiSWpJV4=", 111);
        goto L11
    L12:
        if (r7 == r3) goto L15;
        int[] r13 = new int[r7];
        System.arraycopy(r4, 0, r13, 0, r7);
        return r13;
    L15:
        return r4;
    }

    static /* synthetic */ boolean qam(qam r3, String[] r4) {
        return r3.qam(r4);
    }

    public void nf() {
        cd.nf().post(new AnonymousClass1(this));
    }

    private int[] nf(String[] r3) {
        if (r3.length <= 0) goto L7;
        return lej(r3[0].split(","));
    L7:
        return new int[0];
    }

    static /* synthetic */ int[] qam(qam r3, int[] r4) {
        r3.jdl = r4;
        return r4;
    }

    public static qam qam() {
        if (qam != null) goto L16;
        monitor-enter(com.bytedance.sdk.openadsdk.core.lej.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new qam();     // Catch: Throwable -> L9
    L11:
        monitor-exit(com.bytedance.sdk.openadsdk.core.lej.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }

    public boolean lej() {
        return this.cd;
    }

    private boolean qam(String[] r5) {
        if (r5.length != 2) goto L7;
        return "session".equals(r5[1]);
    L7:
        if (r5.length == 1) goto L9;
        return false;
    L9:
        return "session".equals(r5[0]);
    }
}
