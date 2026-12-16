package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.q0;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class n extends a<com.mbridge.msdk.foundation.entity.n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f53546a = "com.mbridge.msdk.foundation.db.n";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static n f53547b;

    static {
    }

    private n(f r3) {
        super(r3);
    }

    public static n a(f r3) {
        if (f53547b != null) goto L16;
        monitor-enter(n.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f53547b != null) goto L11;
        f53547b = new n(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(n.class);     // Catch: Throwable -> L9
    L16:
        return f53547b;
    }

    public synchronized int d() {
        monitor-enter(this);
        int r3 = 0;
        Cursor r4 = null;
        r4 = getReadableDatabase().rawQuery("select count(*) from reward_report", null);     // Catch: Throwable -> L10 Exception -> L12
        if (r4 != null) goto L7;
    L14:
        if (r4 != null) goto L31;
    L22:
        monitor-exit(this);
        return r3;
    L31:
        r4.close();     // Catch: Throwable -> L20 Exception -> L29
        goto L22
    L7:
        if (r4.moveToFirst() == false) goto L14;
        r3 = r4.getInt(0);     // Catch: Throwable -> L10 Exception -> L12
    L12:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L10
        if (r4 == null) goto L22;
    L10:
        th = move-exception;
        if (r4 != null) goto L36;
    L26:
        throw th;     // Catch: Throwable -> L20
    L36:
        r4.close();     // Catch: Throwable -> L20 Exception -> L30
    L20:
        th = move-exception;
        throw th;
    }

    public synchronized List<com.mbridge.msdk.foundation.entity.n> a(String r25) {
        monitor-enter(this);
    L93:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(r25) == false) goto L135;
        List<com.mbridge.msdk.foundation.entity.n> r21 = null;
    L112:
        monitor-exit(this);
        return r21;
    L135:
        Cursor r10 = getReadableDatabase().query("reward_report", null, "key=?", new String[]{r25}, null, null, null);     // Catch: Throwable -> L100 Exception -> L102
        if (r10 != null) goto L119;
    L97:
        r21 = null;
        if (r10 == null) goto L112;
        r10 = r10;
    L128:
        r10.close();     // Catch: Throwable -> L93 Exception -> L117
        goto L112
    L119:
    L88:
        e = e;
        r21 = null;
    L104:
        e.printStackTrace();     // Catch: Throwable -> L19
        q0.b(f53546a, e.getMessage());     // Catch: Throwable -> L19
        if (r10 == null) goto L112;
    L19:
        th = th;
        Cursor r9 = r10;
    L108:
        if (r9 != null) goto L131;
    L110:
        throw th;     // Catch: Throwable -> L93
    L131:
        r9.close();     // Catch: Throwable -> L93 Exception -> L116
    L84:
        th = th;
        Cursor r4 = r10;
    L65:
        r9 = r4;
        goto L108
    L9:
        if (r10.getCount() <= 0) goto L97;
        ArrayList r11 = new ArrayList();     // Catch: Throwable -> L84 Exception -> L88
    L12:
        if (r10.moveToNext() == false) goto L90;
        String r3 = r10.getString(r10.getColumnIndex("key"));     // Catch: Throwable -> L84 Exception -> L88
        int r14 = r10.getInt(r10.getColumnIndex("networkType"));     // Catch: Throwable -> L84 Exception -> L88
        String r20 = r10.getString(r10.getColumnIndex("network_str"));     // Catch: Throwable -> L84 Exception -> L88
        r10.getInt(r10.getColumnIndex("isCompleteView"));     // Catch: Throwable -> L84 Exception -> L88
        r10.getInt(r10.getColumnIndex("watchedMillis"));     // Catch: Throwable -> L84 Exception -> L88
        int r15 = r10.getInt(r10.getColumnIndex(HandleInvocationsFromAdViewer.KEY_VIDEO_LENGTH));     // Catch: Throwable -> L84 Exception -> L88
        String r16 = r10.getString(r10.getColumnIndex("offerUrl"));     // Catch: Throwable -> L84 Exception -> L88
        String r6 = r10.getString(r10.getColumnIndex("reason"));     // Catch: Throwable -> L84 Exception -> L88
        int r17 = r10.getInt(r10.getColumnIndex("result"));     // Catch: Throwable -> L84 Exception -> L88
        String r18 = r10.getString(r10.getColumnIndex(TypedValues.TransitionType.S_DURATION));     // Catch: Throwable -> L84 Exception -> L88
        int r19 = r10.getInt(r10.getColumnIndex("videoSize"));     // Catch: Throwable -> L84 Exception -> L88
        String r5 = r10.getString(r10.getColumnIndex("campaignId"));     // Catch: Throwable -> L84 Exception -> L88
        String r8 = r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_URL));     // Catch: Throwable -> L84 Exception -> L88
        String r12 = r10.getString(r10.getColumnIndex("unitId"));     // Catch: Throwable -> L84 Exception -> L88
        String r13 = r10.getString(r10.getColumnIndex("rid"));     // Catch: Throwable -> L84 Exception -> L88
        String r7 = r10.getString(r10.getColumnIndex("rid_n"));     // Catch: Throwable -> L84 Exception -> L88
        String r22 = r10.getString(r10.getColumnIndex("ad_type"));     // Catch: Throwable -> L84 Exception -> L88
        String r23 = r10.getString(r10.getColumnIndex("resource_type"));     // Catch: Throwable -> L84 Exception -> L88
        String r24 = r10.getString(r10.getColumnIndex("device_id"));     // Catch: Throwable -> L84 Exception -> L88
        r21 = null;
        String r26 = r10.getString(r10.getColumnIndex("creative"));     // Catch: Throwable -> L84 Exception -> L86
        int r27 = r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T));     // Catch: Throwable -> L84 Exception -> L86
        if (r25.equals("2000021") == false) goto L24;
        com.mbridge.msdk.foundation.entity.n r28 = new com.mbridge.msdk.foundation.entity.n(r3, r14, r16, r6, r20);     // Catch: Throwable -> L19 Exception -> L21
        r28.b(r5);     // Catch: Throwable -> L19 Exception -> L21
        r28.v(r8);     // Catch: Throwable -> L19 Exception -> L21
        r28.n(r13);     // Catch: Throwable -> L19 Exception -> L21
        r28.o(r7);     // Catch: Throwable -> L19 Exception -> L21
        r28.u(r12);     // Catch: Throwable -> L19 Exception -> L21
    L18:
        r4 = r10;
        ArrayList r110 = r11;
    L79:
        if (r28 != null) goto L139;
        ArrayList r29 = r110;
    L82:
        int r30 = r4.getInt(r4.getColumnIndex("id"));     // Catch: Throwable -> L64 Exception -> L66
        getWritableDatabase().delete("reward_report", "id = ?", new String[]{r30 + ""});     // Catch: Throwable -> L64 Exception -> L66
        r11 = r29;
        r10 = r4;
        goto L12
    L139:
        r29 = r110;
        r29.add(r28);     // Catch: Throwable -> L64 Exception -> L66
    L66:
        e = e;
    L67:
        r10 = r4;
    L64:
        th = th;
    L21:
        e = e;
        goto L104
    L24:
        if (r25.equals("2000022") == false) goto L30;
        com.mbridge.msdk.foundation.entity.n r111 = new com.mbridge.msdk.foundation.entity.n(r3, r14, r15, r16, r17, r18, r19, r20);     // Catch: Throwable -> L19 Exception -> L21
        r111.b(r5);     // Catch: Throwable -> L19 Exception -> L21
        r111.v(r8);     // Catch: Throwable -> L19 Exception -> L21
        r111.n(r13);     // Catch: Throwable -> L19 Exception -> L21
        r111.u(r12);     // Catch: Throwable -> L19 Exception -> L21
        r111.m(r6);     // Catch: Throwable -> L19 Exception -> L21
        r111.o(r7);     // Catch: Throwable -> L19 Exception -> L21
        r111.a(r22);     // Catch: Throwable -> L19 Exception -> L21
    L27:
        r4 = r10;
        r110 = r11;
        r28 = r111;
        goto L79
    L30:
        if (r25.equals("2000025") == false) goto L34;
        r111 = new com.mbridge.msdk.foundation.entity.n(r3, r14, r15, r16, r17, r18, r19, r20);     // Catch: Throwable -> L19 Exception -> L21
        goto L27
    L34:
        if (r25.equals("2000024") == false) goto L38;
        r28 = new com.mbridge.msdk.foundation.entity.n(r3, r14, r16, r6, r20);     // Catch: Throwable -> L19 Exception -> L21
        goto L18
    L38:
        if ("2000039".equals(r25) == false) goto L41;
        r28 = new com.mbridge.msdk.foundation.entity.n(r10.getString(r10.getColumnIndex("h5_click_data")));     // Catch: Throwable -> L19 Exception -> L21
        goto L18
    L41:
        if ("2000043".equals(r25) == true) goto L137;
        r110 = r11;
        Cursor r112 = r10;
    L70:
        e = e;
        r4 = r112;
    L68:
        th = th;
        r4 = r112;
        goto L65
    L60:
        if ("2000045".equals(r25) == false) goto L72;
        com.mbridge.msdk.foundation.entity.n r31 = new com.mbridge.msdk.foundation.entity.n();     // Catch: Throwable -> L68 Exception -> L70
        r31.j(r25);     // Catch: Throwable -> L68 Exception -> L70
        r31.c(r14);     // Catch: Throwable -> L68 Exception -> L70
        r31.d(r17);     // Catch: Throwable -> L68 Exception -> L70
        r31.b(r5);     // Catch: Throwable -> L68 Exception -> L70
        r4 = r112;
        r31.t(r4.getString(r4.getColumnIndex("template_url")));     // Catch: Throwable -> L64 Exception -> L66
        r31.m(r6);     // Catch: Throwable -> L64 Exception -> L66
        r31.n(r13);     // Catch: Throwable -> L64 Exception -> L66
        r31.o(r7);     // Catch: Throwable -> L64 Exception -> L66
        r31.u(r12);     // Catch: Throwable -> L64 Exception -> L66
        r28 = r31;
        goto L79
    L72:
        r4 = r112;
        if ("2000044".equals(r25) == false) goto L76;
        r28 = new com.mbridge.msdk.foundation.entity.n();     // Catch: Throwable -> L64 Exception -> L66
        r28.j(r25);     // Catch: Throwable -> L64 Exception -> L66
        r28.c(r14);     // Catch: Throwable -> L64 Exception -> L66
        r28.b(r5);     // Catch: Throwable -> L64 Exception -> L66
        r28.i(r4.getString(r4.getColumnIndex(CampaignEx.JSON_KEY_IMAGE_URL)));     // Catch: Throwable -> L64 Exception -> L66
        r28.m(r6);     // Catch: Throwable -> L64 Exception -> L66
        r28.n(r13);     // Catch: Throwable -> L64 Exception -> L66
        r28.o(r7);     // Catch: Throwable -> L64 Exception -> L66
        r28.u(r12);     // Catch: Throwable -> L64 Exception -> L66
        goto L79
    L76:
        if ("2000054".equals(r25) == false) goto L78;
        com.mbridge.msdk.foundation.entity.n r32 = new com.mbridge.msdk.foundation.entity.n();     // Catch: Throwable -> L64 Exception -> L66
        r32.j(r25);     // Catch: Throwable -> L64 Exception -> L66
        r32.p(r23);     // Catch: Throwable -> L64 Exception -> L66
        r32.u(r12);     // Catch: Throwable -> L64 Exception -> L66
        r32.d(r24);     // Catch: Throwable -> L64 Exception -> L66
        r32.a(r22);     // Catch: Throwable -> L64 Exception -> L66
        r32.b(r5);     // Catch: Throwable -> L64 Exception -> L66
        r32.n(r13);     // Catch: Throwable -> L64 Exception -> L66
        r32.o(r7);     // Catch: Throwable -> L64 Exception -> L66
        r32.d(r17);     // Catch: Throwable -> L64 Exception -> L66
        r32.m(r6);     // Catch: Throwable -> L64 Exception -> L66
        r32.c(r14);     // Catch: Throwable -> L64 Exception -> L66
        r32.c(r26);     // Catch: Throwable -> L64 Exception -> L66
        r32.a(r27);     // Catch: Throwable -> L64 Exception -> L66
        r28 = r32;
        goto L79
    L78:
        r28 = null;
        goto L79
    L137:
        r110 = r11;
        Cursor r113 = r10;
        com.mbridge.msdk.foundation.entity.n r33 = new com.mbridge.msdk.foundation.entity.n(r25, r17, r18, r10.getString(r10.getColumnIndex(CampaignEx.ENDCARD_URL)), r5, r12, r6, r10.getString(r10.getColumnIndex("type")));     // Catch: Throwable -> L48 Exception -> L50
        r33.n(r13);     // Catch: Throwable -> L48 Exception -> L50
        r33.o(r7);     // Catch: Throwable -> L48 Exception -> L50
        if (TextUtils.isEmpty(r5) == true) goto L52;
        r33.b(r5);     // Catch: Throwable -> L48 Exception -> L50
    L52:
        r33.a(r27);     // Catch: Throwable -> L48 Exception -> L50
        r33.a(r22);     // Catch: Throwable -> L48 Exception -> L50
        r33.p(r23);     // Catch: Throwable -> L48 Exception -> L50
        r33.d(r24);     // Catch: Throwable -> L48 Exception -> L50
        r33.c(r26);     // Catch: Throwable -> L48 Exception -> L50
        r28 = r33;
        r4 = r113;
        goto L79
    L50:
        e = e;
        r10 = r113;
    L48:
        th = th;
    L49:
        r9 = r113;
        goto L108
    L56:
        e = e;
    L54:
        th = th;
        r113 = r10;
        goto L49
    L86:
        e = e;
        goto L104
    L90:
        ArrayList r34 = r11;
        r10.close();     // Catch: Throwable -> L93 Exception -> L118
    L95:
        monitor-exit(this);
        return r34;
    L102:
        e = e;
        r21 = null;
        r10 = null;
    L100:
        th = th;
        r9 = null;
        goto L108
    }

    public synchronized long a(com.mbridge.msdk.foundation.entity.n r5) {
        monitor-enter(this);
        if (r5 != null) goto L59;
    L55:
        monitor-exit(this);
        return -1;
    L59:
        ContentValues r3 = new ContentValues();     // Catch: Throwable -> L7 Exception -> L9
        r3.put("key", r5.n());     // Catch: Throwable -> L7 Exception -> L9
        r3.put("networkType", Integer.valueOf(r5.q()));     // Catch: Throwable -> L7 Exception -> L9
        r3.put("network_str", r5.r());     // Catch: Throwable -> L7 Exception -> L9
        r3.put("isCompleteView", Integer.valueOf(r5.m()));     // Catch: Throwable -> L7 Exception -> L9
        r3.put("watchedMillis", Integer.valueOf(r5.F()));     // Catch: Throwable -> L7 Exception -> L9
        r3.put(HandleInvocationsFromAdViewer.KEY_VIDEO_LENGTH, Integer.valueOf(r5.C()));     // Catch: Throwable -> L7 Exception -> L9
        if (TextUtils.isEmpty(r5.s()) == true) goto L12;
        r3.put("offerUrl", r5.s());     // Catch: Throwable -> L7 Exception -> L9
    L12:
        if (TextUtils.isEmpty(r5.t()) == true) goto L14;
        r3.put("reason", URLEncoder.encode(r5.t(), "utf-8"));     // Catch: Throwable -> L7 Exception -> L9
    L14:
        r3.put("result", Integer.valueOf(r5.x()));     // Catch: Throwable -> L7 Exception -> L9
        r3.put(TypedValues.TransitionType.S_DURATION, r5.g());     // Catch: Throwable -> L7 Exception -> L9
        r3.put("videoSize", Long.valueOf(r5.D()));     // Catch: Throwable -> L7 Exception -> L9
        r3.put("type", r5.h());     // Catch: Throwable -> L7 Exception -> L9
        String r4 = r5.i();     // Catch: Throwable -> L7 Exception -> L9
        if (TextUtils.isEmpty(r4) == true) goto L17;
        r3.put(CampaignEx.ENDCARD_URL, r4);     // Catch: Throwable -> L7 Exception -> L9
    L17:
        String r6 = r5.E();     // Catch: Throwable -> L7 Exception -> L9
        if (TextUtils.isEmpty(r6) == true) goto L20;
        r3.put(CampaignEx.JSON_KEY_VIDEO_URL, r6);     // Catch: Throwable -> L7 Exception -> L9
    L20:
        String r7 = r5.u();     // Catch: Throwable -> L7 Exception -> L9
        if (TextUtils.isEmpty(r7) == true) goto L23;
        r3.put("rid", r7);     // Catch: Throwable -> L7 Exception -> L9
    L23:
        String r8 = r5.v();     // Catch: Throwable -> L7 Exception -> L9
        if (TextUtils.isEmpty(r8) == true) goto L26;
        r3.put("rid_n", r8);     // Catch: Throwable -> L7 Exception -> L9
    L26:
        String r9 = r5.z();     // Catch: Throwable -> L7 Exception -> L9
        if (TextUtils.isEmpty(r9) == true) goto L29;
        r3.put("template_url", r9);     // Catch: Throwable -> L7 Exception -> L9
    L29:
        String r10 = r5.l();     // Catch: Throwable -> L7 Exception -> L9
        if (TextUtils.isEmpty(r10) == true) goto L32;
        r3.put(CampaignEx.JSON_KEY_IMAGE_URL, r10);     // Catch: Throwable -> L7 Exception -> L9
    L32:
        String r11 = r5.a();     // Catch: Throwable -> L7 Exception -> L9
        if (TextUtils.isEmpty(r11) == true) goto L35;
        r3.put("ad_type", URLEncoder.encode(r11, "utf-8"));     // Catch: Throwable -> L7 Exception -> L9
    L35:
        r3.put("unitId", r5.B());     // Catch: Throwable -> L7 Exception -> L9
        r3.put("campaignId", r5.d());     // Catch: Throwable -> L7 Exception -> L9
        if ("2000039".equals(r5.n()) == false) goto L40;
        String r12 = o.b(r5);     // Catch: Throwable -> L7 Exception -> L9
        if (a1.b(r12) == false) goto L40;
        r3.put("h5_click_data", r12);     // Catch: Throwable -> L7 Exception -> L9
    L40:
        String r13 = r5.w();     // Catch: Throwable -> L7 Exception -> L9
        if (TextUtils.isEmpty(r13) == true) goto L43;
        r3.put("resource_type", URLEncoder.encode(r13, "utf-8"));     // Catch: Throwable -> L7 Exception -> L9
    L43:
        String r14 = r5.f();     // Catch: Throwable -> L7 Exception -> L9
        if (TextUtils.isEmpty(r14) == true) goto L46;
        r3.put("device_id", URLEncoder.encode(r14, "utf-8"));     // Catch: Throwable -> L7 Exception -> L9
    L46:
        String r15 = r5.e();     // Catch: Throwable -> L7 Exception -> L9
        if (TextUtils.isEmpty(r15) == true) goto L49;
        r3.put("creative", URLEncoder.encode(r15, "utf-8"));     // Catch: Throwable -> L7 Exception -> L9
    L49:
        r3.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, Integer.valueOf(r5.b()));     // Catch: Throwable -> L7 Exception -> L9
        long r16 = getWritableDatabase().insert("reward_report", null, r3);     // Catch: Throwable -> L7 Exception -> L9
        monitor-exit(this);
        return r16;
    L9:
        e = move-exception;
        q0.b(f53546a, e.getMessage());     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }
}
