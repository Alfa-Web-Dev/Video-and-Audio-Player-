package ads_mobile_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class qe3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f13007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f13008c;

    public qe3(Context r3) {
        Intrinsics.h(r3, "context");
        this.f13006a = r3;
        this.f13007b = LazyKt.b(new pe3(this));
        this.f13008c = LazyKt.b(oe3.f11581a);
    }

    public static final boolean a(qe3 r4) {
        r4.getClass();
        SharedPreferences r5 = r4.f13006a.getSharedPreferences("GoogleMobileAds", 0);     // Catch: Throwable -> L8
        int r3 = r5.getInt("runtime_js_engine_selection_count", 0);     // Catch: Throwable -> L8
        if (r3 <= 0) goto L7;
        Intrinsics.e(r5);     // Catch: Throwable -> L8
        SharedPreferences.Editor r6 = r5.edit();     // Catch: Throwable -> L8
        r6.putInt("runtime_js_engine_selection_count", r3 - 1);     // Catch: Throwable -> L8
        r6.apply();     // Catch: Throwable -> L8
        return true;
    L7:
        return false;
    }

    public final boolean a() {
        if (Build.VERSION.SDK_INT >= 29) goto L5;
        return false;
    L5:
        if (((Boolean) this.f13008c.getValue()).booleanValue() == true) goto L7;
        return false;
    L7:
        if (((Boolean) this.f13007b.getValue()).booleanValue() == false) goto L13;
        return true;
    L13:
        return false;
    }
}
