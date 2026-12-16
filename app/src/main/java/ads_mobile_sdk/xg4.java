package ads_mobile_sdk;

import android.content.Intent;
import android.content.pm.PackageManager;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class xg4 {
    public static /* bridge */ /* synthetic */ List a(PackageManager r3, Intent r4, PackageManager.ResolveInfoFlags r5) {
        return r3.queryIntentActivities(r4, r5);
    }
}
