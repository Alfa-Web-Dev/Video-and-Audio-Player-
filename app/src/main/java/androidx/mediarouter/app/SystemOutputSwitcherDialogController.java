package androidx.mediarouter.app;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import androidx.annotation.NonNull;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class SystemOutputSwitcherDialogController {
    private static final String OUTPUT_SWITCHER_INTENT_ACTION_ANDROID_R = "com.android.settings.panel.action.MEDIA_OUTPUT";
    private static final String OUTPUT_SWITCHER_INTENT_ACTION_ANDROID_S = "com.android.systemui.action.LAUNCH_MEDIA_OUTPUT_DIALOG";
    private static final String OUTPUT_SWITCHER_INTENT_KEY_PACKAGE_NAME_ANDROID_R = "com.android.settings.panel.extra.PACKAGE_NAME";
    private static final String OUTPUT_SWITCHER_INTENT_KEY_PACKAGE_NAME_ANDROID_S = "package_name";
    private static final String PACKAGE_NAME_SYSTEM_UI = "com.android.systemui";

    private SystemOutputSwitcherDialogController() {
    }

    private static boolean isRunningOnWear(@NonNull Context r3) {
        return r3.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    private static boolean showBluetoothSettingsFragment(@NonNull Context r5) {
        Intent r3 = new Intent("android.settings.BLUETOOTH_SETTINGS").addFlags(268468224).putExtra("EXTRA_CONNECTION_ONLY", true).putExtra("android.bluetooth.devicepicker.extra.FILTER_TYPE", 1);
        Iterator<ResolveInfo> r4 = r5.getPackageManager().queryIntentActivities(r3, 0).iterator();
    L4:
        if (r4.hasNext() == false) goto L14;
        ActivityInfo r6 = r4.next().activityInfo;
        if (r6 == null) goto L4;
        ApplicationInfo r7 = r6.applicationInfo;
        if (r7 == null) goto L4;
        if ((r7.flags & 129) == 0) goto L4;
        r5.startActivity(r3);
        return true;
    L14:
        return false;
    }

    public static boolean showDialog(@NonNull Context r4) {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 31) goto L10;
        if (showDialogForAndroidSAndAbove(r4) == false) goto L7;
    L8:
        boolean r5 = true;
    L13:
        if (r5 == false) goto L16;
        return true;
    L16:
        if (isRunningOnWear(r4) == true) goto L18;
    L20:
        return false;
    L18:
        if (showBluetoothSettingsFragment(r4) == false) goto L20;
        return true;
    L7:
        if (showDialogForAndroidR(r4) == true) goto L8;
    L12:
        r5 = false;
        goto L13
    L10:
        if (r3 != 30) goto L12;
        r5 = showDialogForAndroidR(r4);
        goto L13
    }

    private static boolean showDialogForAndroidR(@NonNull Context r4) {
        Intent r3 = new Intent().addFlags(268435456).setAction(OUTPUT_SWITCHER_INTENT_ACTION_ANDROID_R).putExtra(OUTPUT_SWITCHER_INTENT_KEY_PACKAGE_NAME_ANDROID_R, r4.getPackageName());
        Iterator<ResolveInfo> r5 = r4.getPackageManager().queryIntentActivities(r3, 0).iterator();
    L4:
        if (r5.hasNext() == false) goto L14;
        ActivityInfo r6 = r5.next().activityInfo;
        if (r6 == null) goto L4;
        ApplicationInfo r7 = r6.applicationInfo;
        if (r7 == null) goto L4;
        if ((r7.flags & 129) == 0) goto L4;
        r4.startActivity(r3);
        return true;
    L14:
        return false;
    }

    private static boolean showDialogForAndroidSAndAbove(@NonNull Context r4) {
        Intent r3 = new Intent().setAction(OUTPUT_SWITCHER_INTENT_ACTION_ANDROID_S).setPackage(PACKAGE_NAME_SYSTEM_UI).putExtra("package_name", r4.getPackageName());
        Iterator<ResolveInfo> r5 = r4.getPackageManager().queryBroadcastReceivers(r3, 0).iterator();
    L4:
        if (r5.hasNext() == false) goto L14;
        ActivityInfo r6 = r5.next().activityInfo;
        if (r6 == null) goto L4;
        ApplicationInfo r7 = r6.applicationInfo;
        if (r7 == null) goto L4;
        if ((r7.flags & 129) == 0) goto L4;
        r4.sendBroadcast(r3);
        return true;
    L14:
        return false;
    }
}
