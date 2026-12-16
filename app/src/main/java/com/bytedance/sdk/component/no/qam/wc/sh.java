package com.bytedance.sdk.component.no.qam.wc;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    private boolean dvi;
    private final int jdl;
    private final boolean lej;
    private final String nf;
    private String nih;
    private String no;
    private boolean oe;
    private final String qam;
    private String qgq;
    private int sh;
    private final String wc;
    private int xi;

    public sh(String r3, String r4, boolean r5, int r6, String r7) {
        this.sh = -1;
        this.xi = 0;
        this.nih = null;
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        this.jdl = r6;
        this.wc = r7;
    }

    public boolean dvi() {
        if (this.sh != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public int jdl() {
        return this.jdl;
    }

    public boolean lej() {
        return this.lej;
    }

    public String nf() {
        return this.nf;
    }

    public boolean nih() {
        return this.dvi;
    }

    public String no() {
        return this.no;
    }

    public boolean oe() {
        return this.oe;
    }

    public String qam() {
        return this.qam;
    }

    public int qgq() {
        return this.xi;
    }

    public int sh() {
        return this.sh;
    }

    public String wc() {
        return this.wc;
    }

    public String xi() {
        return this.qgq;
    }

    public void lej(String r3) {
        this.nih = r3;
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(this.qgq) == false) goto L9;
        this.qgq = String.valueOf(this.nih);
        return;
    L9:
        this.qgq += "," + this.nih;
    }

    public void nf(int r3) {
        this.xi = r3;
        if (r3 != 0) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(this.no) == false) goto L9;
        this.no = String.valueOf(this.xi);
        return;
    L9:
        this.no += "," + this.xi;
    }

    public void qam(int r3) {
        this.sh = r3;
    }

    public void qam(String r3) {
        this.no = r3;
    }

    public void qam(boolean r3) {
        this.dvi = r3;
    }

    public Runnable qam(String r3, Map<String, String> r4) {
        return qam.qam().qam(this, r3, r4);
    }

    public void nf(String r3) {
        this.qgq = r3;
    }

    public void nf(boolean r3) {
        this.oe = r3;
    }
}
