package com.bytedance.sdk.openadsdk.cd.qam.qam;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.mediarouter.media.MediaRouter;
import com.bytedance.sdk.openadsdk.core.model.as;
import com.bytedance.sdk.openadsdk.core.wc.sh;
import com.bytedance.sdk.openadsdk.core.xp;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    private static volatile nf qam;
    private final WeakReference<ConcurrentHashMap<String, as>> nf;

    private nf() {
        this.nf = new WeakReference(new ConcurrentHashMap());
    }

    private int nih() {
        com.bytedance.sdk.openadsdk.bb.qam.qam r3 = null;
        com.bytedance.sdk.openadsdk.bb.qam.qam r4 = new com.bytedance.sdk.openadsdk.bb.qam.qam(sh.qam(xp.qam(), "iab_history", new String[]{"COUNT(*)"}, null, null, null, null, null));     // Catch: Throwable -> L12
    L9:
        th = th;
        r3 = r4;
    L23:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "XOs5vQqvfciSU/RSmR+0", 586);     // Catch: Throwable -> L17
        if (r3 == null) goto L16;
        r3.close();
    L16:
        return 0;
    L17:
        th = move-exception;
        if (r3 == null) goto L20;
        r3.close();
    L20:
        throw th;
    L5:
        if (r4.moveToFirst() == false) goto L11;
        int r5 = r4.getInt(0);     // Catch: Throwable -> L9
        r4.close();
        return r5;
    L11:
        r4.close();
    L12:
        th = th;
        goto L23
    }

    public static nf qam() {
        if (qam != null) goto L16;
        monitor-enter(nf.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new nf();     // Catch: Throwable -> L9
    L11:
        monitor-exit(nf.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }

    public static String qgq() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS iab_history (_id INTEGER PRIMARY KEY AUTOINCREMENT,url TEXT,main_title TEXT,material_key TEXT,time TEXT,item_index INTEGER,sdk_version TEXT)").toString();
    }

    public static String xi() {
        return "CREATE TABLE IF NOT EXISTS iab_history_material (material_key TEXT PRIMARY KEY,material TEXT,sdk_version TEXT,count INTEGER DEFAULT 0)";
    }

    public void jdl() {
        SQLiteDatabase r3 = com.bytedance.sdk.openadsdk.core.wc.nf.nf(xp.qam()).wc();
        r3.beginTransaction();
        r3.delete("iab_history", null, null);     // Catch: Throwable -> L11
        r3.delete("iab_history_material", null, null);     // Catch: Throwable -> L11
        r3.setTransactionSuccessful();     // Catch: Throwable -> L11
        if (r3.inTransaction() == false) goto L7;
        r3.endTransaction();
    L7:
        ConcurrentHashMap<String, as> r4 = this.nf.get();
        if (r4 == null) goto L18;
        r4.clear();
        return;
    L18:
        return;
    L11:
        th = move-exception;
        if (r3.inTransaction() == false) goto L15;
        r3.endTransaction();
    L15:
        throw th;
    }

    public void lej(com.bytedance.sdk.openadsdk.cd.qam.qam r3) {
        sh(r3);
    }

    public String nf(String r12) {
        Cursor r3 = null;
        if (TextUtils.isEmpty(r12) == false) goto L21;
        return null;
    L21:
        Cursor r13 = com.bytedance.sdk.openadsdk.core.wc.nf.nf(xp.qam()).wc().query("iab_history_material", new String[]{"material"}, "material_key=?", new String[]{r12}, null, null, null);     // Catch: Throwable -> L17
    L13:
        th = th;
        r3 = r13;
    L18:
        if (r3 == null) goto L20;
        r3.close();
    L20:
        throw th;
    L7:
        if (r13.moveToFirst() == false) goto L15;
        int r4 = r13.getColumnIndex("material");     // Catch: Throwable -> L13
        if (r4 == (-1)) goto L15;
        String r5 = r13.getString(r4);     // Catch: Throwable -> L13
        r13.close();
        return r5;
    L15:
        r13.close();
        return null;
    L17:
        th = th;
        goto L18
    }

    public void no() {
        SQLiteDatabase r3 = com.bytedance.sdk.openadsdk.core.wc.nf.nf(xp.qam()).wc();
        List<String> r4 = qam(r3);
        if (r4.isEmpty() == true) goto L19;
        r3.beginTransaction();
        nf(r3, r4);     // Catch: Throwable -> L11
        qam(r3, r4);     // Catch: Throwable -> L11
        r3.setTransactionSuccessful();     // Catch: Throwable -> L11
        if (r3.inTransaction() == false) goto L18;
        r3.endTransaction();
        return;
    L18:
        return;
    L11:
        th = move-exception;
        if (r3.inTransaction() == false) goto L15;
        r3.endTransaction();
    L15:
        throw th;
    }

    public void sh(com.bytedance.sdk.openadsdk.cd.qam.qam r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r3.no()) == true) goto L21;
        SQLiteDatabase r4 = com.bytedance.sdk.openadsdk.core.wc.nf.nf(xp.qam()).wc();
        r4.beginTransaction();
        qam(r4, r3);     // Catch: Throwable -> L12
        nf(r4, r3);     // Catch: Throwable -> L12
        r4.setTransactionSuccessful();     // Catch: Throwable -> L12
        if (r4.inTransaction() == false) goto L20;
        r4.endTransaction();
        return;
    L20:
        return;
    L12:
        th = move-exception;
        if (r4.inTransaction() == false) goto L16;
        r4.endTransaction();
    L16:
        throw th;
    }

    public void wc() {
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L5
        int r4 = nih();     // Catch: Throwable -> L5
        if (r4 <= 1000) goto L7;
        r3.addAll(qam(r4 - 1000));     // Catch: Throwable -> L5
    L7:
        Iterator<String> r5 = qam(System.currentTimeMillis() - 2592000000L).iterator();     // Catch: Throwable -> L5
    L9:
        if (r5.hasNext() == false) goto L14;
        String r6 = r5.next();     // Catch: Throwable -> L5
        if (r3.contains(r6) == true) goto L9;
        r3.add(r6);     // Catch: Throwable -> L5
        goto L9
    L14:
        if (r3.isEmpty() == false) goto L16;
        return;
    L16:
        if (com.bytedance.sdk.openadsdk.utils.nf.jdl() == false) goto L18;
        lej(r3);     // Catch: Throwable -> L5
    L19:
        qam(r3);     // Catch: Throwable -> L5
        return;
    L18:
        nf(r3);     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "WOYolgidZ8OjRtJcgjmpO0/hP4w=", 502);
    }

    private void lej(SQLiteDatabase r3, com.bytedance.sdk.openadsdk.cd.qam.qam r4) {
        String r5 = r4.lej();
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        String r6 = r4.no();
        r3.execSQL("UPDATE iab_history_material SET material=?, sdk_version=?, count=count+1 WHERE material_key=?", new Object[]{r5, r4.qam(), r6});
    }

    public List<com.bytedance.sdk.openadsdk.cd.qam.qam> lej() {
        ArrayList r3 = new ArrayList();
        Cursor r4 = null;
        Cursor r5 = com.bytedance.sdk.openadsdk.core.wc.nf.nf(xp.qam()).wc().query("iab_history", new String[]{"_id", "url", "main_title", "material_key", "time", "item_index"}, null, null, null, null, "time DESC");     // Catch: Throwable -> L13
        if (r5 != null) goto L8;
        if (r5 == null) goto L7;
        r5.close();
    L7:
        return r3;
    L8:
        int r6 = r5.getColumnIndexOrThrow("_id");     // Catch: Throwable -> L13
        int r7 = r5.getColumnIndexOrThrow("url");     // Catch: Throwable -> L13
        int r8 = r5.getColumnIndexOrThrow("main_title");     // Catch: Throwable -> L13
        int r9 = r5.getColumnIndexOrThrow("material_key");     // Catch: Throwable -> L13
        int r10 = r5.getColumnIndexOrThrow("time");     // Catch: Throwable -> L13
        int r11 = r5.getColumnIndexOrThrow("item_index");     // Catch: Throwable -> L13
    L10:
        if (r5.moveToNext() == false) goto L15;
        com.bytedance.sdk.openadsdk.cd.qam.qam r12 = new com.bytedance.sdk.openadsdk.cd.qam.qam();     // Catch: Throwable -> L13
        r12.qam(r5.getInt(r6));     // Catch: Throwable -> L13
        r12.jdl(r5.getString(r7));     // Catch: Throwable -> L13
        r12.sh(r5.getString(r8));     // Catch: Throwable -> L13
        r12.nf(r5.getString(r9));     // Catch: Throwable -> L13
        r12.lej(r5.getString(r10));     // Catch: Throwable -> L13
        r12.nf(r5.getInt(r11));     // Catch: Throwable -> L13
        r3.add(r12);     // Catch: Throwable -> L13
        goto L10
    L15:
        r5.close();
        return r3;
    L13:
        th = move-exception;
        if (0 == 0) goto L19;
        r4.close();
    L19:
        throw th;
    }

    public String qam(String r12) {
        if (TextUtils.isEmpty(r12) == false) goto L27;
        return null;
    L27:
        com.bytedance.sdk.openadsdk.bb.qam.qam r3 = new com.bytedance.sdk.openadsdk.bb.qam.qam(sh.qam(xp.qam(), "iab_history_material", new String[]{"material"}, "material_key=?", new String[]{r12}, null, null, null));     // Catch: Throwable -> L16
    L13:
        th = move-exception;
        Throwable r13 = th;
    L29:
        com.bytedance.sdk.openadsdk.gow.lej.qam(r13, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "XOs5uAKobNWJS9t/lTyhPF78JJQPl2ze", 97);     // Catch: Throwable -> L22
        if (r3 != null) goto L15;
    L21:
        return null;
    L15:
        r3.close();
    L22:
        th = move-exception;
        if (r3 == null) goto L33;
        r3.close();
        throw th;
    L33:
        throw th;
    L7:
        if (r3.moveToFirst() == false) goto L15;
        int r14 = r3.getColumnIndex("material");     // Catch: Throwable -> L13
        if (r14 == (-1)) goto L15;
        String r15 = r3.getString(r14);     // Catch: Throwable -> L13
        r3.close();
        return r15;
    L16:
        th = move-exception;
        r13 = th;
        r3 = null;
        goto L29
    }

    public void nf(com.bytedance.sdk.openadsdk.cd.qam.qam r15) {
        if (r15 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r15.no()) == true) goto L39;
        ContentValues r3 = new ContentValues();     // Catch: Throwable -> L22
        r3.put("url", r15.jdl());     // Catch: Throwable -> L22
        r3.put("main_title", r15.sh());     // Catch: Throwable -> L22
        r3.put("material_key", r15.no());     // Catch: Throwable -> L22
        r3.put("time", r15.wc());     // Catch: Throwable -> L22
        r3.put("item_index", Integer.valueOf(r15.nf()));     // Catch: Throwable -> L22
        r3.put("sdk_version", r15.qam());     // Catch: Throwable -> L22
        sh.qam(xp.qam(), "iab_history", r3);     // Catch: Throwable -> L22
        String r4 = r15.lej();     // Catch: Throwable -> L22
        if (TextUtils.isEmpty(r4) == true) goto L38;
        com.bytedance.sdk.openadsdk.bb.qam.qam r5 = null;
        com.bytedance.sdk.openadsdk.bb.qam.qam r6 = new com.bytedance.sdk.openadsdk.bb.qam.qam(sh.qam(xp.qam(), "iab_history_material", new String[]{"count"}, "material_key=?", new String[]{r15.no()}, null, null, null));     // Catch: Throwable -> L24
    L17:
        th = move-exception;
        Throwable r16 = th;
        r5 = r6;
    L26:
        if (r5 == null) goto L36;
        r5.close();     // Catch: Throwable -> L22
        throw r16;     // Catch: Throwable -> L22
    L36:
        throw r16;     // Catch: Throwable -> L22
    L12:
        if (r6.moveToFirst() == false) goto L19;
        int r7 = r6.getColumnIndex("count");     // Catch: Throwable -> L17
        if (r7 == (-1)) goto L19;
        int r8 = r6.getInt(r7);     // Catch: Throwable -> L17
    L20:
        r6.close();     // Catch: Throwable -> L22
        ContentValues r9 = new ContentValues();     // Catch: Throwable -> L22
        r9.put("material_key", r15.no());     // Catch: Throwable -> L22
        r9.put("material", r4);     // Catch: Throwable -> L22
        r9.put("sdk_version", r15.qam());     // Catch: Throwable -> L22
        r9.put("count", Integer.valueOf(r8 + 1));     // Catch: Throwable -> L22
        sh.nf(xp.qam(), "iab_history_material", r9);     // Catch: Throwable -> L22
        return;
    L19:
        r8 = 0;
    L24:
        th = move-exception;
        r16 = th;
        goto L26
    L38:
        return;
    L22:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "UuA+kBGoRtW1WtNcmBSIIUj6Ioca", MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED);
        return;
    }

    public void sh() {
        sh.qam(xp.qam(), "iab_history", null, null);     // Catch: Throwable -> L6
        sh.qam(xp.qam(), "iab_history_material", null, null);     // Catch: Throwable -> L6
        ConcurrentHashMap<String, as> r3 = this.nf.get();     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        r3.clear();     // Catch: Throwable -> L6
        return;
    L8:
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "WOIolBGdZcuoQ8RJgwO5", 446);
    }

    private void sh(String r5) {
        sh.qam(xp.qam(), "iab_history_material", "material_key=?", new String[]{r5});     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "X+shkBe5RMaUT8VUjR2CMXDrNA==", 765);
    }

    public void qam(com.bytedance.sdk.openadsdk.cd.qam.qam r15) {
        if (r15 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r15.no()) == true) goto L45;
        ContentValues r3 = new ContentValues();     // Catch: Throwable -> L26
        r3.put("url", r15.jdl());     // Catch: Throwable -> L26
        r3.put("main_title", r15.sh());     // Catch: Throwable -> L26
        r3.put("material_key", r15.no());     // Catch: Throwable -> L26
        r3.put("time", r15.wc());     // Catch: Throwable -> L26
        r3.put("item_index", Integer.valueOf(r15.nf()));     // Catch: Throwable -> L26
        r3.put("sdk_version", r15.qam());     // Catch: Throwable -> L26
        sh.qam(xp.qam(), "iab_history", r3);     // Catch: Throwable -> L26
        String r4 = r15.lej();     // Catch: Throwable -> L26
        if (TextUtils.isEmpty(r4) == true) goto L44;
        com.bytedance.sdk.openadsdk.bb.qam.qam r5 = null;
        com.bytedance.sdk.openadsdk.bb.qam.qam r6 = new com.bytedance.sdk.openadsdk.bb.qam.qam(sh.qam(xp.qam(), "iab_history_material", new String[]{"count"}, "material_key=?", new String[]{r15.no()}, null, null, null));     // Catch: Throwable -> L30
    L17:
        th = move-exception;
        Throwable r16 = th;
        r5 = r6;
    L32:
        if (r5 == null) goto L42;
        r5.close();     // Catch: Throwable -> L26
        throw r16;     // Catch: Throwable -> L26
    L42:
        throw r16;     // Catch: Throwable -> L26
    L12:
        if (r6.moveToFirst() == false) goto L20;
        int r7 = r6.getColumnIndex("count");     // Catch: Throwable -> L17
        if (r7 == (-1)) goto L19;
        int r8 = r6.getInt(r7);     // Catch: Throwable -> L17
        boolean r9 = true;
    L21:
        r6.close();     // Catch: Throwable -> L26
        if (r9 == false) goto L28;
        ContentValues r10 = new ContentValues();     // Catch: Throwable -> L26
        r10.put("count", Integer.valueOf(r8 + 1));     // Catch: Throwable -> L26
        sh.qam(xp.qam(), "iab_history_material", r10, "material_key=?", new String[]{r15.no()});     // Catch: Throwable -> L26
        return;
    L28:
        ContentValues r11 = new ContentValues();     // Catch: Throwable -> L26
        r11.put("material_key", r15.no());     // Catch: Throwable -> L26
        r11.put("material", r4);     // Catch: Throwable -> L26
        r11.put("sdk_version", r15.qam());     // Catch: Throwable -> L26
        r11.put("count", 0);     // Catch: Throwable -> L26
        sh.qam(xp.qam(), "iab_history_material", r11);     // Catch: Throwable -> L26
        return;
    L19:
        r9 = true;
        r8 = 0;
        goto L21
    L20:
        r8 = 0;
        r9 = false;
    L30:
        th = move-exception;
        r16 = th;
        goto L32
    L44:
        return;
    L26:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "UuA+kBGoQc6TXthPlQ==", 206);
        return;
    }

    private void lej(List<String> r11) {
        if (r11.isEmpty() == false) goto L24;
        return;
    L24:
        String[] r6 = (String[]) r11.toArray(new String[0]);     // Catch: Throwable -> L11
        com.bytedance.sdk.openadsdk.bb.qam.qam r12 = new com.bytedance.sdk.openadsdk.bb.qam.qam(sh.qam(xp.qam(), "iab_history", new String[]{"material_key"}, "_id IN (" + TextUtils.join(",", Collections.nCopies(r11.size(), "?")) + ")", r6, null, null, null));     // Catch: Throwable -> L11
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L11
        if (r12.moveToFirst() == false) goto L13;
    L8:
        r3.add(r12.getString(0));     // Catch: Throwable -> L11
        if (r12.moveToNext() == true) goto L8;
    L13:
        r12.close();     // Catch: Throwable -> L11
        Iterator r13 = r3.iterator();     // Catch: Throwable -> L11
    L14:
        if (r13.hasNext() == false) goto L34;
        String r4 = (String) r13.next();     // Catch: Throwable -> L11
        int r5 = lej(r4) - 1;     // Catch: Throwable -> L11
        if (r5 > 0) goto L18;
        sh(r4);     // Catch: Throwable -> L11
        goto L14
    L18:
        qam(r4, r5);     // Catch: Throwable -> L11
        goto L14
    L34:
        return;
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "X+shkBe5R8KXZ9ZJiQOpKVfMNL0Kr33IklP+WZ8=", 717);
    }

    private void nf(SQLiteDatabase r5, com.bytedance.sdk.openadsdk.cd.qam.qam r6) {
        String r3 = r6.lej();
        if (TextUtils.isEmpty(r3) == true) goto L10;
        String r4 = r6.no();
        ContentValues r7 = new ContentValues();
        r7.put("material_key", r4);
        r7.put("material", r3);
        r7.put("sdk_version", r6.qam());
        r7.put("count", 1);
        if (r5.insertWithOnConflict("iab_history_material", null, r7, 4) == (-1)) goto L8;
        return;
    L8:
        lej(r5, r6);
        return;
    }

    private int lej(String r13) {
        com.bytedance.sdk.openadsdk.bb.qam.qam r3 = null;
        com.bytedance.sdk.openadsdk.bb.qam.qam r4 = new com.bytedance.sdk.openadsdk.bb.qam.qam(sh.qam(xp.qam(), "iab_history_material", new String[]{"count"}, "material_key=?", new String[]{r13}, null, null, null));     // Catch: Throwable -> L12
    L9:
        th = move-exception;
        Throwable r14 = th;
        r3 = r4;
    L25:
        com.bytedance.sdk.openadsdk.gow.lej.qam(r14, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "XOs5uAKobNWJS9t+gwSuPA==", 735);     // Catch: Throwable -> L18
        if (r3 == null) goto L17;
        r3.close();
    L17:
        return 0;
    L18:
        th = move-exception;
        if (r3 == null) goto L29;
        r3.close();
        throw th;
    L29:
        throw th;
    L5:
        if (r4.moveToFirst() == false) goto L11;
        int r15 = r4.getInt(0);     // Catch: Throwable -> L9
        r4.close();
        return r15;
    L11:
        r4.close();
    L12:
        th = move-exception;
        r14 = th;
        goto L25
    }

    public List<com.bytedance.sdk.openadsdk.cd.qam.qam> nf() {
        ArrayList r3 = new ArrayList();
        com.bytedance.sdk.openadsdk.bb.qam.qam r4 = null;
        com.bytedance.sdk.openadsdk.bb.qam.qam r11 = new com.bytedance.sdk.openadsdk.bb.qam.qam(sh.qam(xp.qam(), "iab_history", null, null, null, null, null, "time DESC"));     // Catch: Throwable -> L19
    L13:
        th = th;
        r4 = r11;
    L30:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "XOs5tA+wQc6TXthPlQ==", 386);     // Catch: Throwable -> L24
        if (r4 == null) goto L23;
        r4.close();
    L23:
        return r3;
    L24:
        th = move-exception;
        if (r4 == null) goto L27;
        r4.close();
    L27:
        throw th;
    L5:
        if (r11.moveToFirst() == false) goto L17;
    L6:
        int r5 = r11.getColumnIndex("_id");     // Catch: Throwable -> L13
        int r6 = r11.getColumnIndex("url");     // Catch: Throwable -> L13
        int r7 = r11.getColumnIndex("main_title");     // Catch: Throwable -> L13
        int r8 = r11.getColumnIndex("material_key");     // Catch: Throwable -> L13
        int r9 = r11.getColumnIndex("time");     // Catch: Throwable -> L13
        int r10 = r11.getColumnIndex("item_index");     // Catch: Throwable -> L13
        if (r5 == (-1)) goto L16;
        if (r6 == (-1)) goto L16;
        if (r7 == (-1)) goto L16;
        if (r8 == (-1)) goto L16;
        if (r9 == (-1)) goto L16;
        r11.getString(r5);     // Catch: Throwable -> L13
        com.bytedance.sdk.openadsdk.cd.qam.qam r12 = new com.bytedance.sdk.openadsdk.cd.qam.qam();     // Catch: Throwable -> L13
        r12.nf(r11.getInt(r10));     // Catch: Throwable -> L13
        r12.qam(r5);     // Catch: Throwable -> L13
        r12.nf(r11.getString(r8));     // Catch: Throwable -> L13
        r12.jdl(r11.getString(r6));     // Catch: Throwable -> L13
        r12.sh(r11.getString(r7));     // Catch: Throwable -> L13
        r12.lej(r11.getString(r9));     // Catch: Throwable -> L13
        r3.add(r12);     // Catch: Throwable -> L13
    L16:
        if (r11.moveToNext() == true) goto L6;
    L17:
        r11.close();
        return r3;
    L19:
        th = th;
        goto L30
    }

    private void qam(SQLiteDatabase r4, com.bytedance.sdk.openadsdk.cd.qam.qam r5) {
        ContentValues r3 = new ContentValues();
        r3.put("url", r5.jdl());
        r3.put("main_title", r5.sh());
        r3.put("material_key", r5.no());
        r3.put("time", r5.wc());
        r3.put("item_index", Integer.valueOf(r5.nf()));
        r3.put("sdk_version", r5.qam());
        r4.insertOrThrow("iab_history", null, r3);
    }

    private int qam(SQLiteDatabase r11, String r12) {
        Cursor r3 = null;
        r3 = r11.query("iab_history_material", new String[]{"count"}, "material_key=?", new String[]{r12}, null, null, null);     // Catch: Throwable -> L8
        if (r3.moveToFirst() == false) goto L10;
        int r13 = r3.getInt(0);     // Catch: Throwable -> L8
        r3.close();
        return r13;
    L10:
        r3.close();
        return 0;
    L8:
        th = move-exception;
        if (r3 == null) goto L17;
        r3.close();
        throw th;
    L17:
        throw th;
    }

    private List<String> qam(SQLiteDatabase r6) {
        ArrayList r3 = new ArrayList();
        int r4 = nf(r6);
        if (r4 <= 1000) goto L5;
        r3.addAll(qam(r6, r4 - 1000));
    L5:
        Iterator<String> r7 = qam(r6, System.currentTimeMillis() - 2592000000L).iterator();
    L7:
        if (r7.hasNext() == false) goto L11;
        String r5 = r7.next();
        if (r3.contains(r5) == true) goto L7;
        r3.add(r5);
        goto L7
    L11:
        return r3;
    }

    private void nf(List<String> r11) {
        if (r11.isEmpty() == false) goto L25;
        return;
    L25:
        String[] r6 = (String[]) r11.toArray(new String[0]);     // Catch: Throwable -> L11
        com.bytedance.sdk.openadsdk.bb.qam.qam r12 = new com.bytedance.sdk.openadsdk.bb.qam.qam(sh.qam(xp.qam(), "iab_history", new String[]{"material_key"}, "_id IN (" + TextUtils.join(",", Collections.nCopies(r11.size(), "?")) + ")", r6, null, null, null));     // Catch: Throwable -> L11
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L11
        if (r12.moveToFirst() == false) goto L13;
    L8:
        r3.add(r12.getString(0));     // Catch: Throwable -> L11
        if (r12.moveToNext() == true) goto L8;
    L13:
        r12.close();     // Catch: Throwable -> L11
        Iterator r13 = r3.iterator();     // Catch: Throwable -> L11
    L14:
        if (r13.hasNext() == false) goto L34;
        String r4 = (String) r13.next();     // Catch: Throwable -> L11
        int r5 = lej(r4);     // Catch: Throwable -> L11
        if (r5 <= 0) goto L19;
        qam(r4, r5 - 1);     // Catch: Throwable -> L11
    L19:
        if (r5 > 0) goto L14;
        sh(r4);     // Catch: Throwable -> L11
        goto L14
    L34:
        return;
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "X+shkBe5RMaUT8VUjR2CMXPnPoEMrnDuhFk=", 682);
    }

    private List<String> qam(long r13) {
        ArrayList r3 = new ArrayList();
        com.bytedance.sdk.openadsdk.bb.qam.qam r4 = null;
        com.bytedance.sdk.openadsdk.bb.qam.qam r5 = new com.bytedance.sdk.openadsdk.bb.qam.qam(sh.qam(xp.qam(), "iab_history", new String[]{"_id"}, "time < ?", new String[]{String.valueOf(r13)}, null, null, "time ASC"));     // Catch: Throwable -> L13
    L9:
        th = move-exception;
        Throwable r14 = th;
        r4 = r5;
    L26:
        com.bytedance.sdk.openadsdk.gow.lej.qam(r14, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "XOs5sBusYNWFTv9UnwWvOkLHKYY=", 560);     // Catch: Throwable -> L19
        if (r4 == null) goto L18;
        r4.close();
    L18:
        return r3;
    L19:
        th = move-exception;
        if (r4 == null) goto L32;
        r4.close();
        throw th;
    L32:
        throw th;
    L5:
        if (r5.moveToFirst() == false) goto L11;
    L6:
        r3.add(r5.getString(0));     // Catch: Throwable -> L9
        if (r5.moveToNext() == true) goto L6;
    L11:
        r5.close();
        return r3;
    L13:
        th = move-exception;
        r14 = th;
        goto L26
    }

    private List<String> qam(int r13) {
        ArrayList r3 = new ArrayList();
        com.bytedance.sdk.openadsdk.bb.qam.qam r4 = null;
        com.bytedance.sdk.openadsdk.bb.qam.qam r5 = new com.bytedance.sdk.openadsdk.bb.qam.qam(sh.qam(xp.qam(), "iab_history", new String[]{"_id"}, null, null, null, null, "time ASC"));     // Catch: Throwable -> L15
    L11:
        th = move-exception;
        Throwable r14 = th;
        r4 = r5;
    L28:
        com.bytedance.sdk.openadsdk.gow.lej.qam(r14, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "XOs5ug+4bNSUYt5OmB6yMXLqPg==", 619);     // Catch: Throwable -> L21
        if (r4 == null) goto L20;
        r4.close();
    L20:
        return r3;
    L21:
        th = move-exception;
        if (r4 == null) goto L35;
        r4.close();
        throw th;
    L35:
        throw th;
    L5:
        if (r5.moveToFirst() == false) goto L13;
        int r6 = 0;
    L7:
        if (r6 >= r13) goto L13;
        r3.add(r5.getString(0));     // Catch: Throwable -> L11
        r6 = r6 + 1;     // Catch: Throwable -> L11
        if (r5.moveToNext() == true) goto L7;
    L13:
        r5.close();
        return r3;
    L15:
        th = move-exception;
        r14 = th;
        goto L28
    }

    private int nf(SQLiteDatabase r3) {
        Cursor r4 = null;
        r4 = r3.rawQuery("SELECT COUNT(*) FROM iab_history", null);     // Catch: Throwable -> L8
        if (r4.moveToFirst() == false) goto L10;
        int r5 = r4.getInt(0);     // Catch: Throwable -> L8
        r4.close();
        return r5;
    L10:
        r4.close();
        return 0;
    L8:
        th = move-exception;
        if (r4 == null) goto L14;
        r4.close();
    L14:
        throw th;
    }

    private void nf(SQLiteDatabase r15, List<String> r16) {
        if (r16.isEmpty() == true) goto L28;
        ArrayList r8 = new ArrayList();
        Cursor r11 = null;
        int r3 = 0;
    L32:
        if (r3 >= r16.size()) goto L19;
        int r12 = r3 + 900;     // Catch: Throwable -> L13
        List<String> r4 = r16.subList(r3, Math.min(r12, r16.size()));     // Catch: Throwable -> L13
        String[] r5 = {"material_key"};     // Catch: Throwable -> L13
        r11 = r15.query("iab_history", r5, "_id IN (" + TextUtils.join(",", Collections.nCopies(r4.size(), "?")) + ")", (String[]) r4.toArray(new String[0]), null, null, null);     // Catch: Throwable -> L13
    L9:
        if (r11 == null) goto L15;
        if (r11.moveToNext() == false) goto L15;
        r8.add(r11.getString(0));     // Catch: Throwable -> L13
    L15:
        if (r11 == null) goto L18;
        r11.close();     // Catch: Throwable -> L13
        r11 = null;
    L18:
        r3 = r12;
        goto L32
    L19:
        if (r11 == null) goto L21;
        r11.close();
    L21:
        Iterator r6 = r8.iterator();
    L23:
        if (r6.hasNext() == false) goto L45;
        String r7 = (String) r6.next();
        int r9 = qam(r15, r7) - 1;
        if (r9 > 0) goto L26;
        r15.delete("iab_history_material", "material_key=?", new String[]{r7});
        goto L23
    L26:
        ContentValues r10 = new ContentValues();
        r10.put("count", Integer.valueOf(r9));
        r15.update("iab_history_material", r10, "material_key=?", new String[]{r7});
        goto L23
    L45:
        return;
    L13:
        th = move-exception;
        if (r11 == null) goto L31;
        r11.close();
    L31:
        throw th;
    }

    private void qam(List<String> r5) {
        if (r5.isEmpty() == false) goto L11;
        return;
    L11:
        String[] r3 = (String[]) r5.toArray(new String[0]);     // Catch: Throwable -> L8
        sh.qam(xp.qam(), "iab_history", "_id IN (" + TextUtils.join(",", Collections.nCopies(r5.size(), "?")) + ")", r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "X+shkBe5Qc6TXthPlTO5AV/9", 640);
    }

    private void qam(String r4, int r5) {
        ContentValues r3 = new ContentValues();     // Catch: Throwable -> L4
        r3.put("count", Integer.valueOf(r5));     // Catch: Throwable -> L4
        sh.qam(xp.qam(), "iab_history_material", r3, "material_key=?", new String[]{r4});     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "Tv4plBe5RMaUT8VUjR2DJ07gOQ==", 754);
    }

    private List<String> qam(SQLiteDatabase r11, long r12) {
        ArrayList r3 = new ArrayList();
        Cursor r4 = null;
        r4 = r11.query("iab_history", new String[]{"_id"}, "time < ?", new String[]{String.valueOf(r12)}, null, null, "time ASC");     // Catch: Throwable -> L9
    L4:
        if (r4 == null) goto L11;
        if (r4.moveToNext() == false) goto L11;
        r3.add(r4.getString(0));     // Catch: Throwable -> L9
    L11:
        if (r4 == null) goto L13;
        r4.close();
    L13:
        return r3;
    L9:
        th = move-exception;
        if (r4 == null) goto L22;
        r4.close();
        throw th;
    L22:
        throw th;
    }

    private List<String> qam(SQLiteDatabase r12, int r13) {
        ArrayList r3 = new ArrayList();
        Cursor r4 = null;
        r4 = r12.query("iab_history", new String[]{"_id"}, null, null, null, null, "time ASC", String.valueOf(r13));     // Catch: Throwable -> L9
    L4:
        if (r4 == null) goto L11;
        if (r4.moveToNext() == false) goto L11;
        r3.add(r4.getString(0));     // Catch: Throwable -> L9
    L11:
        if (r4 == null) goto L13;
        r4.close();
    L13:
        return r3;
    L9:
        th = move-exception;
        if (r4 == null) goto L22;
        r4.close();
        throw th;
    L22:
        throw th;
    }

    private void qam(SQLiteDatabase r7, List<String> r8) {
        if (r8.isEmpty() == true) goto L9;
        int r3 = 0;
    L7:
        if (r3 >= r8.size()) goto L11;
        int r4 = r3 + 900;
        List<String> r5 = r8.subList(r3, Math.min(r4, r8.size()));
        r7.delete("iab_history", "_id IN (" + TextUtils.join(",", Collections.nCopies(r5.size(), "?")) + ")", (String[]) r5.toArray(new String[0]));
        r3 = r4;
        goto L7
    L11:
        return;
    }
}
