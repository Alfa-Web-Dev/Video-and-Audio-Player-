package com.bytedance.adsdk.ugeno.qam;

import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    private long jdl;
    private int lej;
    private long nf;
    private JSONObject nih;
    private String no;
    private Map<String, TreeMap<Float, String>> qam;
    private String qgq;
    private String sh;
    private qam wc;
    private int xi;

    public static class qam {
        public String nf;
        public String qam;

        public qam() {
        }
    }

    public lej() {
        this.xi = 1;
    }

    public String jdl() {
        return this.sh;
    }

    public long lej() {
        return this.nf;
    }

    public Map<String, TreeMap<Float, String>> nf() {
        return this.qam;
    }

    public int nih() {
        return this.xi;
    }

    public qam no() {
        return this.wc;
    }

    public JSONObject qam() {
        return this.nih;
    }

    public String qgq() {
        return this.no;
    }

    public int sh() {
        return this.lej;
    }

    public String toString() {
        return "AnimationModel{mKeyFramesMap=" + this.qam + ", mDuration=" + this.nf + ", mPlayCount=" + this.lej + ", mPlayDirection=" + this.sh + ", mDelay=" + this.jdl + ", mName=" + this.qgq + ", mPlayState=" + this.xi + ", mTransformOrigin='" + this.wc + "', mTimingFunction='" + this.no + "'}";
    }

    public long wc() {
        return this.jdl;
    }

    public String xi() {
        return this.qgq;
    }

    public void lej(String r3) {
        this.qgq = r3;
    }

    public void nf(long r3) {
        this.jdl = r3;
    }

    public void qam(JSONObject r3) {
        this.nih = r3;
    }

    public void nf(String r3) {
        this.no = r3;
    }

    public void qam(Map<String, TreeMap<Float, String>> r3) {
        this.qam = r3;
    }

    public void nf(int r3) {
        this.xi = r3;
    }

    public void qam(long r3) {
        this.nf = r3;
    }

    public void qam(int r3) {
        this.lej = r3;
    }

    public void qam(String r3) {
        this.sh = r3;
    }

    public void qam(qam r3) {
        this.wc = r3;
    }
}
