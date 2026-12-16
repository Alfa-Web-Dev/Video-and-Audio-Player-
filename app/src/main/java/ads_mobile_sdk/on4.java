package ads_mobile_sdk;

import android.app.AppOpsManager;
import android.app.AppOpsManager$OnOpActiveChangedListener;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class on4 {
    public static /* bridge */ /* synthetic */ void a(AppOpsManager r3, String[] r4, Executor r5, AppOpsManager$OnOpActiveChangedListener r6) {
        r3.startWatchingActive(r4, r5, r6);
    }
}
