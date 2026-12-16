package com.bytedance.sdk.openadsdk.qz;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.mediarouter.media.MediaRouter;
import com.bytedance.sdk.component.xi.qam.wc;
import com.bytedance.sdk.openadsdk.BusMonitorDependWrapper;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    private static final long lej = 0;
    private static final String[] nf = null;
    public static final long qam = 0;
    private static Context sh;
    private final Runnable cd;
    private int dvi;
    private final ArrayList<sh> jdl;
    private final Runnable mug;
    private int nih;
    private com.bytedance.sdk.openadsdk.qz.lej.qam no;
    private long oe;
    private Boolean qgq;
    private nf wc;
    private final Runnable xi;

    static {
        qam = com.bytedance.sdk.openadsdk.qz.sh.qam.qam();
        nf = new String[]{"_id", "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", ViewHierarchyConstants.TAG_KEY, "label", CampaignEx.JSON_KEY_TIMESTAMP, "mediation", "is_init", "extra"};
        lej = System.currentTimeMillis();
    }

    private qam(nf r5) {
        this.jdl = new ArrayList();
        this.xi = new AnonymousClass1(this);
        this.nih = 0;
        this.dvi = 0;
        this.oe = -1;
        this.mug = new AnonymousClass5(this);
        this.cd = new AnonymousClass6(this);
        this.wc = new BusMonitorDependWrapper(r5);     // Catch: Throwable -> L5
        this.no = new com.bytedance.sdk.openadsdk.qz.lej.qam(r5.getContext());     // Catch: Throwable -> L5
        sh = r5.getContext();     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T8=", "efs+uAyyYNOPWPRYggWlOg==", "B+cjnBfi", 108);
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.qz.lej.qam jdl(qam r3) {
        return r3.no;
    }

    static /* synthetic */ Runnable lej(qam r3) {
        return r3.xi;
    }

    static /* synthetic */ ArrayList nf(qam r3) {
        return r3.jdl;
    }

    static /* synthetic */ Runnable no(qam r3) {
        return r3.cd;
    }

    static /* synthetic */ void qam(qam r3, List r4) {
        r3.qam(r4);
    }

    static /* synthetic */ Runnable qgq(qam r3) {
        return r3.mug;
    }

    static /* synthetic */ int sh(qam r3) {
        int r4 = r3.nih;
        r3.nih = r4 + 1;
        return r4;
    }

    static /* synthetic */ nf wc(qam r3) {
        return r3.wc;
    }

    static /* synthetic */ int xi(qam r3) {
        int r4 = r3.dvi;
        r3.dvi = r4 + 1;
        return r4;
    }

    private SQLiteDatabase lej() {
        nf r3 = this.wc;
        if (r3 == null) goto L9;
        if (r3.useNewDb() == false) goto L9;
        return com.bytedance.sdk.openadsdk.qz.qam.nf.qgq().xi();
    L9:
        return com.bytedance.sdk.openadsdk.qz.qam.qam.qam();
    }

    private boolean nf() {
        if (this.qgq != null) goto L16;
        nf r3 = this.wc;
        if (r3 != null) goto L7;
    L13:
        boolean r4 = false;
    L14:
        this.qgq = Boolean.valueOf(r4);
        goto L16
    L7:
        if (r3.getContext() == null) goto L13;
        if (this.wc.isMonitorOpen() == false) goto L13;
        if (this.wc.getHandler() == null) goto L13;
        r4 = true;
    L16:
        return this.qgq.booleanValue();
    }

    static /* synthetic */ void qam(qam r3, boolean r4) {
        r3.nf(r4);
    }

    private SQLiteDatabase sh() {
        nf r3 = this.wc;
        if (r3 == null) goto L9;
        if (r3.useNewDb() == false) goto L9;
        return com.bytedance.sdk.openadsdk.qz.qam.nf.qgq().nih();
    L9:
        return com.bytedance.sdk.openadsdk.qz.qam.qam.nf();
    }

    static /* synthetic */ boolean qam(qam r3) {
        return r3.nf();
    }

    public static qam qam(nf r3) {
        return new qam(r3);
    }

    private void nf(boolean r26) {
        SQLiteDatabase r3 = sh();     // Catch: Throwable -> L9
        if (r3 == null) goto L109;
        long r11 = System.currentTimeMillis();     // Catch: Throwable -> L9
        if (r26 == false) goto L12;
        String r4 = "timestamp < ? AND (scene = ? OR scene = ?)";
        String[] r5 = {String.valueOf(r11), "show", "click"};     // Catch: Throwable -> L9
    L8:
        String r6 = r4;
        String[] r7 = r5;
        int r8 = Math.max(10, this.wc.getOnceLogCount());     // Catch: Throwable -> L9
        if (r8 <= 100) goto L19;
        r8 = 10;
    L19:
        Cursor r9 = r3.query("monitor_table", nf, r6, r7, null, null, "_id ASC", String.valueOf(r8));     // Catch: Throwable -> L9
        if (r9 == null) goto L110;
        ArrayList r10 = new ArrayList();     // Catch: Throwable -> L9
        ArrayList r12 = new ArrayList();     // Catch: Throwable -> L9
        int r13 = r9.getColumnIndex("_id");     // Catch: Throwable -> L9
        int r14 = r9.getColumnIndex("sdk_version");     // Catch: Throwable -> L9
        int r15 = r9.getColumnIndex("scene");     // Catch: Throwable -> L9
        int r16 = r9.getColumnIndex("start_count");     // Catch: Throwable -> L9
        int r17 = r9.getColumnIndex("success_count");     // Catch: Throwable -> L9
        int r18 = r9.getColumnIndex("fail_count");     // Catch: Throwable -> L9
        int r19 = r9.getColumnIndex("rit");     // Catch: Throwable -> L9
        int r110 = r9.getColumnIndex(ViewHierarchyConstants.TAG_KEY);     // Catch: Throwable -> L9
        int r111 = r9.getColumnIndex("label");     // Catch: Throwable -> L9
        int r112 = r8;
        int r20 = r9.getColumnIndex(CampaignEx.JSON_KEY_TIMESTAMP);     // Catch: Throwable -> L9
        int r113 = r9.getColumnIndex("mediation");     // Catch: Throwable -> L9
        int r114 = r9.getColumnIndex("is_init");     // Catch: Throwable -> L9
        ArrayList r115 = r10;
        int r21 = r9.getColumnIndex("extra");     // Catch: Throwable -> L9
    L23:
        if (r9.moveToNext() == false) goto L33;
        int r22 = r21;
        com.bytedance.sdk.openadsdk.qz.nf.qam r23 = new com.bytedance.sdk.openadsdk.qz.nf.qam();     // Catch: Throwable -> L9
        if (r13 < 0) goto L36;
        long r116 = r9.getLong(r13);     // Catch: Throwable -> L9
        if (r26 == true) goto L34;
        int r24 = r110;
        int r25 = r111;
        if (r116 == this.oe) goto L31;
    L35:
        r23.qam(r116);     // Catch: Throwable -> L9
        r12.add(String.valueOf(r116));     // Catch: Throwable -> L9
    L37:
        if (r14 < 0) goto L39;
        r23.qam(r9.getString(r14));     // Catch: Throwable -> L9
    L39:
        if (r15 < 0) goto L41;
        r23.nf(r9.getString(r15));     // Catch: Throwable -> L9
    L41:
        if (r16 < 0) goto L43;
        r23.qam(r9.getInt(r16));     // Catch: Throwable -> L9
    L43:
        if (r17 < 0) goto L45;
        r23.nf(r9.getInt(r17));     // Catch: Throwable -> L9
    L45:
        if (r18 < 0) goto L47;
        r23.lej(r9.getInt(r18));     // Catch: Throwable -> L9
    L47:
        if (r19 < 0) goto L49;
        r23.lej(r9.getString(r19));     // Catch: Throwable -> L9
    L49:
        if (r24 < 0) goto L51;
        int r117 = r24;
        r23.sh(r9.getString(r117));     // Catch: Throwable -> L9
    L52:
        if (r25 < 0) goto L54;
        int r118 = r25;
        r23.jdl(r9.getString(r118));     // Catch: Throwable -> L9
    L55:
        if (r20 < 0) goto L57;
        r23.nf(r9.getLong(r20));     // Catch: Throwable -> L9
    L57:
        if (r113 < 0) goto L59;
        int r119 = r113;
        r23.wc(r9.getString(r119));     // Catch: Throwable -> L9
    L60:
        if (r114 < 0) goto L62;
        int r120 = r114;
        r23.sh(r9.getInt(r120));     // Catch: Throwable -> L9
    L63:
        if (r22 < 0) goto L66;
        int r27 = r22;
        r23.no(r9.getString(r27));     // Catch: Throwable -> L9
    L65:
        ArrayList r28 = r115;
        r28.add(r23);     // Catch: Throwable -> L9
        int r29 = r119;
        r110 = r117;
        r113 = r29;
        int r30 = r120;
        r111 = r118;
        r114 = r30;
        r21 = r27;
        r115 = r28;
        r13 = r13;
        r20 = r20;
        goto L23
    L66:
        r27 = r22;
        goto L65
    L62:
        r120 = r114;
        goto L63
    L59:
        r119 = r113;
        goto L60
    L54:
        r118 = r25;
        goto L55
    L51:
        r117 = r24;
        goto L52
    L31:
        if (r116 > 0) goto L33;
    L34:
        r24 = r110;
        r25 = r111;
        goto L35
    L36:
        r24 = r110;
        r25 = r111;
    L33:
        ArrayList r31 = r115;
        r9.close();     // Catch: Throwable -> L9
        if (r31.isEmpty() == true) goto L111;
        this.wc.onMonitorUpload(r31);     // Catch: Throwable -> L9
        SQLiteDatabase r32 = lej();     // Catch: Throwable -> L9
        if (r32 == null) goto L87;
        if (r32.isOpen() == false) goto L87;
        StringBuilder r33 = new StringBuilder();     // Catch: Throwable -> L9
        r33.append("_id IN (");     // Catch: Throwable -> L9
        int r34 = 0;
    L76:
        if (r34 >= r12.size()) goto L81;
        r33.append("?");     // Catch: Throwable -> L9
        if (r34 >= (r12.size() - 1)) goto L80;
        r33.append(",");     // Catch: Throwable -> L9
    L80:
        r34 = r34 + 1;     // Catch: Throwable -> L9
        goto L76
    L81:
        r33.append(")");     // Catch: Throwable -> L9
        r32.delete("monitor_table", r33.toString(), (String[]) r12.toArray(new String[0]));     // Catch: Throwable -> L9
        com.bytedance.sdk.openadsdk.qz.lej.qam r35 = this.no;     // Catch: Throwable -> L9
        if (r35 == null) goto L87;
        if (r26 == false) goto L85;
        r35.nf(r11);     // Catch: Throwable -> L9
        goto L87
    L85:
        r35.qam(lej);     // Catch: Throwable -> L9
    L87:
        if (r31.size() >= r112) goto L89;
        return;
    L89:
        if (r26 == false) goto L95;
        if (this.dvi <= 1000) goto L96;
        return;
    L96:
        if (r26 == false) goto L99;
        qam(false, false);     // Catch: Throwable -> L9
        return;
    L99:
        qam(false);     // Catch: Throwable -> L9
        return;
    L95:
        if (this.nih <= 1000) goto L96;
        return;
    L111:
        return;
    L110:
        return;
    L12:
        if (this.wc.getUploadIntervalTime() >= 86400000) goto L14;
        long r36 = lej;     // Catch: Throwable -> L9
    L15:
        r4 = "timestamp < ?";
        r5 = new String[]{String.valueOf(r36)};     // Catch: Throwable -> L9
        goto L8
    L14:
        r36 = qam;     // Catch: Throwable -> L9
        goto L15
    L109:
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T8=", "efs+uAyyYNOPWPRYggWlOg==", "Ses9mhGoRciH", 590);
    }

    public static Context qam() {
        Context r3 = sh;
        if (r3 == null) goto L6;
        return r3;
    L6:
        return BusMonitorDependWrapper.getReflectContext();
    }

    public void qam(final sh r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (nf() == false) goto L9;
        final wc r3 = this.wc.getHandler();
        r3.qam(new AnonymousClass2(this, r4, r3));
        r3.nf(this.xi);
        r3.qam(this.xi, 5000);
        return;
    }

    private void qam(List<sh> r26) {
        if (r26 != null) goto L5;
        return;
    L5:
        if (r26.isEmpty() == true) goto L75;
        SQLiteDatabase r6 = null;
        SQLiteDatabase r7 = lej();     // Catch: Throwable -> L55
        if (r7 != null) goto L60;
    L49:
        if (r7 == null) goto L73;
        r7.endTransaction();     // Catch: Throwable -> L52
        return;
    L73:
        return;
    L60:
        r7.beginTransaction();     // Catch: Throwable -> L25
        int r15 = 0;
    L12:
        if (r15 >= r26.size()) goto L48;
        sh r8 = r26.get(r15);     // Catch: Throwable -> L25
        if (r8 == null) goto L47;
        com.bytedance.sdk.openadsdk.qz.nf.qam r9 = r8.qam();     // Catch: Throwable -> L25
        if (r9 == null) goto L47;
        Cursor r10 = r7.query("monitor_table", nf, "sdk_version = ? AND scene = ? AND rit = ? AND tag = ? AND label = ? AND mediation = ? AND is_init = ? AND timestamp = ? AND extra = ?", new String[]{r9.nf(), r9.lej(), r9.no(), r9.qgq(), r9.xi(), r9.dvi(), String.valueOf(r9.oe()), String.valueOf(r9.nih()), r9.mug()}, null, null, null);     // Catch: Throwable -> L25
        if (r10 != null) goto L21;
    L37:
        ContentValues r11 = new ContentValues();     // Catch: Throwable -> L25
        if (r9.qam() <= 0) goto L40;
        r11.put("_id", Long.valueOf(r9.qam()));     // Catch: Throwable -> L25
    L40:
        r11.put("sdk_version", r9.nf());     // Catch: Throwable -> L25
        r11.put("scene", r9.lej());     // Catch: Throwable -> L25
        r11.put("start_count", Integer.valueOf(r9.sh()));     // Catch: Throwable -> L25
        r11.put("success_count", Integer.valueOf(r9.jdl()));     // Catch: Throwable -> L25
        r11.put("fail_count", Integer.valueOf(r9.wc()));     // Catch: Throwable -> L25
        r11.put("rit", r9.no());     // Catch: Throwable -> L25
        r11.put(ViewHierarchyConstants.TAG_KEY, r9.qgq());     // Catch: Throwable -> L25
        r11.put("label", r9.xi());     // Catch: Throwable -> L25
        r11.put(CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(r9.nih()));     // Catch: Throwable -> L25
        r11.put("mediation", r9.dvi());     // Catch: Throwable -> L25
        r11.put("is_init", Integer.valueOf(r9.oe()));     // Catch: Throwable -> L25
        r11.put("extra", r9.mug());     // Catch: Throwable -> L25
        long r12 = r7.insertWithOnConflict("monitor_table", null, r11, 5);     // Catch: Throwable -> L25
        if (r12 <= 0) goto L47;
        if (this.oe >= 0) goto L47;
        if (r9.qam() >= 0) goto L47;
        this.oe = r12;     // Catch: Throwable -> L25
        goto L47
    L21:
        if (r10.moveToNext() == false) goto L36;
        int r13 = r10.getColumnIndex("_id");     // Catch: Throwable -> L25
        if (r13 < 0) goto L27;
        r9.qam(r10.getLong(r13));     // Catch: Throwable -> L25
    L27:
        int r14 = r10.getColumnIndex("start_count");     // Catch: Throwable -> L25
        if (r14 < 0) goto L30;
        r9.qam(r10.getInt(r14) + r9.sh());     // Catch: Throwable -> L25
    L30:
        int r16 = r10.getColumnIndex("success_count");     // Catch: Throwable -> L25
        if (r16 < 0) goto L33;
        r9.nf(r10.getInt(r16) + r9.jdl());     // Catch: Throwable -> L25
    L33:
        int r17 = r10.getColumnIndex("fail_count");     // Catch: Throwable -> L25
        if (r17 < 0) goto L36;
        r9.lej(r10.getInt(r17) + r9.wc());     // Catch: Throwable -> L25
    L36:
        r10.close();     // Catch: Throwable -> L25
    L47:
        r15 = r15 + 1;     // Catch: Throwable -> L25
        goto L12
    L48:
        r7.setTransactionSuccessful();     // Catch: Throwable -> L25
    L25:
        th = th;
        r6 = r7;
    L56:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T8=", "efs+uAyyYNOPWPRYggWlOg==", "XvYoljC9f8KyT9RSnhU=", MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_UNSELECTED);
        if (r6 == null) goto L74;
        r6.endTransaction();     // Catch: Throwable -> L52
        return;
    L74:
        return;
    L55:
        th = th;
    L52:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T8=", "efs+uAyyYNOPWPRYggWlOg==", "XvYoljC9f8KyT9RSnhU=", 272);
        return;
    }

    public void qam(final boolean r6) {
        final wc r3 = this.wc.getHandler();
        nf r4 = this.wc;
        if (r4 == null) goto L15;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r4.getContext() != null) goto L8;
        return;
    L8:
        if (this.no != null) goto L11;
        return;
    L11:
        if (nf() == false) goto L19;
        r3.qam(new AnonymousClass3(this, r6, r3), Math.max(this.wc.getOnceLogInterval(), 10000));
        return;
    L19:
        return;
    }

    public void qam(final boolean r4, boolean r5) {
        final wc r3 = this.wc.getHandler();
        nf r6 = this.wc;
        if (r6 == null) goto L19;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r6.getContext() != null) goto L8;
        return;
    L8:
        if (this.no != null) goto L11;
        return;
    L11:
        if (nf() == false) goto L23;
        int r7 = Math.max(this.wc.getOnceLogInterval(), 10000);
        Runnable r8 = new AnonymousClass4(this, r4, r3);
        if (r5 == false) goto L17;
        r3.qam(r8);
        return;
    L17:
        r3.qam(r8, r7);
        return;
    L23:
        return;
    }
}
