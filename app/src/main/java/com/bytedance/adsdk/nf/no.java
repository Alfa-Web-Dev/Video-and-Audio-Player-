package com.bytedance.adsdk.nf;

import android.graphics.Rect;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class no {
    private nf bb;
    private boolean cd;
    private float dvi;
    private Map<String, com.bytedance.adsdk.nf.lej.lej> jdl;
    private Map<String, List<com.bytedance.adsdk.nf.lej.lej.jdl>> lej;
    private float mug;
    private final HashSet<String> nf;
    private Rect nih;
    private SparseArray<com.bytedance.adsdk.nf.lej.sh> no;
    private float oe;
    private final qz qam;
    private LongSparseArray<com.bytedance.adsdk.nf.lej.lej.jdl> qgq;
    private int qi;
    private qam qz;
    private lej rmk;
    private Map<String, nih> sh;
    private List<com.bytedance.adsdk.nf.lej.wc> wc;
    private List<com.bytedance.adsdk.nf.lej.lej.jdl> xi;
    private String xp;

    public static class lej {
        public int[] jdl;
        public String lej;
        public String nf;
        public JSONArray no;
        public int qam;
        public String sh;
        public String wc;

        public lej() {
        }
    }

    public static class nf {
        public JSONArray lej;
        public int[][] nf;
        public String qam;

        public nf() {
        }
    }

    public static class qam {
        public int jdl;
        public Map<String, Object> lej;
        public Map<String, Object> nf;
        public JSONArray no;
        public int qam;
        public int sh;
        public String wc;

        public qam() {
        }
    }

    public no() {
        this.qam = new qz();
        this.nf = new HashSet();
        this.qi = 0;
        this.xp = "";
    }

    public SparseArray<com.bytedance.adsdk.nf.lej.sh> cd() {
        return this.no;
    }

    public qam dvi() {
        return this.qz;
    }

    public float jdl() {
        return (long) ((xp() / this.mug) * 1000.0f);
    }

    public qz lej() {
        return this.qam;
    }

    public List<com.bytedance.adsdk.nf.lej.lej.jdl> mug() {
        return this.xi;
    }

    public int nf() {
        return this.qi;
    }

    public nf nih() {
        return this.bb;
    }

    public float no() {
        return this.oe;
    }

    public float oe() {
        return this.mug;
    }

    public void qam(Rect r3, float r4, float r5, float r6, List<com.bytedance.adsdk.nf.lej.lej.jdl> r7, LongSparseArray<com.bytedance.adsdk.nf.lej.lej.jdl> r8, Map<String, List<com.bytedance.adsdk.nf.lej.lej.jdl>> r9, Map<String, nih> r10, SparseArray<com.bytedance.adsdk.nf.lej.sh> r11, Map<String, com.bytedance.adsdk.nf.lej.lej> r12, List<com.bytedance.adsdk.nf.lej.wc> r13, lej r14, String r15, qam r16, nf r17) {
        this.nih = r3;
        this.dvi = r4;
        this.oe = r5;
        this.mug = r6;
        this.xi = r7;
        this.qgq = r8;
        this.lej = r9;
        this.sh = r10;
        this.no = r11;
        this.jdl = r12;
        this.wc = r13;
        this.rmk = r14;
        this.xp = r15;
        this.qz = r16;
        this.bb = r17;
    }

    public lej qgq() {
        return this.rmk;
    }

    public Map<String, com.bytedance.adsdk.nf.lej.lej> qi() {
        return this.jdl;
    }

    public Map<String, nih> rmk() {
        return this.sh;
    }

    public Rect sh() {
        return this.nih;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder("LottieComposition:\n");
        Iterator<com.bytedance.adsdk.nf.lej.lej.jdl> r4 = this.xi.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        r3.append(r4.next().qam("\t"));
        goto L4
    L7:
        return r3.toString();
    }

    public float wc() {
        return this.dvi;
    }

    public String xi() {
        return this.xp;
    }

    public float xp() {
        return this.oe - this.dvi;
    }

    public com.bytedance.adsdk.nf.lej.wc lej(String r5) {
        int r3 = this.wc.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        com.bytedance.adsdk.nf.lej.wc r6 = this.wc.get(r4);
        if (r6.qam(r5) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return r6;
    L8:
        return null;
    }

    public void nf(boolean r3) {
        this.qam.qam(r3);
    }

    public List<com.bytedance.adsdk.nf.lej.lej.jdl> nf(String r3) {
        return this.lej.get(r3);
    }

    public void qam(String r3) {
        this.nf.add(r3);
    }

    public void qam(boolean r3) {
        this.cd = r3;
    }

    public void qam(int r3) {
        this.qi += r3;
    }

    public boolean qam() {
        return this.cd;
    }

    public com.bytedance.adsdk.nf.lej.lej.jdl qam(long r3) {
        return this.qgq.get(r3);
    }

    public float qam(float r3) {
        return com.bytedance.adsdk.nf.wc.jdl.qam(this.dvi, this.oe, r3);
    }
}
