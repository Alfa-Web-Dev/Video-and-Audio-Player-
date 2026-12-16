package ads_mobile_sdk;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class li2 implements mo, pp0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static li2 f9448f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tp0 f9450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final op0 f9451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public sp0 f9452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public da f9453e;

    public li2(tp0 r3, op0 r4) {
        this.f9449a = 0.0f;
        this.f9450b = r3;
        this.f9451c = r4;
    }

    @Override // ads_mobile_sdk.mo
    public final void a(boolean r4) {
        if (r4 == false) goto L7;
        z34.f19653g.getClass();
        if (z34.f19655i != null) goto L11;
        Handler r5 = new Handler(Looper.getMainLooper());
        z34.f19655i = r5;
        r5.post(z34.f19656j);
        z34.f19655i.postDelayed(z34.f19657k, 200);
        return;
    L11:
        return;
    L7:
        z34.f19653g.getClass();
        Handler r6 = z34.f19655i;
        if (r6 == null) goto L12;
        r6.removeCallbacks(z34.f19657k);
        z34.f19655i = null;
        return;
    }

    public static li2 a() {
        if (f9448f != null) goto L6;
        op0 r3 = new op0();
        f9448f = new li2(new tp0(), r3);
    L6:
        return f9448f;
    }
}
