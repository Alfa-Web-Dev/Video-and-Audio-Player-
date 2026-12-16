package com.mbridge.msdk.tracker;

import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class y {
    public static long a(int r3, long r4, long r5) {
        if (r3 > 0) goto L4;
    L27:
        return r5;
    L4:
        if (r4 == 0) goto L27;
        if (r3 <= 10) goto L27;
        if (r3 > 20) goto L14;
        return 60000;
    L14:
        if (r3 > 30) goto L18;
        return UnityAdsConstants.Timeout.INIT_TIMEOUT_MS;
    L18:
        if (r3 > 40) goto L22;
        return 180000;
    L22:
        if (r3 > 50) goto L25;
        return 240000;
    L25:
        return 300000;
    }

    static boolean b(Object r3) {
        if (r3 != null) goto L5;
        return true;
    L5:
        return false;
    }

    static boolean a(Object r3) {
        if (r3 == null) goto L5;
        return true;
    L5:
        return false;
    }

    static boolean b(List<?> r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.isEmpty() == true) goto L10;
        return false;
    L10:
        return true;
    }

    static boolean a(List<i> r3) {
        if (b(r3) == false) goto L5;
        return false;
    L5:
        Iterator<i> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L17;
        i r5 = r4.next();
        if (b(r5) == true) goto L7;
        e r6 = r5.d();
        if (b(r6) == true) goto L7;
        if (r6.h() != 1) goto L7;
        return true;
    L17:
        return false;
    }

    static List<i> b(Cursor r19) {
        Cursor r3 = r19;
        ArrayList r4 = new ArrayList();
        int r5 = r3.getColumnIndex("name");     // Catch: Exception -> L41
        int r6 = r3.getColumnIndex("type");     // Catch: Exception -> L41
        int r7 = r3.getColumnIndex("time_stamp");     // Catch: Exception -> L41
        int r8 = r3.getColumnIndex("properties");     // Catch: Exception -> L41
        int r9 = r3.getColumnIndex(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);     // Catch: Exception -> L41
        int r10 = r3.getColumnIndex("uuid");     // Catch: Exception -> L41
        int r11 = r3.getColumnIndex(TypedValues.TransitionType.S_DURATION);     // Catch: Exception -> L41
        int r12 = r3.getColumnIndex("state");     // Catch: Exception -> L41
        int r13 = r3.getColumnIndex("report_count");     // Catch: Exception -> L41
        int r14 = r3.getColumnIndex("ignore_max_timeout");     // Catch: Exception -> L41
        int r15 = r3.getColumnIndex("ignore_max_retry_times");     // Catch: Exception -> L41
        int r16 = r3.getColumnIndex("invalid_time");     // Catch: Exception -> L41
        int r17 = r3.getColumnIndex("report_error_message");     // Catch: Exception -> L41
    L5:
        if (r3.moveToNext() == false) goto L40;
        int r18 = r5;
        e r20 = new e(r3.getString(r5));     // Catch: JSONException -> L32
        r20.b(r3.getInt(r6));     // Catch: JSONException -> L32
        int r110 = r16;
        int r111 = r17;
        r20.c(r3.getLong(r7));     // Catch: JSONException -> L30
        r20.a(new JSONObject(r3.getString(r8)));     // Catch: JSONException -> L30
        r20.a(r3.getInt(r9));     // Catch: JSONException -> L30
        r20.a(r3.getString(r10));     // Catch: JSONException -> L30
        r20.a(r3.getLong(r11));     // Catch: JSONException -> L30
        i r21 = new i(r20);     // Catch: JSONException -> L30
        r21.b(r3.getInt(r12));     // Catch: JSONException -> L30
        r21.a(r3.getInt(r13));     // Catch: JSONException -> L30
        boolean r112 = false;
        if (r3.getInt(r14) != 0) goto L13;
        boolean r22 = true;
    L14:
        r21.b(r22);     // Catch: JSONException -> L30
        if (r3.getInt(r15) != 0) goto L17;
        r112 = true;
    L17:
        r21.a(r112);     // Catch: JSONException -> L30
        int r23 = r110;
        r21.a(r3.getLong(r23));     // Catch: JSONException -> L28
        int r113 = r111;
        String r114 = r3.getString(r113);     // Catch: JSONException -> L24
        if (TextUtils.isEmpty(r114) == false) goto L26;
        r114 = "";
    L26:
        r21.a(r114);     // Catch: JSONException -> L24
        r4.add(r21);     // Catch: JSONException -> L24
    L27:
        r17 = r113;
        r16 = r23;
        r5 = r18;
    L24:
        e = e;
    L37:
        if (a.f56954a == false) goto L39;
        Log.e("TrackManager", "create: ", e);
    L39:
        r3 = r19;
    L28:
        e = e;
    L29:
        r113 = r111;
        goto L37
    L13:
        r22 = false;
    L30:
        e = e;
        r23 = r110;
    L32:
        e = e;
    L33:
        r23 = r16;
        r113 = r17;
    L34:
        e = e;
        r18 = r5;
    L40:
        return r4;
    }

    static boolean a(e r3) {
        if (a(r3) == true) goto L5;
        return false;
    L5:
        if (r3.h() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    static void a(Cursor r3) {
        if (a(r3) == true) goto L5;
        return;
    L5:
        if (r3.isClosed() == true) goto L12;
        r3.close();     // Catch: Exception -> L8
        return;
    L12:
        return;
    }
}
