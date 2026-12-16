package com.mbridge.msdk.config.component.info.provider.subprovider;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f52055a = "OtherDeviceInfoProvider";

    static {
    }

    public d() {
    }

    public Map<String, Object> a() {
        StatFs r3 = new StatFs(Environment.getDataDirectory().getPath());     // Catch: Throwable -> L4
        long r4 = r3.getTotalBytes();     // Catch: Throwable -> L4
        long r5 = r3.getBlockSizeLong();     // Catch: Throwable -> L4
        long r6 = r3.getAvailableBlocksLong() * r5;     // Catch: Throwable -> L4
        HashMap r7 = new HashMap();     // Catch: Throwable -> L4
        r7.put("totalSpace", Long.valueOf(r4));     // Catch: Throwable -> L4
        r7.put("freeExternalSize", Long.valueOf(r6));     // Catch: Throwable -> L4
        return r7;
    L4:
        th = move-exception;
        q0.b(f52055a, th.getMessage(), th);
        return null;
    }

    public String b(Context r5) {
        if (r5 != null) goto L19;
        return "-1";
    L19:
        AudioManager r6 = (AudioManager) r5.getApplicationContext().getSystemService("audio");     // Catch: Throwable -> L8
        int r3 = -1;
        if (r6 == null) goto L10;
        int r4 = r6.getStreamMaxVolume(3);     // Catch: Throwable -> L8
    L11:
        if (r6 == null) goto L13;
        r3 = r6.getStreamVolume(3);     // Catch: Throwable -> L8
    L13:
        String r7 = new DecimalFormat("0.0").format(r3 / r4);     // Catch: Throwable -> L8
        if (TextUtils.isEmpty(r7) == false) goto L16;
        return "-1";
    L16:
        return r7;
    L10:
        r4 = -1;
    L8:
        th = move-exception;
        q0.b(f52055a, th.getMessage());
        return "-1";
    }

    public float c(Context r3) {
        if (r3 != null) goto L12;
        return -1.0f;
    L12:
        Resources r4 = r3.getResources();     // Catch: Throwable -> L9
        if (r4 == null) goto L11;
        return r4.getConfiguration().fontScale;
    L11:
        return -1.0f;
    L9:
        th = move-exception;
        q0.b(f52055a, th.getMessage());
        goto L11
    }

    public int d(Context r3) {
        if (r3 != null) goto L10;
        return -1;
    L10:
        return ((PowerManager) r3.getSystemService("power")).isPowerSaveMode() ? 1 : 0;
    L7:
        th = move-exception;
        q0.b(f52055a, th.getMessage());
        return -1;
    }

    public String b() {
        return TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH);
    L4:
        th = move-exception;
        q0.b(f52055a, th.getMessage(), th);
        return "";
    }

    public Map<String, Object> a(Context r5) {
        Intent r6 = r5.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        HashMap r3 = new HashMap();
        if (r6 == null) goto L13;
        int r4 = r6.getIntExtra("level", -1);
        int r7 = r6.getIntExtra("scale", -1);
        if (r4 == (-1)) goto L8;
        if (r7 == (-1)) goto L8;
        int r8 = (r4 * 100) / r7;
    L9:
        int r9 = r6.getIntExtra("status", -1);
        r3.put("batteryLevel", Integer.valueOf(r8));
        int r10 = 2;
        if (r9 != 2) goto L12;
        r10 = 1;
    L12:
        r3.put("charging", Integer.valueOf(r10));
    L8:
        r8 = -1;
    L13:
        return r3;
    }
}
