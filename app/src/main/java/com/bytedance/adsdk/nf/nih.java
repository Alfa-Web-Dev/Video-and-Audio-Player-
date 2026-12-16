package com.bytedance.adsdk.nf;

import android.graphics.Bitmap;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class nih {
    private Bitmap dvi;
    private final String jdl;
    private final String lej;
    private final int nf;
    private final JSONArray nih;
    private final List<qam> no;
    private final int qam;
    private final String qgq;
    private final String sh;
    private final String wc;
    private final int[][] xi;

    public static class qam {
        public int jdl;
        public String lej;
        public int nf;
        public String no;
        public int qam;
        public String sh;
        public int wc;

        public qam() {
        }
    }

    public nih(int r3, int r4, String r5, String r6, String r7, String r8, List<qam> r9, String r10, int[][] r11, JSONArray r12) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        this.sh = r6;
        this.jdl = r7;
        this.wc = r8;
        this.no = r9;
        this.qgq = r10;
        this.xi = r11;
        this.nih = r12;
    }

    public Bitmap dvi() {
        return this.dvi;
    }

    public String jdl() {
        return this.qgq;
    }

    public List<qam> lej() {
        return this.no;
    }

    public int nf() {
        return this.nf;
    }

    public String nih() {
        return this.jdl;
    }

    public JSONArray no() {
        return this.nih;
    }

    public int qam() {
        return this.qam;
    }

    public String qgq() {
        return this.lej;
    }

    public String sh() {
        return this.wc;
    }

    public int[][] wc() {
        return this.xi;
    }

    public String xi() {
        return this.sh;
    }

    public void qam(Bitmap r3) {
        this.dvi = r3;
    }
}
