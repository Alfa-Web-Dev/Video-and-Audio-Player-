package ads_mobile_sdk;

import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class fi4 {
    public static /* bridge */ /* synthetic */ InstallSourceInfo a(PackageManager r3, String r4) {
        return r3.getInstallSourceInfo(r4);
    }
}
