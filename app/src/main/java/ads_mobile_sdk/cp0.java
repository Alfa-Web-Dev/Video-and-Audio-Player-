package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class cp0 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dp0 f2258a;

    public cp0(dp0 r3) {
        this.f2258a = r3;
        super(0);
    }

    public final String a() {
        Context r3 = dp0.a(this.f2258a).getApplicationContext();     // Catch: Exception -> L11
        if (r3 != null) goto L5;
        r3 = dp0.a(this.f2258a);     // Catch: Exception -> L11
    L5:
        PackageInfo r4 = r3.getPackageManager().getPackageInfo("com.android.vending", 128);     // Catch: Exception -> L11
        if (r4 == null) goto L9;
        return r4.versionCode + "." + r4.packageName;
    L9:
        return null;
    L14:
        return null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        return a();
    }
}
