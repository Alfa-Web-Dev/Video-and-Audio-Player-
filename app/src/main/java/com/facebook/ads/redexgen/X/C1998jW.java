package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.mediarouter.media.MediaRouter;
import com.facebook.ads.internal.api.AdSettingsApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.UUID;
import org.jaudiotagger.audio.mp3.MPEGFrameHeader;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1998jW implements AdSettingsApi {
    public static byte[] A00;
    public static String[] A01;
    public static final String A02 = null;
    public static final Collection<String> A03 = null;
    public static volatile boolean A04;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 48);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{124, 119, 101, 8, 15, 9, 4, 31, 30, 13, 18, 24, 30, 4, 18, 31, 4, 19, 26, 8, 19, 4, 16, 30, 2, 107, 90, 76, 75, 31, 82, 80, 91, 90, 31, 91, 90, 73, 86, 92, 90, 31, 87, 94, 76, 87, 5, 31, 45, 18, 31, 20, 90, 14, 31, 9, 14, 19, 20, 29, 90, 3, 21, 15, 8, 90, 27, 10, 10, 90, 13, 19, 14, 18, 90, 60, 27, 25, 31, 24, 21, 21, 17, 93, 9, 90, 27, 30, 90, 15, 20, 19, 14, 9, 90, 3, 21, 15, 90, 23, 15, 9, 14, 90, 9, 10, 31, 25, 19, 28, 3, 90, 14, 18, 31, 90, 30, 31, 12, 19, 25, 31, 90, 18, 27, 9, 18, 31, 30, 90, 51, 62, 90, 14, 21, 90, 31, 20, 9, 15, 8, 31, 90, 14, 18, 31, 90, 30, 31, 22, 19, 12, 31, 8, 3, 90, 21, 28, 90, 14, 31, 9, 14, 90, 27, 30, 9, 86, 90, 27, 30, 30, 90, 14, 18, 31, 90, 28, 21, 22, 22, 21, 13, 19, 20, 29, 90, 25, 21, 30, 31, 90, 24, 31, 28, 21, 8, 31, 90, 22, 21, 27, 30, 19, 20, 29, 90, 27, 20, 90, 27, 30, 64, 90, 59, 30, 41, 31, 14, 14, 19, 20, 29, 9, 84, 27, 30, 30, 46, 31, 9, 14, 62, 31, 12, 19, 25, 31, 82, 88, 26, 27, 8, 23, 29, 27, 55, 26, 54, 31, 13, 22, 60, 52, 52, 60, 55, 62, 4, 40, 63, 48, 114, 101, 106, 102, 114, 127, 104, 40, 38, 96, 41, 61, 48, 39, 103, 105, 43, 47};
    }

    static {
        A01 = new String[]{"TFkOB7WAPr6F4oSDAD2lBM3orjMmpCql", "qm70b4Ur0FRBuwfAT3tN36vqG0Nf4UFd", "zPpQ1cnfbXvczPvVr", "8IvLkkrNdMNEKNCoxjkf6IUs19Br2Jri", "GW45NL8mXfcvSmeq7", "yk6fztNbTNbTdYOeWP4a4qU6KiJuVBGT", "Yi7aT5eKgI7tScmdPed7vydq7f2NoqCT", "ldtlhzHQs0POAzCz5K2SoOIZIeNjlq2l"};
        A01();
        A02 = AdInternalSettings.class.getSimpleName();
        A03 = new HashSet();
        A03.add(A00(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_SELECTED, 3, 49));
        A03.add(A00(MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3, 10, 107));
        A03.add(A00(265, 7, 32));
        A03.add(A00(272, 8, 111));
        A04 = false;
    }

    public C1998jW() {
    }

    public static void A02(String r5) {
        if (A04 == false) goto L5;
        return;
    L5:
        A04 = true;
        Log.i(A02, A00(25, 23, 15) + r5);
        Log.i(A02, A00(48, 192, 74) + r5 + A00(0, 3, 110));
    }

    @Override // com.facebook.ads.internal.api.AdSettingsApi
    public final boolean isTestMode(Context r9) {
        if (AdInternalSettings.isDebugBuild() == false) goto L5;
    L8:
        return true;
    L5:
        if (AdInternalSettings.isExplicitTestMode() == true) goto L8;
        if (A03.contains(Build.PRODUCT) == true) goto L8;
        MultithreadedBundleWrapper r5 = AdInternalSettings.sSettingsBundle;
        String r4 = A00(3, 22, 107);
        String r3 = r5.getString(r4, null);
        if (r3 != null) goto L18;
        SharedPreferences r6 = AbstractC2299oU.A00(r9);
        String r7 = A00(240, 12, 78);
        r3 = r6.getString(r7, null);
        if (TextUtils.isEmpty(r3) == false) goto L16;
        UUID r8 = UUID.randomUUID();
        if (A01[6].charAt(4) == 'r') goto L23;
        String[] r10 = A01;
        r10[4] = "ACuTT9OHS44wxpENU";
        r10[2] = "rDA9ItLQjR7JTNF9w";
        r3 = r8.toString();
        r6.edit().putString(r7, r3).apply();
        goto L16
    L23:
        throw new RuntimeException();
    L16:
        AdInternalSettings.sSettingsBundle.putString(r4, r3);
    L18:
        if (AdInternalSettings.getTestDevicesList().contains(r3) == false) goto L20;
        return true;
    L20:
        A02(r3);
        return false;
    }

    @Override // com.facebook.ads.internal.api.AdSettingsApi
    public final void turnOnDebugger() {
        AbstractC2275o5.A02();
    }
}
