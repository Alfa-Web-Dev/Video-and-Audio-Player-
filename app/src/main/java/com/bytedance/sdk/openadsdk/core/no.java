package com.bytedance.sdk.openadsdk.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class no {
    private static final Object lej = null;
    private Context nf;
    private lej qam;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.no$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public class lej implements com.bytedance.sdk.component.sh.nf {
        private SQLiteDatabase nf;
        final /* synthetic */ no qam;

        public lej(no r3) {
            this.qam = r3;
            this.nf = null;
        }

        private synchronized void qam() {
            monitor-enter(this);
            Object r3 = no.nf();     // Catch: Throwable -> L22
            monitor-enter(r3);     // Catch: Throwable -> L22
            SQLiteDatabase r4 = this.nf;     // Catch: Throwable -> L10
            if (r4 == null) goto L13;
            if (r4.isOpen() == false) goto L13;
        L17:
            monitor-exit(r3);     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L13:
            if (com.bytedance.sdk.component.utils.jgs.qam(no.qam(this.qam)) == false) goto L15;
            no r5 = this.qam;     // Catch: Throwable -> L10
            qam r6 = new qam(r5, no.qam(r5), "ttopensdk.db");     // Catch: Throwable -> L10
        L16:
            SQLiteDatabase r7 = r6.getWritableDatabase();     // Catch: Throwable -> L10
            this.nf = r7;     // Catch: Throwable -> L10
            r7.setLockingEnabled(false);     // Catch: Throwable -> L10
            goto L17
        L15:
            no r8 = this.qam;     // Catch: Throwable -> L10
            r6 = new qam(r8, no.qam(r8), "ttopensdk_" + com.bytedance.sdk.component.utils.jgs.lej(no.qam(this.qam)) + ".db");     // Catch: Throwable -> L10
        L10:
            th = move-exception;
            throw th;     // Catch: Throwable -> L22
        L22:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "f8wFkA+sbNXEZ85uvT2pPF7KLIECvmjUhQ==", "WOYolgiYS+6TZcdYgg==", 75);     // Catch: Throwable -> L28
            com.bytedance.sdk.component.utils.vpf.lej("DBHelper", th.getMessage());     // Catch: Throwable -> L28
            if (nf() == false) goto L26;
            throw th;     // Catch: Throwable -> L28
        L26:
            return;
        L28:
            th = move-exception;
            throw th;
        }

        @Override // com.bytedance.sdk.component.sh.nf
        public synchronized long nf(String r3, String r4, ContentValues r5) {
            monitor-enter(this);
            qam();     // Catch: Throwable -> L5 Exception -> L7
            long r6 = this.nf.insertWithOnConflict(r3, r4, r5, 5);     // Catch: Throwable -> L5 Exception -> L7
        L11:
            monitor-exit(this);
            return r6;
        L7:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "f8wFkA+sbNXEZ85uvT2pPF7KLIECvmjUhQ==", "UuA+kBGoRtWyT8dRjRKl", 168);     // Catch: Throwable -> L5
            com.bytedance.sdk.component.utils.vpf.lej("DBHelper", e.getMessage());     // Catch: Throwable -> L5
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
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "f8wFkA+sbNXEZ85uvT2pPF7KLIECvmjUhQ==", "Svsohxo=", 116);     // Catch: Throwable -> L13
            com.bytedance.sdk.component.utils.vpf.lej("DBHelper", th.getMessage());     // Catch: Throwable -> L13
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
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "f8wFkA+sbNXEZ85uvT2pPF7KLIECvmjUhQ==", "Tv4plBe5", 134);     // Catch: Throwable -> L5
            com.bytedance.sdk.component.utils.vpf.lej("DBHelper", e.getMessage());     // Catch: Throwable -> L5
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
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "f8wFkA+sbNXEZ85uvT2pPF7KLIECvmjUhQ==", "UuA+kBGo", 151);     // Catch: Throwable -> L5
            com.bytedance.sdk.component.utils.vpf.lej("DBHelper", e.getMessage());     // Catch: Throwable -> L5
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
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "f8wFkA+sbNXEZ85uvT2pPF7KLIECvmjUhQ==", "X+shkBe5", WebmConstants.MkvEbmlElement.FLAG_ENABLED);     // Catch: Throwable -> L5
            com.bytedance.sdk.component.utils.vpf.lej("DBHelper", e.getMessage());     // Catch: Throwable -> L5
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
        final /* synthetic */ no qam;

        private nf(no r3) {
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

        /* synthetic */ nf(no r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    private class qam extends SQLiteOpenHelper {
        final /* synthetic */ no nf;
        final Context qam;

        public qam(no r3, Context r4, String r5) {
            this.nf = r3;
            super(r4, r5, null, 12);
            this.qam = r4;
        }

        private void lej(SQLiteDatabase r4) {
            ArrayList<String> r3 = sh(r4);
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

        private void nf(SQLiteDatabase r3) {
            r3.execSQL(com.bytedance.sdk.openadsdk.core.oe.qam.lej.sh());
        }

        private void qam(SQLiteDatabase r3, Context r4) {
            r3.execSQL(com.bytedance.sdk.openadsdk.sh.sh.qam());
            r3.execSQL(com.bytedance.sdk.openadsdk.sh.dvi.lej());
            r3.execSQL(com.bytedance.sdk.openadsdk.sh.rmk.qam());
            r3.execSQL(com.bytedance.sdk.openadsdk.sh.qi.qam());
            r3.execSQL(com.bytedance.sdk.openadsdk.gow.nf.qam());
            r3.execSQL(com.bytedance.sdk.openadsdk.sh.bb.lej());
            r3.execSQL(com.bytedance.sdk.component.adexpress.qam.nf.nf.lej());
            r3.execSQL(com.bytedance.sdk.openadsdk.core.oe.qam.lej.lej());
            r3.execSQL(com.bytedance.sdk.openadsdk.sh.qz.qam());
        }

        private ArrayList<String> sh(SQLiteDatabase r7) {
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
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "f8wFkA+sbNXEbtZJjROhO17GKJkTuXs=", "V+c+gSeeXcaCRtJO", 368);     // Catch: Throwable -> L13
            if (r4 == null) goto L23;
            r4.close();
        L13:
            th = move-exception;
            if (r4 == null) goto L26;
            r4.close();
        L26:
            throw th;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase r5) {
            qam(r5, this.qam);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "f8wFkA+sbNXEbtZJjROhO17GKJkTuXs=", "VOAOhwa9fcI=", Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE);
            com.bytedance.sdk.component.utils.vpf.lej("DBHelper", th.getMessage());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase r3, int r4, int r5) {
            if (r4 <= r5) goto L10;
            lej(r3);     // Catch: Throwable -> L5
            qam(r3, no.nf(this.nf));     // Catch: Throwable -> L5
            return;
        L5:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "f8wFkA+sbNXEbtZJjROhO17GKJkTuXs=", "VOAJmhSybtWBTtI=", 256);
            com.bytedance.sdk.component.utils.vpf.lej(th.getMessage(), new Object[0]);
            return;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase r5, int r6, int r7) {
            if (r6 > r7) goto L25;
        L7:
            qam(r5, no.nf(this.nf));     // Catch: Throwable -> L5
            switch(r6) {
                case 1: goto L15;
                case 2: goto L14;
                case 3: goto L13;
                case 4: goto L12;
                case 5: goto L11;
                case 6: goto L10;
                default: goto L19;
            };     // Catch: Throwable -> L5
        L10:
            qam(r5);     // Catch: Throwable -> L5
            goto L19
        L11:
            r5.execSQL(com.bytedance.sdk.openadsdk.sh.qi.qam());     // Catch: Throwable -> L5
            qam(r5);     // Catch: Throwable -> L5
            goto L19
        L12:
            r5.execSQL(com.bytedance.sdk.component.adexpress.qam.nf.nf.lej());     // Catch: Throwable -> L5
            qam(r5);     // Catch: Throwable -> L5
            goto L19
        L13:
            r5.execSQL(com.bytedance.sdk.openadsdk.sh.rmk.qam());     // Catch: Throwable -> L5
            qam(r5);     // Catch: Throwable -> L5
            goto L19
        L14:
            r5.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");     // Catch: Throwable -> L5
            qam(r5);     // Catch: Throwable -> L5
            goto L19
        L15:
            qam(r5);     // Catch: Throwable -> L5
        L19:
            if (r6 >= 11) goto L28;
            nf(r5);     // Catch: Throwable -> L22
            com.bytedance.sdk.openadsdk.gow.nf.qam(r5);     // Catch: Throwable -> L22
            return;
        L22:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "f8wFkA+sbNXEbtZJjROhO17GKJkTuXs=", "VOAYhQSuaMOF", 315);
            com.bytedance.sdk.component.utils.vpf.lej("DBHelper", th.getMessage());
            return;
        L28:
            return;
        L25:
            lej(r5);     // Catch: Throwable -> L5
        L5:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "f8wFkA+sbNXEbtZJjROhO17GKJkTuXs=", "VOAYhQSuaMOF", 308);
            goto L19
        }

        private void qam(SQLiteDatabase r3) {
            r3.execSQL(com.bytedance.sdk.openadsdk.sh.sh.nf());
            r3.execSQL(com.bytedance.sdk.openadsdk.sh.dvi.sh());
            r3.execSQL(com.bytedance.sdk.openadsdk.sh.rmk.nf());
            r3.execSQL(com.bytedance.sdk.openadsdk.sh.qi.nf());
        }
    }

    static {
        lej = new Object();
    }

    no(Context r5) {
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
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "f8wFkA+sbNU=", "B+cjnBfi", 49);
    }

    private Context lej() {
        Context r3 = this.nf;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return xp.qam();
    }

    static /* synthetic */ Context nf(no r3) {
        return r3.nf;
    }

    static /* synthetic */ Context qam(no r3) {
        return r3.lej();
    }

    static /* synthetic */ Object nf() {
        return lej;
    }

    public lej qam() {
        return this.qam;
    }
}
