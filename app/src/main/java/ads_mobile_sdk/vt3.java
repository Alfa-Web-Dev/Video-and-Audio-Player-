package ads_mobile_sdk;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class vt3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final vt3 f17100d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f17101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f17102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f17103c;

    static {
        f17100d = new vt3(0.0f, 0.0f, 1.0f);
    }

    public vt3(float r3, float r4, float r5) {
        this.f17101a = r3;
        this.f17102b = r4;
        this.f17103c = r5;
    }

    public final vt3 a(vt3 r5, float r6) {
        Intrinsics.h(r5, TypedValues.AttributesType.S_TARGET);
        float r3 = this.f17101a;
        float r4 = ((r5.f17101a - r3) * r6) + r3;
        float r7 = this.f17102b;
        float r8 = ((r5.f17102b - r7) * r6) + r7;
        float r9 = this.f17103c;
        return new vt3(r4, r8, ((r5.f17103c - r9) * r6) + r9);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof vt3) == true) goto L8;
        return false;
    L8:
        vt3 r6 = (vt3) r5;
        if (Float.compare(this.f17101a, r6.f17101a) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f17102b, r6.f17102b) == 0) goto L15;
        return false;
    L15:
        if (Float.compare(this.f17103c, r6.f17103c) == 0) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = Float.hashCode(this.f17101a) * 31;
        int r4 = (Float.hashCode(this.f17102b) + r3) * 31;
        return Float.hashCode(this.f17103c) + r4;
    }

    public final String toString() {
        return "SqueezeTransform(left=" + this.f17101a + ", top=" + this.f17102b + ", scale=" + this.f17103c + ")";
    }
}
