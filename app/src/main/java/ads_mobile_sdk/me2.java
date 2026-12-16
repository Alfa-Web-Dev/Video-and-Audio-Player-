package ads_mobile_sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class me2 {
    public static final int a(Context r3) {
        Intrinsics.h(r3, "context");
        if (c(r3, "android.permission.ACCESS_NETWORK_STATE") == false) goto L8;
        NetworkInfo r4 = ((ConnectivityManager) r3.getSystemService(ConnectivityManager.class)).getActiveNetworkInfo();
        if (r4 != null) goto L7;
        return -1;
    L7:
        return r4.getDetailedState().ordinal();
    L8:
        return -1;
    }

    public static final int b(Context r3, NetworkCapabilities r4) {
        Intrinsics.h(r3, "context");
        if (c(r3, "android.permission.ACCESS_NETWORK_STATE") == false) goto L16;
        if (r4 != null) goto L7;
        return -1;
    L7:
        if (r4.hasTransport(3) == false) goto L11;
        return 9;
    L11:
        if (r4.hasTransport(1) == false) goto L14;
        return 1;
    L14:
        if (r4.hasTransport(0) == false) goto L16;
        return 0;
    L16:
        return -1;
    }

    public static final boolean c(Context r3, String r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "permissionName");
        if (r3.checkSelfPermission(r4) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final String d(Context r3) {
        Intrinsics.h(r3, "context");
        String r4 = ((TelephonyManager) r3.getSystemService(TelephonyManager.class)).getNetworkOperator();
        Intrinsics.g(r4, "getNetworkOperator(...)");
        return r4;
    }

    public static final int e(Context r3) {
        Intrinsics.h(r3, "context");
        if (c(r3, "android.permission.READ_PHONE_STATE") == true) goto L12;
        if (Build.VERSION.SDK_INT >= 33) goto L7;
        return 0;
    L7:
        if (c(r3, "android.permission.READ_BASIC_PHONE_STATE") == true) goto L12;
        return 0;
    L12:
        return ((TelephonyManager) r3.getSystemService(TelephonyManager.class)).getDataNetworkType();
    }

    public static final int f(Context r3) {
        Intrinsics.h(r3, "context");
        return ((TelephonyManager) r3.getSystemService(TelephonyManager.class)).getPhoneType();
    }

    public static final boolean g(Context r3) {
        Intrinsics.h(r3, "context");
        if (c(r3, "android.permission.ACCESS_NETWORK_STATE") == true) goto L5;
        return false;
    L5:
        return ((ConnectivityManager) r3.getSystemService(ConnectivityManager.class)).isActiveNetworkMetered();
    }
}
