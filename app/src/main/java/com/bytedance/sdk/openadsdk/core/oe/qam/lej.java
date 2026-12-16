package com.bytedance.sdk.openadsdk.core.oe.qam;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.openadsdk.core.xp;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class lej {
    private static volatile lej nf = null;
    public static int qam = 20;
    private final Object lej;
    private final LruCache<String, qam> sh;

    static {
    }

    private lej() {
        this.lej = new Object();
        final int r3 = qam;
        this.sh = new AnonymousClass1(this, r3);
    }

    public static String lej() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS ugen_template (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , rit TEXT , update_time TEXT)").toString();
    }

    public static lej qam() {
        if (nf != null) goto L16;
        monitor-enter(lej.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (nf != null) goto L11;
        nf = new lej();     // Catch: Throwable -> L9
    L11:
        monitor-exit(lej.class);     // Catch: Throwable -> L9
    L16:
        return nf;
    }

    public static String sh() {
        return "ALTER TABLE ugen_template ADD COLUMN rit TEXT ";
    }

    List<qam> nf() {
        ArrayList r3 = new ArrayList();
        com.bytedance.sdk.openadsdk.bb.qam.qam r4 = new com.bytedance.sdk.openadsdk.bb.qam.qam(com.bytedance.sdk.openadsdk.bb.nf.qam.qam(xp.qam(), "ugen_template", null, null, null, null, null, null));
    L14:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJqxoNC0g==", "bskomzexecukSP9YgAGlOg==", "XOs5tA+wXcKNWttcmBQ=", Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE);     // Catch: Throwable -> L32
        vpf.qam("UGTmplDbHelper", "getUgenTemplate error", th);     // Catch: Throwable -> L32
        r4.close();
        return r3;
    L32:
        th = move-exception;
        r4.close();
        throw th;
    L4:
        if (r4.moveToFirst() == false) goto L27;
    L5:
        int r5 = r4.getColumnIndex("id");     // Catch: Throwable -> L14
        int r6 = r4.getColumnIndex("md5");     // Catch: Throwable -> L14
        int r7 = r4.getColumnIndex("url");     // Catch: Throwable -> L14
        int r8 = r4.getColumnIndex("data");     // Catch: Throwable -> L14
        int r9 = r4.getColumnIndex("update_time");     // Catch: Throwable -> L14
        if (r5 == (-1)) goto L26;
        if (r6 == (-1)) goto L26;
        if (r7 == (-1)) goto L26;
        if (r9 == (-1)) goto L26;
        if (r8 == (-1)) goto L26;
        int r10 = r4.getColumnIndex("rit");     // Catch: Throwable -> L14
        if (r10 == (-1)) goto L16;
        String r11 = r4.getString(r10);     // Catch: Throwable -> L14
    L17:
        String r12 = r4.getString(r5);     // Catch: Throwable -> L14
        String r13 = r4.getString(r6);     // Catch: Throwable -> L14
        String r14 = r4.getString(r7);     // Catch: Throwable -> L14
        String r15 = r4.getString(r8);     // Catch: Throwable -> L14
        Long r16 = Long.valueOf(r4.getLong(r9));     // Catch: Throwable -> L14
        qam r17 = new qam().qam(r12).nf(r13).lej(r14).sh(r15).jdl(r11).qam(r16);     // Catch: Throwable -> L14
        r3.add(r17);     // Catch: Throwable -> L14
        Object r18 = this.lej;     // Catch: Throwable -> L14
        monitor-enter(r18);     // Catch: Throwable -> L14
        this.sh.put(r12, r17);     // Catch: Throwable -> L22
        monitor-exit(r18);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;     // Catch: Throwable -> L14
    L16:
        r11 = null;
    L26:
        if (r4.moveToNext() == true) goto L5;
    L27:
        r4.close();
        return r3;
    }

    qam qam(String r12, String r13) {
        if (TextUtils.isEmpty(r12) == false) goto L5;
        return null;
    L5:
        Object r3 = this.lej;
        monitor-enter(r3);
        qam r4 = this.sh.get(r12);     // Catch: Throwable -> L55
        monitor-exit(r3);     // Catch: Throwable -> L55
        if (r4 != null) goto L11;
        com.bytedance.sdk.openadsdk.bb.qam.qam r5 = new com.bytedance.sdk.openadsdk.bb.qam.qam(com.bytedance.sdk.openadsdk.bb.nf.qam.qam(xp.qam(), "ugen_template", null, "id=? AND md5=?", new String[]{r12, r13}, null, null, null));
    L31:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJqxoNC0g==", "bskomzexecukSP9YgAGlOg==", "XOs5oCSIbMqQRtZJiQ==", 122);     // Catch: Throwable -> L52
        vpf.qam("UGTmplDbHelper", "getGgenTemplate error", th);     // Catch: Throwable -> L52
    L48:
        r5.close();
        return null;
    L52:
        th = move-exception;
        r5.close();
        throw th;
    L17:
        if (r5.moveToFirst() == false) goto L48;
    L18:
        int r14 = r5.getColumnIndex("id");     // Catch: Throwable -> L31
        int r15 = r5.getColumnIndex("md5");     // Catch: Throwable -> L31
        int r6 = r5.getColumnIndex("url");     // Catch: Throwable -> L31
        int r7 = r5.getColumnIndex("data");     // Catch: Throwable -> L31
        int r8 = r5.getColumnIndex("update_time");     // Catch: Throwable -> L31
        if (r14 == (-1)) goto L46;
        if (r15 == (-1)) goto L46;
        if (r6 == (-1)) goto L46;
        if (r8 == (-1)) goto L46;
        if (r7 == (-1)) goto L46;
        int r9 = r5.getColumnIndex("rit");     // Catch: Throwable -> L31
        String r16 = r5.getString(r14);     // Catch: Throwable -> L31
        String r17 = r5.getString(r15);     // Catch: Throwable -> L31
        String r10 = r5.getString(r6);     // Catch: Throwable -> L31
        String r11 = r5.getString(r7);     // Catch: Throwable -> L31
        if (TextUtils.isEmpty(r11) == true) goto L27;
        if (r9 == (-1)) goto L33;
        String r18 = r5.getString(r9);     // Catch: Throwable -> L31
    L34:
        qam r19 = new qam().qam(r16).nf(r17).sh(r11).lej(r10).jdl(r18).qam(Long.valueOf(r5.getLong(r8)));     // Catch: Throwable -> L31
        Object r20 = this.lej;     // Catch: Throwable -> L31
        monitor-enter(r20);     // Catch: Throwable -> L31
        this.sh.put(r16, r19);     // Catch: Throwable -> L42
        monitor-exit(r20);     // Catch: Throwable -> L42
    L39:
        if (r5.moveToNext() == true) goto L18;
        r5.close();
        return r19;
    L42:
        th = move-exception;
        throw th;     // Catch: Throwable -> L31
    L33:
        r18 = null;
        goto L34
    L27:
        r5.close();
        return null;
    L46:
        r5.close();
        return null;
    L11:
        if (TextUtils.equals(r13, r4.nf()) == true) goto L14;
        nf(r13);
        return null;
    L14:
        return r4;
    L55:
        th = move-exception;
        throw th;
    }

    private void nf(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (this.sh.size() > 0) goto L8;
        return;
    L8:
        Object r4 = this.lej;
        monitor-enter(r4);
        this.sh.remove(r3);     // Catch: Throwable -> L13
        monitor-exit(r4);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    void qam(qam r10) {
        if (r10 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r10.qam()) == false) goto L7;
        return;
    L7:
        com.bytedance.sdk.openadsdk.bb.qam.qam r3 = new com.bytedance.sdk.openadsdk.bb.qam.qam(com.bytedance.sdk.openadsdk.bb.nf.qam.qam(xp.qam(), "ugen_template", null, "id=?", new String[]{r10.qam()}, null, null, null));
        if (r3.getCount() <= 0) goto L10;
        boolean r4 = true;
    L30:
        r3.close();     // Catch: Throwable -> L14
        ContentValues r5 = new ContentValues();     // Catch: Throwable -> L14
        r5.put("id", r10.qam());     // Catch: Throwable -> L14
        r5.put("md5", r10.nf());     // Catch: Throwable -> L14
        r5.put("url", r10.lej());     // Catch: Throwable -> L14
        r5.put("data", r10.jdl());     // Catch: Throwable -> L14
        r5.put("rit", r10.wc());     // Catch: Throwable -> L14
        r5.put("update_time", r10.sh());     // Catch: Throwable -> L14
        if (r4 == false) goto L16;
        com.bytedance.sdk.openadsdk.bb.nf.qam.qam(xp.qam(), "ugen_template", r5, "id=?", new String[]{r10.qam()});     // Catch: Throwable -> L14
    L17:
        Object r6 = this.lej;     // Catch: Throwable -> L14
        monitor-enter(r6);     // Catch: Throwable -> L14
        this.sh.put(r10.qam(), r10);     // Catch: Throwable -> L22
        monitor-exit(r6);     // Catch: Throwable -> L22
        return;
    L22:
        th = move-exception;
        throw th;     // Catch: Throwable -> L14
    L16:
        com.bytedance.sdk.openadsdk.bb.nf.qam.qam(xp.qam(), "ugen_template", r5);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJqxoNC0g==", "bskomzexecukSP9YgAGlOg==", "UuA+kBGoRtW1WtNcmBSULVb+IZQXuQ==", 167);
        return;
    L10:
        r4 = false;
        goto L30
    }

    Set<qam> qam(String r12) {
        if (TextUtils.isEmpty(r12) == false) goto L6;
        return null;
    L6:
        HashSet r3 = new HashSet();
        com.bytedance.sdk.openadsdk.bb.qam.qam r4 = new com.bytedance.sdk.openadsdk.bb.qam.qam(com.bytedance.sdk.openadsdk.bb.nf.qam.qam(xp.qam(), "ugen_template", null, "rit=?", new String[]{r12}, null, null, null));
    L19:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJqxoNC0g==", "bskomzexecukSP9YgAGlOg==", "XOs5oAS5Z/OFR8dRjQWlDknhIKcKqA==", 274);     // Catch: Throwable -> L52
        vpf.qam("UGTmplDbHelper", "getUgenTemplateFormRit error", th);     // Catch: Throwable -> L52
        r4.close();
        return r3;
    L52:
        th = move-exception;
        r4.close();
        throw th;
    L8:
        if (r4.moveToFirst() == false) goto L47;
    L9:
        int r5 = r4.getColumnIndex("id");     // Catch: Throwable -> L19
        if (r5 == (-1)) goto L46;
        String r6 = r4.getString(r5);     // Catch: Throwable -> L19
        if (TextUtils.isEmpty(r6) == true) goto L46;
        Object r7 = this.lej;     // Catch: Throwable -> L19
        monitor-enter(r7);     // Catch: Throwable -> L19
        qam r8 = this.sh.get(r6);     // Catch: Throwable -> L41
        monitor-exit(r7);     // Catch: Throwable -> L41
        if (r8 == null) goto L21;
        r3.add(r8);     // Catch: Throwable -> L19
        goto L46
    L21:
        qam r9 = new qam();     // Catch: Throwable -> L19
        int r10 = r4.getColumnIndex("data");     // Catch: Throwable -> L19
        if (r10 == (-1)) goto L46;
        String r11 = r4.getString(r10);     // Catch: Throwable -> L19
        if (TextUtils.isEmpty(r11) == true) goto L46;
        r9.sh(r11);     // Catch: Throwable -> L19
        r9.qam(r6);     // Catch: Throwable -> L19
        r9.jdl(r12);     // Catch: Throwable -> L19
        int r13 = r4.getColumnIndex("md5");     // Catch: Throwable -> L19
        int r14 = r4.getColumnIndex("url");     // Catch: Throwable -> L19
        int r15 = r4.getColumnIndex("update_time");     // Catch: Throwable -> L19
        if (r13 == (-1)) goto L28;
        r9.nf(r4.getString(r13));     // Catch: Throwable -> L19
    L28:
        if (r14 == (-1)) goto L30;
        r9.lej(r4.getString(r14));     // Catch: Throwable -> L19
    L30:
        if (r15 == (-1)) goto L32;
        r9.qam(Long.valueOf(r4.getLong(r15)));     // Catch: Throwable -> L19
    L32:
        r3.add(r9);     // Catch: Throwable -> L19
        Object r16 = this.lej;     // Catch: Throwable -> L19
        monitor-enter(r16);     // Catch: Throwable -> L19
        this.sh.put(r6, r9);     // Catch: Throwable -> L37
        monitor-exit(r16);     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L41:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L46:
        if (r4.moveToNext() == true) goto L9;
    L47:
        r4.close();
        return r3;
    }

    void qam(Set<String> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.isEmpty() == true) goto L14;
        String[] r8 = (String[]) r7.toArray(new String[r7.size()]);
        if (r8.length <= 0) goto L13;
        int r3 = r8.length;
        int r4 = 0;
    L9:
        if (r4 >= r3) goto L15;
        String r5 = r8[r4];
        nf(r5);
        com.bytedance.sdk.openadsdk.bb.nf.qam.qam(xp.qam(), "ugen_template", "id=?", new String[]{r5});
        r4 = r4 + 1;
        goto L9
    L15:
        return;
    L13:
        return;
    }
}
