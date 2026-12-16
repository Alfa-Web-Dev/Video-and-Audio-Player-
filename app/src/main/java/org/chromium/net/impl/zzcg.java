package org.chromium.net.impl;

import android.os.Build;
import android.os.SystemProperties;
import android.util.Log;
import java.util.Locale;
import org.jaudiotagger.tag.reference.Languages;

/* JADX INFO: loaded from: classes7.dex */
final class zzcg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Integer f98098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f98099b;

    static int a() {
        if (f98098a != null) goto L35;
        String r3 = SystemProperties.get("debug.cronet.trace_netlog", "heavily_redacted");
        boolean r4 = true;
        int r5 = 0;
        if (r3.equals("heavily_redacted") == false) goto L8;
    L6:
        int r6 = 0;
    L17:
        if (r6 > 0) goto L19;
    L32:
        r5 = r6;
    L33:
        f98098a = Integer.valueOf(r5);
        goto L35
    L19:
        if (f98099b != null) goto L30;
        String r7 = Build.TYPE;
        if (r7.equals("userdebug") == false) goto L23;
    L28:
        f98099b = Boolean.valueOf(r4);
        goto L30
    L23:
        if (r7.equals(Languages.DEFAULT_ID) == true) goto L28;
        if ((2 & org.chromium.base.zze.a().getApplicationInfo().flags) != 0) goto L28;
        r4 = false;
    L30:
        if (f98099b.booleanValue() == true) goto L32;
        Log.w("cn_DebugFlags", String.format(Locale.US, "Ignoring requested Cronet trace netlog capture mode (%s=%s) because neither the device nor app are debuggable", new Object[]{"debug.cronet.trace_netlog", r3}));
        goto L33
    L8:
        if (r3.equals("on") == false) goto L11;
        r6 = 1;
        goto L17
    L11:
        if (r3.equals("include_sensitive") == false) goto L14;
        r6 = 2;
        goto L17
    L14:
        if (r3.equals("everything") == false) goto L16;
        r6 = 3;
        goto L17
    L16:
        Log.w("cn_DebugFlags", String.format(Locale.US, "Unknown value for %s system property, ignoring: %s", new Object[]{"debug.cronet.trace_netlog", r3}));
    L35:
        return f98098a.intValue();
    }
}
