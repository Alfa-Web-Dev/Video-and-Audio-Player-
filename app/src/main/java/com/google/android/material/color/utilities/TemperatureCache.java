package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class TemperatureCache {
    private final Hct input;
    private Hct precomputedComplement;
    private List<Hct> precomputedHctsByHue;
    private List<Hct> precomputedHctsByTemp;
    private Map<Hct, Double> precomputedTempsByHct;

    private TemperatureCache() {
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ Double a(TemperatureCache r3, Hct r4) {
        return r3.getTempsByHct().get(r4);
    }

    private Hct getColdest() {
        return getHctsByTemp().get(0);
    }

    private List<Hct> getHctsByHue() {
        List<Hct> r3 = this.precomputedHctsByHue;
        if (r3 == null) goto L5;
        return r3;
    L5:
        ArrayList r4 = new ArrayList();
        double r5 = 0.0d;
    L7:
        if (r5 > 360.0d) goto L9;
        r4.add(Hct.from(r5, this.input.getChroma(), this.input.getTone()));
        r5 = r5 + 1.0d;
        goto L7
    L9:
        List<Hct> r6 = Collections.unmodifiableList(r4);
        this.precomputedHctsByHue = r6;
        return r6;
    }

    private List<Hct> getHctsByTemp() {
        List<Hct> r3 = this.precomputedHctsByTemp;
        if (r3 == null) goto L5;
        return r3;
    L5:
        ArrayList r4 = new ArrayList(getHctsByHue());
        r4.add(this.input);
        Collections.sort(r4, Comparator.comparing(new j5(this), new k5()));
        this.precomputedHctsByTemp = r4;
        return r4;
    }

    private Map<Hct, Double> getTempsByHct() {
        Map<Hct, Double> r3 = this.precomputedTempsByHct;
        if (r3 == null) goto L5;
        return r3;
    L5:
        ArrayList r4 = new ArrayList(getHctsByHue());
        r4.add(this.input);
        HashMap r5 = new HashMap();
        Iterator r6 = r4.iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        Hct r7 = (Hct) r6.next();
        r5.put(r7, Double.valueOf(rawTemperature(r7)));
        goto L7
    L9:
        this.precomputedTempsByHct = r5;
        return r5;
    }

    private Hct getWarmest() {
        return getHctsByTemp().get(getHctsByTemp().size() - 1);
    }

    private static boolean isBetween(double r3, double r5, double r7) {
        if (r5 >= r7) goto L11;
        if (r5 <= r3) goto L7;
    L9:
        return false;
    L7:
        if (r3 > r7) goto L9;
        return true;
    L11:
        if (r5 > r3) goto L13;
    L16:
        return true;
    L13:
        if (r3 <= r7) goto L16;
        return false;
    }

    public static double rawTemperature(Hct r7) {
        double[] r8 = ColorUtils.labFromArgb(r7.toInt());
        return ((Math.pow(Math.hypot(r8[1], r8[2]), 1.07d) * 0.02d) * Math.cos(Math.toRadians(MathUtils.sanitizeDegreesDouble(MathUtils.sanitizeDegreesDouble(Math.toDegrees(Math.atan2(r8[2], r8[1]))) - 50.0d)))) - 0.5d;
    }

    public List<Hct> getAnalogousColors() {
        return getAnalogousColors(5, 12);
    }

    public Hct getComplement() {
        Hct r3 = this.precomputedComplement;
        if (r3 == null) goto L5;
        return r3;
    L5:
        double r4 = getColdest().getHue();
        double r8 = getTempsByHct().get(getColdest()).doubleValue();
        double r6 = getWarmest().getHue();
        double r10 = getTempsByHct().get(getWarmest()).doubleValue() - r8;
        boolean r5 = isBetween(this.input.getHue(), r4, r6);
        if (r5 == false) goto L8;
        double r14 = r6;
    L9:
        if (r5 == false) goto L11;
        double r16 = r4;
    L12:
        Hct r7 = getHctsByHue().get((int) Math.round(this.input.getHue()));
        double r9 = 1.0d;
        double r11 = 1.0d - getRelativeTemperature(this.input);
        double r12 = 1000.0d;
        double r18 = 0.0d;
    L14:
        if (r18 > 360.0d) goto L22;
        double r13 = MathUtils.sanitizeDegreesDouble((r9 * r18) + r14);
        if (isBetween(r13, r14, r16) == true) goto L18;
        double r20 = r9;
    L21:
        r18 = r18 + r20;
        r9 = r20;
        goto L14
    L18:
        r20 = r9;
        Hct r15 = getHctsByHue().get((int) Math.round(r13));
        double r17 = Math.abs(r11 - ((getTempsByHct().get(r15).doubleValue() - r8) / r10));
        if (r17 >= r12) goto L21;
        r7 = r15;
        r12 = r17;
        goto L21
    L22:
        this.precomputedComplement = r7;
        return r7;
    L11:
        r16 = r6;
        goto L12
    L8:
        r14 = r4;
        goto L9
    }

    public double getRelativeTemperature(Hct r7) {
        double r3 = getTempsByHct().get(getWarmest()).doubleValue() - getTempsByHct().get(getColdest()).doubleValue();
        double r4 = getTempsByHct().get(r7).doubleValue() - getTempsByHct().get(getColdest()).doubleValue();
        if (r3 != 0.0d) goto L7;
        return 0.5d;
    L7:
        return r4 / r3;
    }

    public List<Hct> getAnalogousColors(int r20, int r21) {
        int r3 = (int) Math.round(this.input.getHue());
        Hct r4 = getHctsByHue().get(r3);
        double r5 = getRelativeTemperature(r4);
        ArrayList r7 = new ArrayList();
        r7.add(r4);
        double r8 = 0.0d;
        double r12 = 0.0d;
        int r11 = 0;
    L4:
        if (r11 >= 360) goto L6;
        double r14 = getRelativeTemperature(getHctsByHue().get(MathUtils.sanitizeDegreesInt(r3 + r11)));
        r12 = r12 + Math.abs(r14 - r5);
        r11 = r11 + 1;
        r5 = r14;
        goto L4
    L6:
        double r13 = r12 / ((double) r21);
        double r6 = getRelativeTemperature(r4);
        int r15 = 1;
    L8:
        if (r7.size() >= r21) goto L28;
        Hct r9 = getHctsByHue().get(MathUtils.sanitizeDegreesInt(r3 + r15));
        double r16 = getRelativeTemperature(r9);
        r8 = r8 + Math.abs(r16 - r6);
        if (r8 < (((double) r7.size()) * r13)) goto L12;
        boolean r10 = true;
    L13:
        int r17 = 1;
    L14:
        if (r10 == false) goto L22;
        if (r7.size() >= r21) goto L22;
        r7.add(r9);
        int r18 = r15;
        if (r8 < (((double) (r7.size() + r17)) * r13)) goto L20;
        r10 = true;
    L21:
        r17 = r17 + 1;
        r15 = r18;
        goto L14
    L20:
        r10 = false;
    L22:
        r15 = r15 + 1;
        if (r15 > 360) goto L25;
        r6 = r16;
    L25:
        if (r7.size() >= r21) goto L28;
        r7.add(r9);
        goto L25
    L12:
        r10 = false;
    L28:
        ArrayList r19 = new ArrayList();
        r19.add(this.input);
        int r22 = (int) Math.floor((((double) r20) - 1.0d) / 2.0d);
        int r23 = 1;
    L30:
        if (r23 >= (r22 + 1)) goto L38;
        int r24 = 0 - r23;
    L32:
        if (r24 >= 0) goto L35;
        r24 = r24 + r7.size();
        goto L32
    L35:
        if (r24 < r7.size()) goto L37;
        r24 = r24 % r7.size();
    L37:
        r19.add(0, (Hct) r7.get(r24));
        r23 = r23 + 1;
        goto L30
    L38:
        int r25 = r20 - r22;
        int r26 = 1;
    L39:
        if (r26 >= r25) goto L47;
        int r27 = r26;
    L41:
        if (r27 >= 0) goto L44;
        r27 = r27 + r7.size();
        goto L41
    L44:
        if (r27 < r7.size()) goto L46;
        r27 = r27 % r7.size();
    L46:
        r19.add((Hct) r7.get(r27));
        r26 = r26 + 1;
        goto L39
    L47:
        return r19;
    }

    public TemperatureCache(Hct r3) {
        this.input = r3;
    }
}
