package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f53500a;

    public b(f r3) {
        super(r3);
    }

    public static b a(Context r3) {
        if (f53500a != null) goto L16;
        monitor-enter(b.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f53500a != null) goto L11;
        f53500a = new b(g.a(r3));     // Catch: Throwable -> L9
    L11:
        monitor-exit(b.class);     // Catch: Throwable -> L9
    L16:
        return f53500a;
    }

    public int b(String r6, String r7) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
    L10:
        return 0;
    L6:
        if (TextUtils.isEmpty(r7) == true) goto L10;
        if (getWritableDatabase() == null) goto L10;
        ContentValues r3 = new ContentValues();     // Catch: Exception -> L13
        r3.put("is_replace", 1);     // Catch: Exception -> L13
        return getWritableDatabase().update("bid_replace_campaign", r3, "bid_unit_id = ? AND expect_bid_token = ?", new String[]{r7, r6});
    L13:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public int d() {
        SQLiteDatabase r3 = getWritableDatabase();     // Catch: Exception -> L8
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.delete("bid_replace_campaign", "is_replace = 0", null);
    L8:
        e = move-exception;
        q0.b("BidReplaceCampaignDao", e.getLocalizedMessage());
        return 0;
    }

    public void a(String r7, List<CampaignEx> r8) {
        if (TextUtils.isEmpty(r7) == true) goto L22;
        if (r8 != null) goto L7;
        return;
    L7:
        if (r8.size() > 0) goto L17;
        return;
    L17:
        String r3 = r8.get(0).getRequestId();     // Catch: Exception -> L14
        String r4 = r8.get(0).getEncryptPrice();     // Catch: Exception -> L14
        String r9 = r8.get(0).getCampaignUnitId();     // Catch: Exception -> L14
        SQLiteDatabase r5 = getWritableDatabase();     // Catch: Exception -> L14
        if (r5 == null) goto L21;
        ContentValues r6 = new ContentValues();     // Catch: Exception -> L14
        r6.put("bid_unit_id", r9);     // Catch: Exception -> L14
        r6.put("expect_bid_token", r7);     // Catch: Exception -> L14
        r6.put("expect_encrypt_price", "");     // Catch: Exception -> L14
        r6.put("real_request_id", r3);     // Catch: Exception -> L14
        r6.put("real_encrypt_price", r4);     // Catch: Exception -> L14
        r6.put("real_token_rule", 1);     // Catch: Exception -> L14
        r6.put("is_replace", 0);     // Catch: Exception -> L14
        r5.insert("bid_replace_campaign", null, r6);     // Catch: Exception -> L14
        q0.b("HBOPTIMIZE", "插入数据到对应关系表 期望 bidToken 值" + r7 + "+ 用于替换期望Offer 的RequestId " + r3);     // Catch: Exception -> L14
        return;
    L21:
        return;
    L14:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public List<com.mbridge.msdk.foundation.entity.d> a(String r9, String r10) {
        ArrayList r3 = new ArrayList();
        if (TextUtils.isEmpty(r9) == false) goto L6;
    L32:
        return r3;
    L6:
        if (TextUtils.isEmpty(r10) == true) goto L32;
        Cursor r4 = null;
        Object r5 = new Object();     // Catch: Throwable -> L20 Exception -> L22
        monitor-enter(r5);     // Catch: Throwable -> L20 Exception -> L22
        r4 = getReadableDatabase().rawQuery("SELECT * FROM bid_replace_campaign WHERE bid_unit_id = ? AND real_request_id = ?", new String[]{r9, r10});     // Catch: Throwable -> L26
        monitor-exit(r5);     // Catch: Throwable -> L26
        if (r4 != null) goto L15;
    L24:
        if (r4 == null) goto L32;
    L31:
        r4.close();
        goto L32
    L15:
        if (r4.getCount() <= 0) goto L24;
    L17:
        if (r4.moveToNext() == false) goto L24;
        com.mbridge.msdk.foundation.entity.d r11 = new com.mbridge.msdk.foundation.entity.d();     // Catch: Throwable -> L20 Exception -> L22
        String r12 = r4.getString(r4.getColumnIndex("bid_unit_id"));     // Catch: Throwable -> L20 Exception -> L22
        String r6 = r4.getString(r4.getColumnIndex("expect_bid_token"));     // Catch: Throwable -> L20 Exception -> L22
        String r7 = r4.getString(r4.getColumnIndex("expect_encrypt_price"));     // Catch: Throwable -> L20 Exception -> L22
        String r8 = r4.getString(r4.getColumnIndex("real_request_id"));     // Catch: Throwable -> L20 Exception -> L22
        String r13 = r4.getString(r4.getColumnIndex("real_encrypt_price"));     // Catch: Throwable -> L20 Exception -> L22
        int r14 = r4.getInt(r4.getColumnIndex("real_token_rule"));     // Catch: Throwable -> L20 Exception -> L22
        int r15 = r4.getInt(r4.getColumnIndex("is_replace"));     // Catch: Throwable -> L20 Exception -> L22
        r11.a(r12);     // Catch: Throwable -> L20 Exception -> L22
        r11.b(r6);     // Catch: Throwable -> L20 Exception -> L22
        r11.c(r7);     // Catch: Throwable -> L20 Exception -> L22
        r11.e(r8);     // Catch: Throwable -> L20 Exception -> L22
        r11.d(r13);     // Catch: Throwable -> L20 Exception -> L22
        r11.b(r14);     // Catch: Throwable -> L20 Exception -> L22
        r11.a(r15);     // Catch: Throwable -> L20 Exception -> L22
        r3.add(r11);     // Catch: Throwable -> L20 Exception -> L22
    L26:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20 Exception -> L22
    L22:
        e = move-exception;
        q0.b("BidReplaceCampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L20
        if (0 == 0) goto L32;
    L20:
        th = move-exception;
        if (0 == 0) goto L35;
        r4.close();
    L35:
        throw th;
    }

    public int a(String r5) {
        SQLiteDatabase r3 = getWritableDatabase();     // Catch: Exception -> L8
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.delete("bid_replace_campaign", "real_request_id = ? AND is_replace = 1", new String[]{r5});
    L8:
        e = move-exception;
        q0.b("BidReplaceCampaignDao", e.getLocalizedMessage());
        return 0;
    }

    public int a(String r5, String r6, String r7) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
    L13:
        return 0;
    L6:
        if (TextUtils.isEmpty(r6) == true) goto L13;
        if (TextUtils.isEmpty(r7) == true) goto L13;
        if (getWritableDatabase() == null) goto L13;
        ContentValues r3 = new ContentValues();     // Catch: Exception -> L16
        r3.put("expect_encrypt_price", r7);     // Catch: Exception -> L16
        return getWritableDatabase().update("bid_replace_campaign", r3, "bid_unit_id = ? AND expect_bid_token = ?", new String[]{r6, r5});
    L16:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }
}
