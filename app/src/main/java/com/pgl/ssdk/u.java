package com.pgl.ssdk;

import ads_mobile_sdk.xj4;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AccessibilityManager f58751a;

    static {
    }

    private static AccessibilityManager a(Context r3) {
        if (f58751a != null) goto L6;
        f58751a = (AccessibilityManager) r3.getSystemService("accessibility");
    L6:
        return f58751a;
    }

    public static String b(Context r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        AccessibilityManager r5 = a(r4);
        if (r5 != null) goto L8;
        return null;
    L8:
        List<AccessibilityServiceInfo> r6 = r5.getEnabledAccessibilityServiceList(-1);
        if (r6 != null) goto L11;
        return null;
    L11:
        ArrayList r3 = new ArrayList();
        int r7 = 0;
    L13:
        if (r7 >= r6.size()) goto L21;
        AccessibilityServiceInfo r8 = r6.get(r7);
        if (r8 == null) goto L19;
        String r9 = String.format("%s#%s", new Object[]{r8.getResolveInfo().serviceInfo.packageName, r8.getResolveInfo().serviceInfo.name});
        if (r3.contains(r9) == true) goto L19;
        r3.add(r9);
    L19:
        r7 = r7 + 1;
        goto L13
    L21:
        return xj4.a(",", r3);
    }
}
