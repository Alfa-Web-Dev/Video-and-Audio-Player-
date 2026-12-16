package com.bytedance.sdk.openadsdk.core.wc;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.media3.muxer.WebmConstants;
import androidx.mediarouter.media.MediaRouter;
import com.bytedance.sdk.component.utils.jgs;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.xp;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class jdl {
    private static final Object lej = null;
    private Context nf;
    private lej qam;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.wc.jdl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public class lej implements com.bytedance.sdk.component.sh.nf {
        private SQLiteDatabase nf;
        final /* synthetic */ jdl qam;

        public lej(jdl r3) {
            this.qam = r3;
            this.nf = null;
        }

        private synchronized void qam() {
            monitor-enter(this);
            Object r3 = jdl.nf();     // Catch: Throwable -> L22
            monitor-enter(r3);     // Catch: Throwable -> L22
            SQLiteDatabase r4 = this.nf;     // Catch: Throwable -> L10
            if (r4 == null) goto L13;
            if (r4.isOpen() == false) goto L13;
        L17:
            monitor-exit(r3);     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L13:
            if (jgs.qam(jdl.qam(this.qam)) == false) goto L15;
            jdl r5 = this.qam;     // Catch: Throwable -> L10
            qam r6 = new qam(r5, jdl.qam(r5), "pag_business.db");     // Catch: Throwable -> L10
        L16:
            SQLiteDatabase r7 = r6.getWritableDatabase();     // Catch: Throwable -> L10
            this.nf = r7;     // Catch: Throwable -> L10
            r7.setLockingEnabled(false);     // Catch: Throwable -> L10
            goto L17
        L15:
            jdl r8 = this.qam;     // Catch: Throwable -> L10
            r6 = new qam(r8, jdl.qam(r8), "pag_business_" + jgs.lej(jdl.qam(this.qam)) + ".db");     // Catch: Throwable -> L10
        L10:
            th = move-exception;
            throw th;     // Catch: Throwable -> L22
        L22:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyu5ZdeFWJNwlSKRBFL6KLECqGjFgVnS", "WOYolgiYS+6TZcdYgg==", 65);     // Catch: Throwable -> L28
            th.getMessage();     // Catch: Throwable -> L28
            if (nf() == false) goto L26;
            throw th;     // Catch: Throwable -> L28
        L26:
            return;
        L28:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.component.sh.nf
        public synchronized long nf(String r5, String r6, ContentValues r7) {
            monitor-enter(this);
            qam();     // Catch: Throwable -> L12 Exception -> L14
            SQLiteDatabase r3 = this.nf;     // Catch: Throwable -> L12 Exception -> L14
            if (r3 != null) goto L9;
            monitor-exit(this);
            return -1;
        L9:
            long r8 = r3.insertWithOnConflict(r5, r6, r7, 5);     // Catch: Throwable -> L12 Exception -> L14
            monitor-exit(this);
            return r8;
        L12:
            th = move-exception;
            throw th;
        L14:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyu5ZdeFWJNwlSKRBFL6KLECqGjFgVnS", "UuA+kBGoRtWyT8dRjRKl", 160);     // Catch: Throwable -> L12
            e.getMessage();     // Catch: Throwable -> L12
            return -1;
        }

        @Override // com.bytedance.sdk.component.sh.nf
        public SQLiteDatabase wc() {
            qam();
            return this.nf;
        }

        private synchronized boolean nf() {
            monitor-enter(this);
            SQLiteDatabase r3 = this.nf;     // Catch: Throwable -> L10
            if (r3 == null) goto L12;
            if (r3.inTransaction() == false) goto L12;
            monitor-exit(this);
            return true;
        L12:
            monitor-exit(this);
            return false;
        L10:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.component.sh.nf
        public synchronized Cursor qam(String r9, String[] r10, String r11, String[] r12, String r13, String r14, String r15) {
            monitor-enter(this);
            qam();     // Catch: Throwable -> L5
            Cursor r16 = this.nf.query(r9, r10, r11, r12, r13, r14, r15);     // Catch: Throwable -> L5
        L10:
            monitor-exit(this);
            return r16;
        L5:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyu5ZdeFWJNwlSKRBFL6KLECqGjFgVnS", "Svsohxo=", 106);     // Catch: Throwable -> L13
            th.getMessage();     // Catch: Throwable -> L13
            nf r17 = new nf(this.qam, null);     // Catch: Throwable -> L13
            if (nf() == true) goto L12;
            r16 = r17;
            goto L10
        L12:
            throw th;     // Catch: Throwable -> L13
        L13:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.component.sh.nf
        public synchronized int qam(String r3, ContentValues r4, String r5, String[] r6) {
            monitor-enter(this);
            qam();     // Catch: Throwable -> L5 Exception -> L7
            int r7 = this.nf.update(r3, r4, r5, r6);     // Catch: Throwable -> L5 Exception -> L7
        L11:
            monitor-exit(this);
            return r7;
        L7:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyu5ZdeFWJNwlSKRBFL6KLECqGjFgVnS", "Tv4plBe5", Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);     // Catch: Throwable -> L5
            e.getMessage();     // Catch: Throwable -> L5
            if (nf() == true) goto L13;
            r7 = 0;
            goto L11
        L13:
            throw e;     // Catch: Throwable -> L5
        L5:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.component.sh.nf
        public synchronized long qam(String r3, String r4, ContentValues r5) {
            monitor-enter(this);
            qam();     // Catch: Throwable -> L5 Exception -> L7
            long r6 = this.nf.replace(r3, r4, r5);     // Catch: Throwable -> L5 Exception -> L7
        L11:
            monitor-exit(this);
            return r6;
        L7:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyu5ZdeFWJNwlSKRBFL6KLECqGjFgVnS", "UuA+kBGo", 141);     // Catch: Throwable -> L5
            e.getMessage();     // Catch: Throwable -> L5
            if (nf() == true) goto L13;
            r6 = -1;
            goto L11
        L13:
            throw e;     // Catch: Throwable -> L5
        L5:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.component.sh.nf
        public synchronized int qam(String r3, String r4, String[] r5) {
            monitor-enter(this);
            qam();     // Catch: Throwable -> L5 Exception -> L7
            int r6 = this.nf.delete(r3, r4, r5);     // Catch: Throwable -> L5 Exception -> L7
        L11:
            monitor-exit(this);
            return r6;
        L7:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyu5ZdeFWJNwlSKRBFL6KLECqGjFgVnS", "X+shkBe5", TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173);     // Catch: Throwable -> L5
            e.getMessage();     // Catch: Throwable -> L5
            if (nf() == true) goto L13;
            r6 = 0;
            goto L11
        L13:
            throw e;     // Catch: Throwable -> L5
        L5:
            th = move-exception;
            throw th;
        }
    }

    private class nf extends AbstractCursor {
        final /* synthetic */ jdl qam;

        private nf(jdl r3) {
            this.qam = r3;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int r3) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int r3) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int r3) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int r3) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int r3) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int r3) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int r3) {
            return true;
        }

        /* synthetic */ nf(jdl r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    private class qam extends SQLiteOpenHelper {
        final /* synthetic */ jdl nf;
        final Context qam;

        public qam(jdl r3, Context r4, String r5) {
            this.nf = r3;
            super(r4, r5, null, 2);
            this.qam = r4;
        }

        private ArrayList<String> nf(SQLiteDatabase r7) {
            ArrayList<String> r3 = new ArrayList();
            Cursor r4 = null;
            r4 = r7.rawQuery("select name from sqlite_master where type='table' order by name", null);     // Catch: Throwable -> L13 Exception -> L15
            if (r4 != null) goto L6;
        L17:
            if (r4 == null) goto L23;
            r4.close();
            return r3;
        L23:
            return r3;
        L6:
            if (r4.moveToNext() == false) goto L17;
            String r8 = r4.getString(0);     // Catch: Throwable -> L13 Exception -> L15
            if (r8.equals("android_metadata") == true) goto L6;
            if (r8.equals("sqlite_sequence") == true) goto L6;
            r3.add(r8);     // Catch: Throwable -> L13 Exception -> L15
        L15:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyu5ZdeFWJN5jQWhKlr9KL0GsHnCkg==", "V+c+gSeeXcaCRtJO", 301);     // Catch: Throwable -> L13
            if (r4 == null) goto L23;
            r4.close();
        L13:
            th = move-exception;
            if (r4 == null) goto L26;
            r4.close();
        L26:
            throw th;
        }

        private void qam(SQLiteDatabase r3, Context r4) {
            r3.execSQL(com.bytedance.sdk.openadsdk.cd.qam.qam.nf.qgq());
            r3.execSQL(com.bytedance.sdk.openadsdk.cd.qam.qam.nf.xi());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase r5) {
            qam(r5, this.qam);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyu5ZdeFWJN5jQWhKlr9KL0GsHnCkg==", "VOAOhwa9fcI=", 211);
            th.getMessage();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase r3, int r4, int r5) {
            if (r4 <= r5) goto L10;
            qam(r3);     // Catch: Throwable -> L5
            qam(r3, jdl.nf(this.nf));     // Catch: Throwable -> L5
            return;
        L5:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyu5ZdeFWJN5jQWhKlr9KL0GsHnCkg==", "VOAJmhSybtWBTtI=", WebmConstants.MkvEbmlElement.VOID);
            th.getMessage();
            return;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
            if (r4 <= r5) goto L7;
            qam(r3);     // Catch: Throwable -> L5
            qam(r3, jdl.nf(this.nf));     // Catch: Throwable -> L5
            return;
        L7:
            qam(r3, jdl.nf(this.nf));     // Catch: Throwable -> L5
            return;
        L5:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyu5ZdeFWJN5jQWhKlr9KL0GsHnCkg==", "VOAYhQSuaMOF", MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED);
        }

        private void qam(SQLiteDatabase r4) {
            ArrayList<String> r3 = nf(r4);
            if (r3 != null) goto L5;
            return;
        L5:
            if (r3.size() <= 0) goto L12;
            Iterator<String> r5 = r3.iterator();
        L8:
            if (r5.hasNext() == false) goto L13;
            r4.execSQL(String.format("DROP TABLE IF EXISTS %s ;", new Object[]{r5.next()}));
            goto L8
        L13:
            return;
        }
    }

    static {
        lej = new Object();
    }

    jdl(Context r5) {
        if (r5 != null) goto L7;
        Context r6 = xp.qam();     // Catch: Throwable -> L5
    L8:
        this.nf = r6;     // Catch: Throwable -> L5
        if (this.qam != null) goto L16;
        this.qam = new lej(this);     // Catch: Throwable -> L5
        return;
    L16:
        return;
    L7:
        r6 = r5.getApplicationContext();     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6i8=", "b9oJtyu5ZdeFWA==", "B+cjnBfi", 39);
    }

    private Context lej() {
        Context r3 = this.nf;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return xp.qam();
    }

    static /* synthetic */ Context nf(jdl r3) {
        return r3.nf;
    }

    static /* synthetic */ Context qam(jdl r3) {
        return r3.lej();
    }

    static /* synthetic */ Object nf() {
        return lej;
    }

    public lej qam() {
        return this.qam;
    }
}
