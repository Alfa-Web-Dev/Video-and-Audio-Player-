package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Hct {
    private int argb;
    private double chroma;
    private double hue;
    private double tone;

    private Hct(int r3) {
        setInternalState(r3);
    }

    public static Hct from(double r3, double r4, double r5) {
        return new Hct(HctSolver.solveToInt(r3, r4, r5));
    }

    public static Hct fromInt(int r3) {
        return new Hct(r3);
    }

    private void setInternalState(int r4) {
        this.argb = r4;
        Cam16 r3 = Cam16.fromInt(r4);
        this.hue = r3.getHue();
        this.chroma = r3.getChroma();
        this.tone = ColorUtils.lstarFromArgb(r4);
    }

    public double getChroma() {
        return this.chroma;
    }

    public double getHue() {
        return this.hue;
    }

    public double getTone() {
        return this.tone;
    }

    public Hct inViewingConditions(ViewingConditions r9) {
        double[] r10 = Cam16.fromInt(toInt()).xyzInViewingConditions(r9, null);
        Cam16 r3 = Cam16.fromXyzInViewingConditions(r10[0], r10[1], r10[2], ViewingConditions.DEFAULT);
        return from(r3.getHue(), r3.getChroma(), ColorUtils.lstarFromY(r10[1]));
    }

    public void setChroma(double r7) {
        setInternalState(HctSolver.solveToInt(this.hue, r7, this.tone));
    }

    public void setHue(double r7) {
        setInternalState(HctSolver.solveToInt(r7, this.chroma, this.tone));
    }

    public void setTone(double r7) {
        setInternalState(HctSolver.solveToInt(this.hue, this.chroma, r7));
    }

    public int toInt() {
        return this.argb;
    }
}
