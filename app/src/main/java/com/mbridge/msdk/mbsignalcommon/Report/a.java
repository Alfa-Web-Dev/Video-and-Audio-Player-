package com.mbridge.msdk.mbsignalcommon.Report;

import android.content.Context;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f54854c = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f54855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f54856b;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.Report.a$a, reason: collision with other inner class name */
    private static final class C0282a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a f54857a;

        static {
            f54857a = new a();
        }

        static /* synthetic */ a a() {
            return f54857a;
        }
    }

    static {
    }

    public a() {
        this.f54855a = 0;
        this.f54856b = 1;
    }

    public static a a() {
        return C0282a.a();
    }

    public void a(Object r17, String r18, JSONArray r19, int r20) {
        if (r19 != null) goto L8;
        a(this.f54856b, "called reporter failed, params empty", r17);     // Catch: Throwable -> L6
        return;
    L8:
        int r4 = r19.length();     // Catch: Throwable -> L6
        if (r4 != 0) goto L13;
        a(this.f54856b, "called reporter failed, params empty", r17);     // Catch: Throwable -> L6
        return;
    L13:
        int r5 = 0;
        if ("reportMessageR".equalsIgnoreCase(r18) == false) goto L27;
        StringBuffer r3 = new StringBuffer();     // Catch: Throwable -> L6
    L16:
        int r6 = r4 - 1;
        if (r5 >= r6) goto L22;
        JSONObject r7 = r19.optJSONObject(r5);     // Catch: Throwable -> L6
        if (r7 == null) goto L21;
        r3.append(r7.optString("key"));     // Catch: Throwable -> L6
        r3.append("=");     // Catch: Throwable -> L6
        r3.append(r7.opt("value"));     // Catch: Throwable -> L6
        r3.append("&");     // Catch: Throwable -> L6
    L21:
        r5 = r5 + 1;     // Catch: Throwable -> L6
        goto L16
    L22:
        JSONObject r8 = r19.optJSONObject(r6);     // Catch: Throwable -> L6
        if (r8 == null) goto L25;
        r3.append(r8.optString("key"));     // Catch: Throwable -> L6
        r3.append("=");     // Catch: Throwable -> L6
        r3.append(r8.opt("value"));     // Catch: Throwable -> L6
    L25:
        a(r3.toString());     // Catch: Throwable -> L6
    L96:
        a(this.f54855a, "called reporter success", r17);     // Catch: Throwable -> L6
        return;
    L27:
        if ("reportMessageD".equalsIgnoreCase(r18) == false) goto L96;
        if (r4 <= 0) goto L33;
        JSONObject r9 = r19.optJSONObject(0);     // Catch: Throwable -> L6
        if (r9 == null) goto L33;
        String r10 = r9.getString("value");     // Catch: Throwable -> L6
    L34:
        if (r4 <= 1) goto L38;
        JSONObject r11 = r19.optJSONObject(1);     // Catch: Throwable -> L6
        if (r11 == null) goto L38;
        int r12 = r11.getInt("value");     // Catch: Throwable -> L6
    L40:
        if (r4 <= 2) goto L44;
        JSONObject r13 = r19.optJSONObject(2);     // Catch: Throwable -> L6
        if (r13 == null) goto L44;
        int r14 = r13.getInt("value");     // Catch: Throwable -> L6
    L46:
        if (r4 <= 3) goto L50;
        JSONObject r15 = r19.optJSONObject(3);     // Catch: Throwable -> L6
        if (r15 == null) goto L50;
        int r16 = r15.getInt("value");     // Catch: Throwable -> L6
    L52:
        if (r4 <= 4) goto L56;
        JSONObject r110 = r19.optJSONObject(4);     // Catch: Throwable -> L6
        if (r110 == null) goto L56;
        int r111 = r110.getInt("value");     // Catch: Throwable -> L6
    L58:
        if (r4 <= 5) goto L62;
        JSONObject r112 = r19.optJSONObject(5);     // Catch: Throwable -> L6
        if (r112 == null) goto L62;
        String r113 = r112.getString("value");     // Catch: Throwable -> L6
    L64:
        if (r4 <= 6) goto L68;
        JSONObject r114 = r19.optJSONObject(6);     // Catch: Throwable -> L6
        if (r114 == null) goto L68;
        String r115 = r114.getString("value");     // Catch: Throwable -> L6
    L70:
        if (r4 <= 7) goto L74;
        JSONObject r116 = r19.optJSONObject(7);     // Catch: Throwable -> L6
        if (r116 == null) goto L74;
        int r117 = r116.getInt("value");     // Catch: Throwable -> L6
    L76:
        if (r4 <= 8) goto L80;
        JSONObject r118 = r19.optJSONObject(8);     // Catch: Throwable -> L6
        if (r118 == null) goto L80;
        String r119 = r118.getString("value");     // Catch: Throwable -> L6
    L82:
        if (r4 <= 9) goto L87;
        JSONObject r21 = r19.optJSONObject(9);     // Catch: Throwable -> L6
        if (r21 == null) goto L87;
        int r22 = r21.getInt("value");     // Catch: Throwable -> L6
    L89:
        if (r4 <= 10) goto L94;
        JSONObject r23 = r19.optJSONObject(10);     // Catch: Throwable -> L6
        if (r23 == null) goto L94;
        String r120 = r23.getString("value");     // Catch: Throwable -> L6
    L95:
        a(r10, r12, r14, r16, r111, r113, r115, r117, r119, r22, r120);     // Catch: Throwable -> L6
    L94:
        r120 = "";
    L87:
        r22 = -1;
    L80:
        r119 = "";
    L74:
        r117 = -1;
    L68:
        r115 = "";
    L62:
        r113 = "";
    L56:
        r111 = -1;
    L50:
        r16 = -1;
    L44:
        r14 = -1;
    L38:
        r12 = -1;
    L33:
        r10 = "";
    L6:
        th = move-exception;
        q0.a(f54854c, th.getMessage());
        a(this.f54856b, "exception: " + th.getMessage(), r17);
    }

    public void a(String r3) {
        d.b().e(r3);
    }

    public void a(String r14, int r15, int r16, int r17, int r18, String r19, String r20, int r21, String r22, int r23, String r24) {
        Context r3 = c.n().d();     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        n r4 = new n(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24);     // Catch: Throwable -> L6
        com.mbridge.msdk.foundation.db.n.a(g.a(r3)).a(r4);     // Catch: Throwable -> L6
        return;
    L8:
        return;
    L6:
        th = move-exception;
        q0.a(f54854c, th.getMessage());
    }

    public void a(int r3, String r4, Object r5) {
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L4 JSONException -> L6
        r6.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, r3);     // Catch: Throwable -> L4 JSONException -> L6
        r6.put(PglCryptUtils.KEY_MESSAGE, r4);     // Catch: Throwable -> L4 JSONException -> L6
        f.a().b(r5, Base64.encodeToString(r6.toString().getBytes(), 2));     // Catch: Throwable -> L4 JSONException -> L6
        return;
    L6:
        e = move-exception;
        q0.a(f54854c, e.getMessage());
        return;
    L4:
        th = move-exception;
        q0.a(f54854c, th.getMessage());
    }
}
