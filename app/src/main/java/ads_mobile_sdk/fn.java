package ads_mobile_sdk;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class fn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c24 f4868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4870d;

    public fn(Context r3, c24 r4) {
        Intrinsics.h(r3, "applicationContext");
        Intrinsics.h(r4, "traceLogger");
        this.f4867a = r3;
        this.f4868b = r4;
        this.f4869c = 1.0f;
    }

    public final void a(boolean r3) {
        this.f4870d = r3;
    }

    public final void a(float r3) {
        this.f4869c = r3;
    }
}
