package com.bytedance.sdk.component.no.qam.wc;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.facebook.internal.NativeProtocol;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class wc implements jdl {
    private Context qam;

    public wc(Context r3) {
        this.qam = r3;
    }

    @Override // com.bytedance.sdk.component.no.qam.wc.jdl
    public void lej(sh r4) {
        com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(this.qam, "trackurl", "id=?", new String[]{r4.qam()});
    }

    @Override // com.bytedance.sdk.component.no.qam.wc.jdl
    public void nf(sh r5) {
        ContentValues r3 = new ContentValues();
        r3.put("id", r5.qam());
        r3.put("url", r5.nf());
        r3.put("replaceholder", Integer.valueOf(r5.lej() ? 1 : 0));
        r3.put("retry", Integer.valueOf(r5.sh()));
        r3.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, r5.no());
        r3.put("error_msg", r5.xi());
        r3.put("url_type", Integer.valueOf(r5.jdl()));
        r3.put("ad_id", r5.wc());
        com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(this.qam, "trackurl", r3, "id=?", new String[]{r5.qam()});
    }

    @Override // com.bytedance.sdk.component.no.qam.wc.jdl
    public List<sh> qam() {
        LinkedList r3 = new LinkedList();
        Cursor r4 = com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(this.qam, "trackurl", null, null, null, null, null, null);
        if (r4 != null) goto L27;
    L26:
        return r3;
    L27:
        if (r4.moveToNext() == false) goto L19;
        String r5 = r4.getString(r4.getColumnIndex("id"));     // Catch: Throwable -> L21
        String r6 = r4.getString(r4.getColumnIndex("url"));     // Catch: Throwable -> L21
        if (r4.getInt(r4.getColumnIndex("replaceholder")) <= 0) goto L10;
        boolean r7 = true;
    L9:
        boolean r8 = r7;
        int r9 = r4.getInt(r4.getColumnIndex("retry"));     // Catch: Throwable -> L21
        int r10 = r4.getInt(r4.getColumnIndex("url_type"));     // Catch: Throwable -> L21
        String r11 = r4.getString(r4.getColumnIndex("ad_id"));     // Catch: Throwable -> L21
        String r12 = r4.getString(r4.getColumnIndex(NativeProtocol.BRIDGE_ARG_ERROR_CODE));     // Catch: Throwable -> L21
        String r13 = r4.getString(r4.getColumnIndex("error_msg"));     // Catch: Throwable -> L21
        sh r14 = new sh(r5, r6, r8, r10, r11);     // Catch: Throwable -> L21
        r14.qam(r9);     // Catch: Throwable -> L21
        if (TextUtils.isEmpty(r12) == true) goto L15;
        r14.qam(r12);     // Catch: Throwable -> L21
    L15:
        if (TextUtils.isEmpty(r13) == true) goto L17;
        r14.nf(r13);     // Catch: Throwable -> L21
    L17:
        r3.add(r14);     // Catch: Throwable -> L21
        goto L27
    L10:
        r7 = false;
        goto L9
    L19:
        r4.close();
        return r3;
    L21:
        r4.close();     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        r4.close();
        throw th;
    }

    public static String nf() {
        return "CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0, retry INTEGER default 0)";
    }

    @Override // com.bytedance.sdk.component.no.qam.wc.jdl
    public sh qam(String r11) {
        Cursor r12 = com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(this.qam, "trackurl", null, "id=?", new String[]{r11}, null, null, null);
        if (r12 != null) goto L5;
    L26:
        if (r12 == null) goto L28;
        r12.close();
    L28:
        return null;
    L5:
        if (r12.moveToFirst() == false) goto L26;
        String r3 = r12.getString(r12.getColumnIndex("id"));     // Catch: Throwable -> L14
        String r4 = r12.getString(r12.getColumnIndex("url"));     // Catch: Throwable -> L14
        if (r12.getInt(r12.getColumnIndex("replaceholder")) <= 0) goto L10;
        boolean r5 = true;
    L9:
        boolean r6 = r5;
        int r7 = r12.getInt(r12.getColumnIndex("retry"));     // Catch: Throwable -> L14
        int r8 = r12.getInt(r12.getColumnIndex("url_type"));     // Catch: Throwable -> L14
        String r9 = r12.getString(r12.getColumnIndex("ad_id"));     // Catch: Throwable -> L14
        String r10 = r12.getString(r12.getColumnIndex(NativeProtocol.BRIDGE_ARG_ERROR_CODE));     // Catch: Throwable -> L14
        String r13 = r12.getString(r12.getColumnIndex("error_msg"));     // Catch: Throwable -> L14
        sh r14 = new sh(r3, r4, r6, r8, r9);     // Catch: Throwable -> L14
        r14.qam(r7);     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r10) == true) goto L17;
        r14.qam(r10);     // Catch: Throwable -> L14
    L17:
        if (TextUtils.isEmpty(r13) == true) goto L19;
        r14.nf(r13);     // Catch: Throwable -> L14
    L19:
        r12.close();
        return r14;
    L10:
        r5 = false;
    L14:
        th = move-exception;
        th.getMessage();     // Catch: Throwable -> L23
        r12.close();
        r12 = null;
    L23:
        th = move-exception;
        r12.close();
        throw th;
    }

    @Override // com.bytedance.sdk.component.no.qam.wc.jdl
    public void qam(sh r4) {
        ContentValues r3 = new ContentValues();
        r3.put("id", r4.qam());
        r3.put("url", r4.nf());
        r3.put("replaceholder", Integer.valueOf(r4.lej() ? 1 : 0));
        r3.put("retry", Integer.valueOf(r4.sh()));
        r3.put("url_type", Integer.valueOf(r4.jdl()));
        r3.put("ad_id", r4.wc());
        r3.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, r4.no());
        r3.put("error_msg", r4.xi());
        com.bytedance.sdk.component.no.qam.qam.qam.lej.qam(this.qam, "trackurl", r3);
    }
}
