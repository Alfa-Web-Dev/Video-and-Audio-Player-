package com.airbnb.lottie.model;

import android.graphics.PointF;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DocumentData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Justification f22796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f22799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22801i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f22802j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f22803k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PointF f22804l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f22805m;

    public static final enum Justification extends Enum<Justification> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Justification f22806a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Justification f22807b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Justification f22808c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ Justification[] f22809d = null;

        static {
            f22806a = new Justification("LEFT_ALIGN", 0);
            f22807b = new Justification("RIGHT_ALIGN", 1);
            f22808c = new Justification("CENTER", 2);
            f22809d = d();
        }

        private Justification(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Justification[] d() {
            return new Justification[]{f22806a, f22807b, f22808c};
        }

        public static Justification valueOf(String r3) {
            return (Justification) Enum.valueOf(Justification.class, r3);
        }

        public static Justification[] values() {
            return (Justification[]) f22809d.clone();
        }
    }

    public DocumentData(String r3, String r4, float r5, Justification r6, int r7, float r8, float r9, int r10, int r11, float r12, boolean r13, PointF r14, PointF r15) {
        a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
    }

    public void a(String r3, String r4, float r5, Justification r6, int r7, float r8, float r9, int r10, int r11, float r12, boolean r13, PointF r14, PointF r15) {
        this.f22793a = r3;
        this.f22794b = r4;
        this.f22795c = r5;
        this.f22796d = r6;
        this.f22797e = r7;
        this.f22798f = r8;
        this.f22799g = r9;
        this.f22800h = r10;
        this.f22801i = r11;
        this.f22802j = r12;
        this.f22803k = r13;
        this.f22804l = r14;
        this.f22805m = r15;
    }

    public int hashCode() {
        int r3 = (((((int) ((((this.f22793a.hashCode() * 31) + this.f22794b.hashCode()) * 31) + this.f22795c)) * 31) + this.f22796d.ordinal()) * 31) + this.f22797e;
        long r4 = Float.floatToRawIntBits(this.f22798f);
        return (((r3 * 31) + ((int) (r4 ^ (r4 >>> 32)))) * 31) + this.f22800h;
    }

    public DocumentData() {
    }
}
