package com.google.firebase.remoteconfig.internal.rollouts;

import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsState;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class RolloutsStateFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ConfigCacheClient f44659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ConfigCacheClient f44660b;

    RolloutsStateFactory(ConfigCacheClient r3, ConfigCacheClient r4) {
        this.f44659a = r3;
        this.f44660b = r4;
    }

    public static RolloutsStateFactory a(ConfigCacheClient r3, ConfigCacheClient r4) {
        return new RolloutsStateFactory(r3, r4);
    }

    private String c(String r3) {
        String r4 = d(this.f44659a, r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        String r5 = d(this.f44660b, r3);
        if (r5 == null) goto L8;
        return r5;
    L8:
        return "";
    }

    private static String d(ConfigCacheClient r3, String r4) {
        ConfigContainer r5 = r3.f();
        if (r5 != null) goto L8;
        return null;
    L8:
        return r5.g().getString(r4);
    L7:
        return null;
    }

    RolloutsState b(ConfigContainer r12) {
        JSONArray r3 = r12.j();
        long r4 = r12.k();
        HashSet r13 = new HashSet();
        int r5 = 0;
    L4:
        if (r5 >= r3.length()) goto L15;
        JSONObject r6 = r3.getJSONObject(r5);     // Catch: JSONException -> L8
        String r7 = r6.getString("rolloutId");     // Catch: JSONException -> L8
        JSONArray r8 = r6.getJSONArray("affectedParameterKeys");     // Catch: JSONException -> L8
        if (r8.length() <= 1) goto L10;
        Log.w("FirebaseRemoteConfig", String.format("Rollout has multiple affected parameter keys.Only the first key will be included in RolloutsState. rolloutId: %s, affectedParameterKeys: %s", new Object[]{r7, r8}));     // Catch: JSONException -> L8
    L10:
        String r9 = r8.optString(0, "");     // Catch: JSONException -> L8
        r13.add(RolloutAssignment.a().d(r7).f(r6.getString("variantId")).b(r9).c(c(r9)).e(r4).a());     // Catch: JSONException -> L8
        r5 = r5 + 1;
    L8:
        e = move-exception;
        throw new FirebaseRemoteConfigClientException("Exception parsing rollouts metadata to create RolloutsState.", e);
    L15:
        return RolloutsState.a(r13);
    }
}
