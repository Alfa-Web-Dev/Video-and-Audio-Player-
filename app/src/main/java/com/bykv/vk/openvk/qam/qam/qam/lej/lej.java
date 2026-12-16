package com.bykv.vk.openvk.qam.qam.qam.lej;

import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class lej implements Serializable {
    private int as;
    private String bb;
    private int cd;
    private boolean dvi;
    private boolean ev;
    private int gow;
    private int hvj;
    public int jdl;
    private boolean jgs;
    public int lej;
    private int mug;
    public String nf;
    private boolean nih;
    private nf no;
    private final int oe;
    protected float qam;
    private String qgq;
    private int qi;
    private int qz;
    private String rmk;
    public final HashMap<String, Object> sh;
    private int sks;
    private JSONObject ssv;
    private int szh;
    private long vpf;
    private nf wc;
    private int xb;
    private int xg;
    private boolean xi;
    private int xp;

    public lej(String r3, nf r4, nf r5, int r6, int r7, int r8) {
        this.mug = 204800;
        this.cd = 0;
        this.qi = 0;
        this.qam = -1.0f;
        this.as = 0;
        this.sks = 0;
        this.sh = new HashMap();
        this.gow = 10000;
        this.szh = 10000;
        this.xb = 10000;
        this.hvj = 0;
        this.jdl = 1;
        this.ssv = new JSONObject();
        this.qgq = r3;
        this.wc = r4;
        this.no = r5;
        this.as = r6;
        this.sks = r7;
        this.oe = r8;
    }

    public nf as() {
        return this.wc;
    }

    public int bb() {
        return this.gow;
    }

    public boolean cd() {
        if (this.sks != 1) goto L11;
        nf r3 = this.no;
        if (r3 != null) goto L7;
        return false;
    L7:
        if (TextUtils.isEmpty(r3.c()) == false) goto L9;
        return false;
    L9:
        if (Build.VERSION.SDK_INT < 26) goto L15;
        return true;
    L15:
        return false;
    L11:
        return false;
    }

    public boolean dvi() {
        return this.jgs;
    }

    public int ev() {
        return this.hvj;
    }

    public boolean gow() {
        return this.xi;
    }

    public boolean hvj() {
        return this.dvi;
    }

    public String jdl() {
        return this.qgq;
    }

    public int jgs() {
        return this.xb;
    }

    public JSONObject lej() {
        return this.ssv;
    }

    public boolean mug() {
        if (cd() == true) goto L5;
        nf r3 = this.wc;
        if (r3 != null) goto L9;
        return true;
    L9:
        return r3.h();
    L5:
        return this.no.h();
    }

    public boolean nf() {
        if (this.xg != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public long nih() {
        return this.vpf;
    }

    public boolean no() {
        return this.ev;
    }

    public long oe() {
        if (cd() == true) goto L5;
        nf r3 = this.wc;
        if (r3 != null) goto L9;
        return 0;
    L9:
        return r3.e();
    L5:
        return this.no.e();
    }

    public void qam(int r3) {
        this.xg = r3;
    }

    public int qgq() {
        return this.xp;
    }

    public float qi() {
        float r3 = this.qam;
        if (r3 == (-1.0f)) goto L6;
        return r3;
    L6:
        if (cd() == true) goto L8;
        nf r4 = this.wc;
        if (r4 != null) goto L12;
        return -1.0f;
    L12:
        return r4.z();
    L8:
        return this.no.z();
    }

    public int qz() {
        return this.as;
    }

    public String rmk() {
        if (cd() == true) goto L5;
        nf r3 = this.wc;
        if (r3 != null) goto L9;
        return null;
    L9:
        return r3.c();
    L5:
        return this.no.c();
    }

    public int sh() {
        return this.ssv.optInt("pitaya_cache_size", 0);
    }

    public nf sks() {
        return this.no;
    }

    public boolean szh() {
        return this.nih;
    }

    public int vpf() {
        return this.szh;
    }

    public int wc() {
        if (cd() == true) goto L5;
        nf r3 = this.wc;
        if (r3 != null) goto L9;
        return 0;
    L9:
        return r3.B();
    L5:
        return this.no.B();
    }

    public File xb() {
        String r3 = xp();
        if (this.qgq == null) goto L8;
        if (r3 != null) goto L7;
        return null;
    L7:
        return new File(this.qgq, r3);
    L8:
        return null;
    }

    public int xg() {
        return this.oe;
    }

    public int xi() {
        return this.qz;
    }

    public String xp() {
        if (cd() == true) goto L5;
        nf r3 = this.wc;
        if (r3 != null) goto L9;
        return null;
    L9:
        return r3.b();
    L5:
        return this.no.b();
    }

    public synchronized Object jdl(String r3) {
        monitor-enter(this);
        Object r4 = this.sh.get(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public void lej(int r3) {
        this.qz = r3;
    }

    public void nf(String r3) {
        this.rmk = r3;
    }

    public void no(int r3) {
        this.xb = r3;
    }

    public boolean qam() {
        int r3 = this.xg;
        if (r3 != 1) goto L5;
    L9:
        return true;
    L5:
        if (r3 == 2) goto L9;
        return false;
    }

    public void qgq(int r3) {
        this.hvj = r3;
    }

    public void sh(String r3) {
        this.nf = r3;
    }

    public void jdl(int r3) {
        this.gow = r3;
    }

    public void lej(String r3) {
        this.bb = r3;
    }

    public void nf(int r3) {
        this.xp = r3;
    }

    public void qam(String r3) {
        this.qgq = r3;
    }

    public void sh(int r3) {
        this.lej = r3;
    }

    public void lej(boolean r3) {
        this.nih = r3;
    }

    public void nf(boolean r3) {
        this.xi = r3;
    }

    public void qam(long r3) {
        this.vpf = r3;
    }

    public void sh(boolean r3) {
        this.dvi = r3;
    }

    public void qam(boolean r3) {
        this.jgs = r3;
    }

    public void wc(int r3) {
        this.szh = r3;
    }

    public synchronized void qam(String r3, Object r4) {
        monitor-enter(this);
        this.sh.put(r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
