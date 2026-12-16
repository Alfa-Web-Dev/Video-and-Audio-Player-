package androidx.core.telephony;

import android.annotation.SuppressLint;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class TelephonyManagerCompat {
    private static Method sGetDeviceIdMethod;
    private static Method sGetSubIdMethod;

    @RequiresApi(23)
    private static class Api23Impl {
        private Api23Impl() {
        }

        @Nullable
        @RequiresPermission("android.permission.READ_PHONE_STATE")
        @SuppressLint({"MissingPermission"})
        static String getDeviceId(TelephonyManager r3, int r4) {
            return r3.getDeviceId(r4);
        }
    }

    @RequiresApi(26)
    private static class Api26Impl {
        private Api26Impl() {
        }

        @Nullable
        @RequiresPermission("android.permission.READ_PHONE_STATE")
        @SuppressLint({"MissingPermission"})
        static String getImei(TelephonyManager r3) {
            return r3.getImei();
        }
    }

    @RequiresApi(30)
    private static class Api30Impl {
        private Api30Impl() {
        }

        static int getSubscriptionId(TelephonyManager r3) {
            return r3.getSubscriptionId();
        }
    }

    private TelephonyManagerCompat() {
    }

    @Nullable
    @RequiresPermission("android.permission.READ_PHONE_STATE")
    @SuppressLint({"MissingPermission"})
    public static String getImei(@NonNull TelephonyManager r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        int r4 = getSubscriptionId(r3);
        if (r4 == Integer.MAX_VALUE) goto L13;
        if (r4 == (-1)) goto L13;
        return Api23Impl.getDeviceId(r3, SubscriptionManagerCompat.getSlotIndex(r4));
    L13:
        return r3.getDeviceId();
    L5:
        return Api26Impl.getImei(r3);
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public static int getSubscriptionId(@NonNull TelephonyManager r3) {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        if (sGetSubIdMethod != null) goto L9;
        Method r4 = TelephonyManager.class.getDeclaredMethod("getSubId", null);     // Catch: Throwable -> L17
        sGetSubIdMethod = r4;     // Catch: Throwable -> L17
        r4.setAccessible(true);     // Catch: Throwable -> L17
    L9:
        Integer r5 = (Integer) sGetSubIdMethod.invoke(r3, null);     // Catch: Throwable -> L17
        if (r5 != null) goto L12;
        return Integer.MAX_VALUE;
    L12:
        if (r5.intValue() == (-1)) goto L20;
        return r5.intValue();
    L20:
        return Integer.MAX_VALUE;
    L21:
        return Integer.MAX_VALUE;
    L5:
        return Api30Impl.getSubscriptionId(r3);
    }
}
