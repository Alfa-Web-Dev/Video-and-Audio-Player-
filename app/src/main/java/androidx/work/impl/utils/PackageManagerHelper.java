package androidx.work.impl.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import androidx.work.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class PackageManagerHelper {
    private static final String TAG = null;

    static {
        TAG = Logger.tagWithPrefix("PackageManagerHelper");
    }

    private PackageManagerHelper() {
    }

    private static int getComponentEnabledSetting(@NonNull Context r3, @NonNull String r4) {
        return r3.getPackageManager().getComponentEnabledSetting(new ComponentName(r3, r4));
    }

    private static boolean isComponentEnabled(int r3, boolean r4) {
        if (r3 != 0) goto L5;
        return r4;
    L5:
        if (r3 != 1) goto L7;
        return true;
    L7:
        return false;
    }

    public static boolean isComponentExplicitlyEnabled(@NonNull Context r3, @NonNull Class<?> r4) {
        return isComponentEnabled(getComponentEnabledSetting(r3, r4.getName()), false);
    }

    public static void setComponentEnabled(@NonNull Context r5, @NonNull Class<?> r6, boolean r7) {
        String r3 = "disabled";
    L7:
        e = move-exception;
        Logger r4 = Logger.get();
        String r8 = TAG;
        StringBuilder r9 = new StringBuilder();
        r9.append(r6.getName());
        r9.append("could not be ");
        if (r7 == false) goto L22;
        r3 = "enabled";
    L22:
        r9.append(r3);
        r4.debug(r8, r9.toString(), e);
        return;
    L4:
        if (r7 != isComponentEnabled(getComponentEnabledSetting(r5, r6.getName()), false)) goto L9;
        Logger.get().debug(TAG, "Skipping component enablement for " + r6.getName());     // Catch: Exception -> L7
        return;
    L9:
        PackageManager r10 = r5.getPackageManager();     // Catch: Exception -> L7
        ComponentName r11 = new ComponentName(r5, r6.getName());     // Catch: Exception -> L7
        if (r7 == false) goto L12;
        int r12 = 1;
    L13:
        r10.setComponentEnabledSetting(r11, r12, 1);     // Catch: Exception -> L7
        Logger r13 = Logger.get();     // Catch: Exception -> L7
        String r14 = TAG;     // Catch: Exception -> L7
        StringBuilder r15 = new StringBuilder();     // Catch: Exception -> L7
        r15.append(r6.getName());     // Catch: Exception -> L7
        r15.append(" ");     // Catch: Exception -> L7
        if (r7 == false) goto L16;
        String r16 = "enabled";
    L17:
        r15.append(r16);     // Catch: Exception -> L7
        r13.debug(r14, r15.toString());     // Catch: Exception -> L7
        return;
    L16:
        r16 = "disabled";
        goto L17
    L12:
        r12 = 2;
        goto L13
    }

    public static boolean isComponentExplicitlyEnabled(@NonNull Context r3, @NonNull String r4) {
        if (getComponentEnabledSetting(r3, r4) != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
