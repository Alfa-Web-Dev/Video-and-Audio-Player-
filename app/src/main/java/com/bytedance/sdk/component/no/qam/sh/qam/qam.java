package com.bytedance.sdk.component.no.qam.sh.qam;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qam implements com.bytedance.sdk.component.no.qam.sh.qam {
    private String dvi;
    private byte jdl;
    private int lej;
    private nf nf;
    private byte nih;
    private long no;
    private int oe;
    protected JSONObject qam;
    private long qgq;
    private byte sh;
    private long wc;
    private String xi;

    public qam(String r3, JSONObject r4) {
        this.xi = r3;
        this.qam = r4;
    }

    public String dvi() {
        return this.dvi;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam
    public byte jdl() {
        return this.jdl;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam
    public String lej() {
        return this.xi;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam
    public byte nf() {
        return this.nih;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam
    public int nih() {
        return this.lej;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam
    public long no() {
        return this.wc;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam
    public nf qam() {
        return this.nf;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam
    public long qgq() {
        return this.no;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam
    public byte sh() {
        return this.sh;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam
    public synchronized JSONObject wc() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.qam != null) goto L10;
        nf r3 = this.nf;     // Catch: Throwable -> L8
        if (r3 == null) goto L10;
        this.qam = r3.qam(dvi());     // Catch: Throwable -> L8
    L10:
        JSONObject r4 = this.qam;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r4;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam
    public int xi() {
        return this.oe;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam
    public void lej(long r3) {
        this.qgq = r3;
    }

    public void nf(byte r3) {
        this.sh = r3;
    }

    public void qam(byte r3) {
        this.nih = r3;
    }

    public void lej(byte r3) {
        this.jdl = r3;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam
    public void nf(long r3) {
        this.no = r3;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam
    public void qam(long r3) {
        this.wc = r3;
    }

    public qam(String r3, nf r4) {
        this.xi = r3;
        this.nf = r4;
    }

    public void nf(int r3) {
        this.oe = r3;
    }

    @Override // com.bytedance.sdk.component.no.qam.sh.qam
    public void qam(int r3) {
        this.lej = r3;
    }

    private qam() {
    }
}
