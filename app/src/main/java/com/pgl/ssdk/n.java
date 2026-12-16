package com.pgl.ssdk;

import ads_mobile_sdk.xj4;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
public class n {
    public static String a(List<String> r3) {
        if (r3 != null) goto L4;
        return "";
    L4:
        if (r3.isEmpty() == true) goto L9;
        List<String> r4 = b(new ArrayList(new TreeSet(r3)));
        return xj4.a("|", r4.subList(0, Math.min(r4.size(), 100)));
    L9:
        return "";
    }

    private static List<String> b(List<String> r33) {
        if (r33 != null) goto L4;
    L19:
        return r33;
    L4:
        if (r33.isEmpty() == true) goto L19;
        String[] r3 = {"abc_", "$avd_hide_", "avd_hide_", "$avd_show_", "avd_show_", "m3_avd_", "$m3_avd_", "ic_mtrl_", "$mtrl_", "mtrl_", "btn_checkbox_", "bd_progress_", "bd_bg_", "btn_radio_", "pangle_", "anythink_", "mbridge_", "sig_", "klevin", "$applovin_", "applovin_", "ad_mob_", "admob_", "common_google_", "bigo_", "mobads_", "tapad_", "vivo_module_", "com_facebook_", "tt_", "audience_network.dex", "-journal"};
        Iterator<String> r4 = r33.iterator();
    L7:
        if (r4.hasNext() == false) goto L19;
        String r5 = r4.next();
        int r6 = 0;
    L10:
        if (r6 >= 32) goto L7;
        String r7 = r3[r6];
        if (TextUtils.isEmpty(r7) == true) goto L18;
        if (r5.startsWith(r7) == true) goto L17;
        if (r5.endsWith(r7) == false) goto L18;
    L17:
        r4.remove();
    L18:
        r6 = r6 + 1;
        goto L10
    }
}
