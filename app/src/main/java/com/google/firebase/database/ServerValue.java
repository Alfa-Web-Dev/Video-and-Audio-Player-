package com.google.firebase.database;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ServerValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f42899a = null;

    static {
        f42899a = a(CampaignEx.JSON_KEY_TIMESTAMP);
    }

    private static Map a(String r3) {
        HashMap r4 = new HashMap();
        r4.put(".sv", r3);
        return Collections.unmodifiableMap(r4);
    }
}
