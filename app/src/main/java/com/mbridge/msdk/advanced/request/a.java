package com.mbridge.msdk.advanced.request;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.cast.MediaTrack;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.out.MBridgeIds;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    static {
    }

    public static com.mbridge.msdk.foundation.same.net.wrapper.e a(Context r5, MBridgeIds r6, f r7) {
        String r3 = com.mbridge.msdk.foundation.controller.c.n().b();
        String r4 = SameMD5.getMD5(com.mbridge.msdk.foundation.controller.c.n().b() + com.mbridge.msdk.foundation.controller.c.n().c());
        com.mbridge.msdk.foundation.same.net.wrapper.e r8 = new com.mbridge.msdk.foundation.same.net.wrapper.e();
        String r9 = com.mbridge.msdk.foundation.same.buffer.b.a(r6.getUnitId(), "h5_native");
        String r10 = v0.a(r5, r6.getUnitId());
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, "app_id", r3);
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, MBridgeConstans.PROPERTIES_UNIT_ID, r6.getUnitId());
        if (TextUtils.isEmpty(r6.getPlacementId()) == true) goto L5;
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, MBridgeConstans.PLACEMENT_ID, r6.getPlacementId());
    L5:
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, MediaTrack.ROLE_SIGN, r4);
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, "req_type", r7.d() + "");
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, "ad_num", "1");
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, "tnum", "1");
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, "only_impression", "1");
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, "ping_mode", "1");
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, com.mbridge.msdk.foundation.same.net.wrapper.e.f53928g, r9);
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, com.mbridge.msdk.foundation.same.net.wrapper.e.f53929h, r10);
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, com.mbridge.msdk.foundation.same.net.wrapper.e.f53930i, r7.e());
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, "ad_type", "298");
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, "offset", r7.c() + "");
        com.mbridge.msdk.foundation.same.net.utils.b.a(r8, com.mbridge.msdk.foundation.entity.b.JSON_KEY_UNIT_SIZE, r7.b() + "x" + r7.a());
        return r8;
    }
}
