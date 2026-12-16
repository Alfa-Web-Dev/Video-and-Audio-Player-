package com.mbridge.msdk.playercommon.exoplayer2.drm;

import android.util.Log;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
final class ClearKeyUtil {
    private static final String TAG = "ClearKeyUtil";

    private ClearKeyUtil() {
    }

    public static byte[] adjustRequestData(byte[] r3) {
        if (Util.SDK_INT < 27) goto L6;
        return r3;
    L6:
        return Util.getUtf8Bytes(base64ToBase64Url(Util.fromUtf8Bytes(r3)));
    }

    public static byte[] adjustResponseData(byte[] r5) {
        if (Util.SDK_INT < 27) goto L17;
        return r5;
    L17:
        JSONObject r3 = new JSONObject(Util.fromUtf8Bytes(r5));     // Catch: JSONException -> L10
        StringBuilder r4 = new StringBuilder("{\"keys\":[");     // Catch: JSONException -> L10
        JSONArray r6 = r3.getJSONArray("keys");     // Catch: JSONException -> L10
        int r7 = 0;
    L7:
        if (r7 >= r6.length()) goto L13;
        if (r7 == 0) goto L12;
        r4.append(",");     // Catch: JSONException -> L10
    L12:
        JSONObject r8 = r6.getJSONObject(r7);     // Catch: JSONException -> L10
        r4.append("{\"k\":\"");     // Catch: JSONException -> L10
        r4.append(base64UrlToBase64(r8.getString(CampaignEx.JSON_KEY_AD_K)));     // Catch: JSONException -> L10
        r4.append("\",\"kid\":\"");     // Catch: JSONException -> L10
        r4.append(base64UrlToBase64(r8.getString("kid")));     // Catch: JSONException -> L10
        r4.append("\",\"kty\":\"");     // Catch: JSONException -> L10
        r4.append(r8.getString("kty"));     // Catch: JSONException -> L10
        r4.append("\"}");     // Catch: JSONException -> L10
        r7 = r7 + 1;     // Catch: JSONException -> L10
        goto L7
    L13:
        r4.append("]}");     // Catch: JSONException -> L10
        return Util.getUtf8Bytes(r4.toString());
    L10:
        e = move-exception;
        Log.e(TAG, "Failed to adjust response data: " + Util.fromUtf8Bytes(r5), e);
        return r5;
    }

    private static String base64ToBase64Url(String r3) {
        return r3.replace('+', '-').replace('/', '_');
    }

    private static String base64UrlToBase64(String r3) {
        return r3.replace('-', '+').replace('_', '/');
    }
}
