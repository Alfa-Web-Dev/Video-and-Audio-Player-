package com.mbridge.msdk.video.bt.component;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f57262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f57263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f57264c;

    static /* synthetic */ class a {
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static c f57265a;

        static {
            f57265a = new c(null);
        }

        static /* synthetic */ c a() {
            return f57265a;
        }
    }

    /* synthetic */ c(a r3) {
        this();
    }

    public static c a() {
        return b.a();
    }

    private c() {
        this.f57262a = "handlerNativeResult";
        this.f57263b = 0;
        this.f57264c = 1;
    }

    public void a(Object r7, JSONObject r8) {
        if (r8 != null) goto L36;
    L31:
        a(this.f57264c, "params is null", r7);     // Catch: Throwable -> L17 Exception -> L19
        return;
    L36:
    L19:
        e = move-exception;
        q0.a("HandlerH5MessageManager", e.getMessage());
        a(this.f57264c, e.getMessage(), r7);
        return;
    L17:
        th = move-exception;
        q0.a("HandlerH5MessageManager", th.getMessage());
        a(this.f57264c, th.getMessage(), r7);
        return;
    L5:
        if (TextUtils.isEmpty(r8.toString()) == true) goto L31;
        String r3 = r8.optString("uniqueIdentifier");     // Catch: Throwable -> L17 Exception -> L19
        String r4 = r8.optString("name");     // Catch: Throwable -> L17 Exception -> L19
        if (TextUtils.isEmpty(r3) == false) goto L10;
    L29:
        a(this.f57264c, "module or method is null", r7);     // Catch: Throwable -> L17 Exception -> L19
        return;
    L10:
        if (TextUtils.isEmpty(r4) == true) goto L29;
        JSONArray r5 = r8.optJSONArray("parameters");     // Catch: Throwable -> L17 Exception -> L19
        JSONObject r9 = r8.optJSONObject("result");     // Catch: Throwable -> L17 Exception -> L19
        int r6 = 0;
        if (r9 != null) goto L15;
    L21:
        a(this.f57263b, "receivedMessage", r7);     // Catch: Throwable -> L17 Exception -> L19
        if (r3.equalsIgnoreCase("reporter") == false) goto L26;
        com.mbridge.msdk.mbsignalcommon.Report.a.a().a(r7, r4, r5, r6);     // Catch: Throwable -> L17 Exception -> L19
        return;
    L26:
        if (r3.equalsIgnoreCase("MediaPlayer") == false) goto L37;
        com.mbridge.msdk.video.bt.component.b.a().a(r7, r4, r5, r6);     // Catch: Throwable -> L17 Exception -> L19
        return;
    L37:
        return;
    L15:
        if (TextUtils.isEmpty(r9.toString()) == true) goto L21;
        r6 = r9.optInt("type", 0);     // Catch: Throwable -> L17 Exception -> L19
        goto L21
    }

    public void a(int r4, String r5, Object r6) {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L5 JSONException -> L7
        r3.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, r4);     // Catch: Throwable -> L5 JSONException -> L7
        r3.put(PglCryptUtils.KEY_MESSAGE, r5);     // Catch: Throwable -> L5 JSONException -> L7
        f.a().b(r6, Base64.encodeToString(r3.toString().getBytes(), 2));     // Catch: Throwable -> L5 JSONException -> L7
        return;
    L7:
        e = move-exception;
        q0.a("HandlerH5MessageManager", e.getMessage());
        return;
    L5:
        th = move-exception;
        q0.a("HandlerH5MessageManager", th.getMessage());
    }
}
