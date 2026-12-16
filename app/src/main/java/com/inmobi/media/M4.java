package com.inmobi.media;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public abstract class M4 {
    public static JSONArray a(L4 r6, List r7) {
        Intrinsics.h(r6, "it");
        Intrinsics.h(r7, "skipList");
        JSONArray r3 = new JSONArray();
        List r4 = L4.f46958j;
        Intrinsics.h(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, "key");
        Intrinsics.h(r7, "skipList");
        if (r7.contains(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME) == true) goto L5;
        r3.put(r6.f46959a);
    L5:
        Intrinsics.h(BidResponsed.KEY_BID_ID, "key");
        Intrinsics.h(r7, "skipList");
        if (r7.contains(BidResponsed.KEY_BID_ID) == true) goto L8;
        r3.put(r6.f46960b);
    L8:
        Intrinsics.h("its", "key");
        Intrinsics.h(r7, "skipList");
        if (r7.contains("its") == true) goto L11;
        r3.put(r6.f46961c);
    L11:
        Intrinsics.h("vtm", "key");
        Intrinsics.h(r7, "skipList");
        if (r7.contains("vtm") == true) goto L14;
        r3.put(r6.f46962d);
    L14:
        Intrinsics.h("plid", "key");
        Intrinsics.h(r7, "skipList");
        if (r7.contains("plid") == true) goto L17;
        r3.put(r6.f46963e);
    L17:
        Intrinsics.h("catid", "key");
        Intrinsics.h(r7, "skipList");
        if (r7.contains("catid") == true) goto L20;
        r3.put(r6.f46964f);
    L20:
        Intrinsics.h("hcd", "key");
        Intrinsics.h(r7, "skipList");
        if (r7.contains("hcd") == true) goto L23;
        r3.put(r6.f46965g);
    L23:
        Intrinsics.h("hsv", "key");
        Intrinsics.h(r7, "skipList");
        if (r7.contains("hsv") == true) goto L26;
        r3.put(r6.f46966h);
    L26:
        Intrinsics.h("hcv", "key");
        Intrinsics.h(r7, "skipList");
        if (r7.contains("hcv") == true) goto L29;
        r3.put(r6.f46967i);
    L29:
        return r3;
    }
}
