package com.bytedance.sdk.component.adexpress.dynamic.nf;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.sh.no;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    public static int qam(no r3) {
        if (r3 != null) goto L5;
        return 0;
    L5:
        String r4 = r3.il();
        String r5 = r3.sks();
        if (TextUtils.isEmpty(r5) == false) goto L8;
    L25:
        return 0;
    L8:
        if (TextUtils.isEmpty(r4) == true) goto L25;
        if (r5.equals("creative") == true) goto L14;
        return 0;
    L14:
        if (r4.equals("shake") == false) goto L18;
        return 2;
    L18:
        if (r4.equals("twist") == false) goto L22;
        return 3;
    L22:
        if (r4.equals("slide") == false) goto L25;
        return 1;
    }
}
