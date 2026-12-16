package com.mbridge.msdk.videocommon.entity;

import com.facebook.internal.NativeProtocol;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f58416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f58418c;

    public b(int r3, int r4, a r5) {
        this.f58416a = r3;
        this.f58417b = r4;
        this.f58418c = r5;
    }

    public int a() {
        return this.f58416a;
    }

    public int b() {
        return this.f58417b;
    }

    public static List<b> a(JSONArray r7) {
        if (r7 != null) goto L5;
    L19:
        return null;
    L5:
        if (r7.length() <= 0) goto L19;
        ArrayList r3 = new ArrayList();
        int r4 = 0;
    L20:
        if (r4 >= r7.length()) goto L17;
        JSONObject r5 = r7.optJSONObject(r4);     // Catch: Exception -> L12
        int r6 = r5.optInt("id");     // Catch: Exception -> L12
        int r8 = r5.optInt("timeout");     // Catch: Exception -> L12
        JSONObject r9 = r5.optJSONObject(NativeProtocol.WEB_DIALOG_PARAMS);     // Catch: Exception -> L12
        if (r9 == null) goto L14;
        a r10 = a.a(r9);     // Catch: Exception -> L12
    L15:
        r3.add(new b(r6, r8, r10));     // Catch: Exception -> L12
        r4 = r4 + 1;
        goto L20
    L14:
        r10 = null;
        goto L15
    L17:
        return r3;
    L12:
        e = move-exception;
        e.printStackTrace();
        goto L19
    }
}
