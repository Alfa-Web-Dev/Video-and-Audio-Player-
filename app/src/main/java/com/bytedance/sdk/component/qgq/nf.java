package com.bytedance.sdk.component.qgq;

import com.bytedance.sdk.component.nf.qam.nih;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    final long jdl;
    final Map<String, String> lej;
    final String nf;
    private byte[] nih;
    nih no;
    final int qam;
    private File qgq;
    final String sh;
    final long wc;
    private final boolean xi;

    public nf(boolean r3, int r4, String r5, Map<String, String> r6, String r7, long r8, long r9) {
        this.qgq = null;
        this.nih = null;
        this.xi = r3;
        this.qam = r4;
        this.nf = r5;
        this.lej = r6;
        this.sh = r7;
        this.jdl = r8;
        this.wc = r9;
    }

    public File jdl() {
        return this.qgq;
    }

    public Map<String, String> lej() {
        return this.lej;
    }

    public String nf() {
        return this.nf;
    }

    public nih no() {
        return this.no;
    }

    public int qam() {
        return this.qam;
    }

    public String sh() {
        return this.sh;
    }

    public boolean wc() {
        return this.xi;
    }

    public void qam(File r3) {
        this.qgq = r3;
    }

    public void qam(byte[] r3) {
        this.nih = r3;
    }

    public void qam(nih r3) {
        this.no = r3;
    }
}
