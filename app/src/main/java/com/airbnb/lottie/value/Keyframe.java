package com.airbnb.lottie.value;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.LottieComposition;

/* JADX INFO: loaded from: classes2.dex */
public class Keyframe<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LottieComposition f23308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f23309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f23310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Interpolator f23311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f23312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator f23313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f23314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f23315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f23316i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f23317j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f23318k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f23319l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f23320m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f23321n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PointF f23322o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PointF f23323p;

    public Keyframe(LottieComposition r3, Object r4, Object r5, Interpolator r6, float r7, Float r8) {
        this.f23316i = -3987645.8f;
        this.f23317j = -3987645.8f;
        this.f23318k = 784923401;
        this.f23319l = 784923401;
        this.f23320m = Float.MIN_VALUE;
        this.f23321n = Float.MIN_VALUE;
        this.f23322o = null;
        this.f23323p = null;
        this.f23308a = r3;
        this.f23309b = r4;
        this.f23310c = r5;
        this.f23311d = r6;
        this.f23312e = null;
        this.f23313f = null;
        this.f23314g = r7;
        this.f23315h = r8;
    }

    public boolean a(float r3) {
        if (r3 >= f()) goto L5;
        return false;
    L5:
        if (r3 >= c()) goto L10;
        return true;
    L10:
        return false;
    }

    public Keyframe b(Object r3, Object r4) {
        return new Keyframe(r3, r4);
    }

    public float c() {
        if (this.f23308a != null) goto L6;
        return 1.0f;
    L6:
        if (this.f23321n != Float.MIN_VALUE) goto L12;
        if (this.f23315h != null) goto L10;
        this.f23321n = 1.0f;
        goto L12
    L10:
        this.f23321n = f() + ((this.f23315h.floatValue() - this.f23314g) / this.f23308a.e());
    L12:
        return this.f23321n;
    }

    public float d() {
        if (this.f23317j != (-3987645.8f)) goto L6;
        this.f23317j = ((Float) this.f23310c).floatValue();
    L6:
        return this.f23317j;
    }

    public int e() {
        if (this.f23319l != 784923401) goto L6;
        this.f23319l = ((Integer) this.f23310c).intValue();
    L6:
        return this.f23319l;
    }

    public float f() {
        LottieComposition r3 = this.f23308a;
        if (r3 != null) goto L7;
        return 0.0f;
    L7:
        if (this.f23320m != Float.MIN_VALUE) goto L10;
        this.f23320m = (this.f23314g - r3.p()) / this.f23308a.e();
    L10:
        return this.f23320m;
    }

    public float g() {
        if (this.f23316i != (-3987645.8f)) goto L6;
        this.f23316i = ((Float) this.f23309b).floatValue();
    L6:
        return this.f23316i;
    }

    public int h() {
        if (this.f23318k != 784923401) goto L6;
        this.f23318k = ((Integer) this.f23309b).intValue();
    L6:
        return this.f23318k;
    }

    public boolean i() {
        if (this.f23311d == null) goto L5;
        return false;
    L5:
        if (this.f23312e == null) goto L7;
        return false;
    L7:
        if (this.f23313f != null) goto L13;
        return true;
    L13:
        return false;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f23309b + ", endValue=" + this.f23310c + ", startFrame=" + this.f23314g + ", endFrame=" + this.f23315h + ", interpolator=" + this.f23311d + '}';
    }

    public Keyframe(LottieComposition r3, Object r4, Object r5, Interpolator r6, Interpolator r7, float r8, Float r9) {
        this.f23316i = -3987645.8f;
        this.f23317j = -3987645.8f;
        this.f23318k = 784923401;
        this.f23319l = 784923401;
        this.f23320m = Float.MIN_VALUE;
        this.f23321n = Float.MIN_VALUE;
        this.f23322o = null;
        this.f23323p = null;
        this.f23308a = r3;
        this.f23309b = r4;
        this.f23310c = r5;
        this.f23311d = null;
        this.f23312e = r6;
        this.f23313f = r7;
        this.f23314g = r8;
        this.f23315h = r9;
    }

    protected Keyframe(LottieComposition r3, Object r4, Object r5, Interpolator r6, Interpolator r7, Interpolator r8, float r9, Float r10) {
        this.f23316i = -3987645.8f;
        this.f23317j = -3987645.8f;
        this.f23318k = 784923401;
        this.f23319l = 784923401;
        this.f23320m = Float.MIN_VALUE;
        this.f23321n = Float.MIN_VALUE;
        this.f23322o = null;
        this.f23323p = null;
        this.f23308a = r3;
        this.f23309b = r4;
        this.f23310c = r5;
        this.f23311d = r6;
        this.f23312e = r7;
        this.f23313f = r8;
        this.f23314g = r9;
        this.f23315h = r10;
    }

    public Keyframe(Object r3) {
        this.f23316i = -3987645.8f;
        this.f23317j = -3987645.8f;
        this.f23318k = 784923401;
        this.f23319l = 784923401;
        this.f23320m = Float.MIN_VALUE;
        this.f23321n = Float.MIN_VALUE;
        this.f23322o = null;
        this.f23323p = null;
        this.f23308a = null;
        this.f23309b = r3;
        this.f23310c = r3;
        this.f23311d = null;
        this.f23312e = null;
        this.f23313f = null;
        this.f23314g = Float.MIN_VALUE;
        this.f23315h = Float.valueOf(Float.MAX_VALUE);
    }

    private Keyframe(Object r3, Object r4) {
        this.f23316i = -3987645.8f;
        this.f23317j = -3987645.8f;
        this.f23318k = 784923401;
        this.f23319l = 784923401;
        this.f23320m = Float.MIN_VALUE;
        this.f23321n = Float.MIN_VALUE;
        this.f23322o = null;
        this.f23323p = null;
        this.f23308a = null;
        this.f23309b = r3;
        this.f23310c = r4;
        this.f23311d = null;
        this.f23312e = null;
        this.f23313f = null;
        this.f23314g = Float.MIN_VALUE;
        this.f23315h = Float.valueOf(Float.MAX_VALUE);
    }
}
