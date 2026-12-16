package com.google.firebase.database.util;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class GAuthToken {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f43731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f43732b;

    public GAuthToken(String r3, Map r4) {
        this.f43731a = r3;
        this.f43732b = r4;
    }

    public static GAuthToken c(String r3) {
        if (r3.startsWith("gauth|") == true) goto L12;
        return null;
    L12:
        Map r4 = JsonMapper.a(r3.substring(6));     // Catch: IOException -> L9
        return new GAuthToken((String) r4.get(BidResponsed.KEY_TOKEN), (Map) r4.get("auth"));
    L9:
        e = move-exception;
        throw new RuntimeException("Failed to parse gauth token", e);
    }

    public Map a() {
        return this.f43732b;
    }

    public String b() {
        return this.f43731a;
    }
}
