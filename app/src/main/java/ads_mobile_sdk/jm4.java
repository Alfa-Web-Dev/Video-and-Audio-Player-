package ads_mobile_sdk;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class jm4 {
    public static /* bridge */ /* synthetic */ PackageInfo a(PackageManager r3, String r4, PackageManager.PackageInfoFlags r5) {
        return r3.getPackageInfo(r4, r5);
    }
}
