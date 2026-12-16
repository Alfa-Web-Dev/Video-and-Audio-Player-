package com.pgl.ssdk;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
public class aj {
    public static String a() {
        if (Build.VERSION.SDK_INT < 26) goto L12;
        PackageInfo r3 = androidx.javascriptengine.n.a();
        if (r3 == null) goto L10;
        ApplicationInfo r4 = r3.applicationInfo;
        if (r4 != null) goto L9;
        return "!error!";
    L9:
        return r4.publicSourceDir;
    L10:
        return "!error!";
    L12:
        return "!version_error!";
    }
}
