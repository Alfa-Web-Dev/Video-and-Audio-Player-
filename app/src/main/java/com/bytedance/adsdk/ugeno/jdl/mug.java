package com.bytedance.adsdk.ugeno.jdl;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class mug {
    public static no.qam qam(String r5, JSONObject r6) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return null;
    L5:
        no.qam r3 = new no.qam();
        String r7 = com.bytedance.adsdk.ugeno.sh.nf.qam(r5, r6);
        if (r7.contains("#") == false) goto L8;
        r7 = r7.replace("#", "%23");
    L8:
        Uri r4 = Uri.parse(r7);
        if (r4 != null) goto L11;
        return null;
    L11:
        r3.lej(r7);
        if (TextUtils.isEmpty(r4.getScheme()) == true) goto L14;
        r3.qam(r4.getScheme());
    L14:
        String r8 = r4.getAuthority();
        if (TextUtils.isEmpty(r8) == false) goto L17;
        r8 = r4.getPath();
    L17:
        r3.nf(r8);
        r3.sh(r3.qam() + "://" + r3.nf());
        HashMap r9 = new HashMap();
        Set<String> r10 = r4.getQueryParameterNames();
        if (r10 != null) goto L20;
    L25:
        r3.qam(r9);
        return r3;
    L20:
        if (r10.size() <= 0) goto L25;
        Iterator<String> r11 = r10.iterator();
    L23:
        if (r11.hasNext() == false) goto L25;
        String r12 = r11.next();
        r9.put(r12, com.bytedance.adsdk.ugeno.sh.nf.qam(r4.getQueryParameter(r12), r6));
        goto L23
    }

    public static no.qam qam(JSONObject r5, JSONObject r6) {
        if (r5 != null) goto L5;
        return null;
    L5:
        no.qam r3 = new no.qam();
        String r4 = com.bytedance.adsdk.ugeno.sh.nf.qam(r5.optString("protocol"), r6);
        r3.nf(com.bytedance.adsdk.ugeno.sh.nf.qam(r5.optString("name"), r6));
        if (TextUtils.isEmpty(r4) == false) goto L8;
        r3.qam("global");
    L9:
        r3.sh(r3.qam() + "://" + r3.nf());
        r3.lej(String.valueOf(r5.hashCode()));
        JSONObject r7 = r5.optJSONObject("args");
        HashMap r8 = new HashMap();
        if (r7 == null) goto L15;
        Iterator<String> r9 = r7.keys();
    L13:
        if (r9.hasNext() == false) goto L15;
        String r10 = r9.next();
        r8.put(r10, com.bytedance.adsdk.ugeno.sh.nf.qam(r7.opt(r10), r6));
    L15:
        r3.qam(r8);
        return r3;
    L8:
        r3.qam(r4);
        goto L9
    }
}
