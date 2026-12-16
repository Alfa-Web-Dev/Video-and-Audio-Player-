package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class bp0 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dp0 f1443a;

    public bp0(dp0 r3) {
        this.f1443a = r3;
        super(0);
    }

    public final String a() {
        Context r3 = dp0.a(this.f1443a).getApplicationContext();
        if (r3 != null) goto L5;
        r3 = dp0.a(this.f1443a);
    L5:
        dp0 r4 = this.f1443a;
        PackageManager r5 = dp0.a(r4).getPackageManager();
        Intrinsics.g(r5, "getPackageManager(...)");
        ResolveInfo r6 = dp0.a(r4, r5);
        if (r6 != null) goto L8;
        return null;
    L8:
        ActivityInfo r7 = r6.activityInfo;
        if (r7 != null) goto L17;
        return null;
    L17:
        PackageInfo r8 = r3.getPackageManager().getPackageInfo(r7.packageName, 0);     // Catch: PackageManager.NameNotFoundException -> L16
        if (r8 == null) goto L15;
        return r8.versionCode + "." + r7.packageName;
    L15:
        return null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        return a();
    }
}
