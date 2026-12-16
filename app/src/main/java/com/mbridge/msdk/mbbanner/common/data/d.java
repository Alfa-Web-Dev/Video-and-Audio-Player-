package com.mbridge.msdk.mbbanner.common.data;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.cast.MediaTrack;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbid.out.BidResponsed;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f54487a = null;

    static {
        f54487a = c.class.getSimpleName();
    }

    public d() {
    }

    public static e a(Context r6, String r7, String r8, int r9, a r10) {
        String r3 = com.mbridge.msdk.foundation.controller.c.n().b();
        String r4 = SameMD5.getMD5(com.mbridge.msdk.foundation.controller.c.n().b() + com.mbridge.msdk.foundation.controller.c.n().c());
        String r11 = v0.a(r6, r7);
        String r5 = com.mbridge.msdk.foundation.same.buffer.b.a(r7, "banner");
        String r12 = BannerUtils.getCloseIds(r7);
        e r13 = new e();
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, "app_id", r3);
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, MBridgeConstans.PROPERTIES_UNIT_ID, r7);
        if (TextUtils.isEmpty(r10.c()) == true) goto L5;
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, MBridgeConstans.PLACEMENT_ID, r10.c());
    L5:
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, MediaTrack.ROLE_SIGN, r4);
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, "only_impression", "1");
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, "ping_mode", "1");
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, e.f53929h, r11);
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, CampaignEx.JSON_KEY_AD_SOURCE_ID, "1");
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, e.f53930i, r8);
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, "ad_type", "296");
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, "offset", r9 + "");
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, e.f53928g, r5);
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, "close_id", r12);
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, com.mbridge.msdk.foundation.entity.b.JSON_KEY_UNIT_SIZE, r10.e() + "");
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, "refresh_time", r10.d() + "");
        if (TextUtils.isEmpty(r10.a()) == true) goto L9;
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, BidResponsed.KEY_TOKEN, r10.a() + "");
    L9:
        if (TextUtils.isEmpty(r10.b()) == true) goto L11;
        com.mbridge.msdk.foundation.same.net.utils.b.a(r13, CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, r10.b());
    L11:
        return r13;
    }
}
