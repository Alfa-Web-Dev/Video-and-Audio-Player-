package ads_mobile_sdk;

import android.app.ActivityManager;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class xh4 {
    public static /* bridge */ /* synthetic */ List a(ActivityManager r3, String r4, int r5, int r6) {
        return r3.getHistoricalProcessExitReasons(r4, r5, r6);
    }
}
