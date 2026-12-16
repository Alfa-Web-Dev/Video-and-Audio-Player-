package com.mbridge.msdk.videocommon.entity;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f58414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f58415b;

    public a(String r3, String r4) {
        this.f58414a = r3;
        this.f58415b = r4;
    }

    public static a a(JSONObject r3) {
        if (r3 != null) goto L9;
    L8:
        return null;
    L9:
        return new a(r3.optString("appId"), r3.optString(HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID));
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }
}
