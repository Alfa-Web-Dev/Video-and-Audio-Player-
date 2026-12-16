package ads_mobile_sdk;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.PowerManager;
import android.os.Process;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public static boolean a(Context r7) {
        Intrinsics.h(r7, "<this>");
        KeyguardManager r3 = (KeyguardManager) r7.getSystemService(KeyguardManager.class);
        if (r3 != null) goto L5;
        return false;
    L5:
        PowerManager r4 = (PowerManager) r7.getSystemService(PowerManager.class);
        if (r4 != null) goto L8;
        return false;
    L8:
        ActivityManager r8 = (ActivityManager) r7.getSystemService(ActivityManager.class);
        if (r8 != null) goto L11;
        return false;
    L11:
        List<ActivityManager.RunningAppProcessInfo> r9 = r8.getRunningAppProcesses();
        if (r9 != null) goto L14;
        return false;
    L14:
        Iterator<ActivityManager.RunningAppProcessInfo> r10 = r9.iterator();
    L16:
        if (r10.hasNext() == false) goto L27;
        ActivityManager.RunningAppProcessInfo r5 = r10.next();
        if (Process.myPid() != r5.pid) goto L16;
        if (r4.isInteractive() == false) goto L27;
        if (r3.isKeyguardLocked() == true) goto L27;
        if (r5.importance != 100) goto L27;
        return false;
    L27:
        return true;
    }
}
