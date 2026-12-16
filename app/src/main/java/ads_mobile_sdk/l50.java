package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l50 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f9115a;

    public l50(ok1 r3) {
        this.f9115a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        Context r3 = (Context) this.f9115a.get();
        Intrinsics.h(r3, "context");
        PackageManager r4 = r3.getPackageManager();
        if (r4 == null) goto L7;
        PackageInfo r5 = r4.getPackageInfo(r3.getPackageName(), 128);
        if (r5 == null) goto L7;
        int r6 = r5.versionCode;
    L9:
        return Integer.valueOf(r6);
    L7:
        r6 = 0;
        goto L9
    }
}
