package com.bytedance.sdk.component.sh;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.media3.muxer.WebmConstants;
import com.bytedance.sdk.component.utils.jgs;
import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.openadsdk.gow.lej;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qam implements com.bytedance.sdk.component.sh.nf {
    private SQLiteDatabase lej;
    private final Object nf;
    private final Context qam;
    private C0068qam sh;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.sh.qam$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class nf extends AbstractCursor {
        private nf() {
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

        /* synthetic */ nf(AnonymousClass1 r3) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.sh.qam$qam, reason: collision with other inner class name */
    private class C0068qam extends SQLiteOpenHelper {
        final /* synthetic */ qam qam;

        C0068qam(qam r3, Context r4, String r5) {
            this.qam = r3;
            super(r4, r5, null, r3.sh());
            setWriteAheadLoggingEnabled(r3.jdl());
        }

        private ArrayList<String> lej(SQLiteDatabase r7) {
            ArrayList<String> r3 = new ArrayList();
            Cursor r4 = null;
            r4 = r7.rawQuery("select name from sqlite_master where type='table' order by name", null);     // Catch: Throwable -> L13
            if (r4 != null) goto L6;
        L15:
            if (r4 == null) goto L21;
            r4.close();
            return r3;
        L21:
            return r3;
        L6:
            if (r4.moveToNext() == false) goto L15;
            String r8 = r4.getString(0);     // Catch: Throwable -> L13
            if ("android_metadata".equals(r8) == true) goto L6;
            if ("sqlite_sequence".equals(r8) == true) goto L6;
            r3.add(r8);     // Catch: Throwable -> L13
        L13:
            th = move-exception;
            lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4gT", "ee8+kCe+QcKMWtJPyDWhPFrsLIYGk3nCjmLSUZwUsg==", "V+c+gSeeXcaCRtJO", WebmConstants.MkvEbmlElement.CUE_TRACK);     // Catch: Throwable -> L22
            if (r4 == null) goto L21;
            r4.close();
        L22:
            th = move-exception;
            if (r4 == null) goto L25;
            r4.close();
        L25:
            throw th;
        }

        private void nf(SQLiteDatabase r4) {
            Iterator<String> r3 = lej(r4).iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            r4.execSQL(String.format("DROP TABLE IF EXISTS %s ;", new Object[]{r3.next()}));
            goto L4
        }

        private void qam(SQLiteDatabase r5) {
            nf(r5);     // Catch: Throwable -> L4
            this.qam.nf(r5);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4gT", "ee8+kCe+QcKMWtJPyDWhPFrsLIYGk3nCjmLSUZwUsg==", "SesvgAqwbQ==", Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE);
            vpf.lej(this.qam.qam(), th.getMessage());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase r3) {
            super.onConfigure(r3);
            this.qam.qam(r3);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase r5) {
            this.qam.nf(r5);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4gT", "ee8+kCe+QcKMWtJPyDWhPFrsLIYGk3nCjmLSUZwUsg==", "VOAOhwa9fcI=", WebmConstants.MkvEbmlElement.FLAG_ENABLED);
            vpf.lej(this.qam.qam(), th.getMessage());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase r3, int r4, int r5) {
            qam(r3);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4gT", "ee8+kCe+QcKMWtJPyDWhPFrsLIYGk3nCjmLSUZwUsg==", "VOAJmhSybtWBTtI=", 194);
            vpf.lej(this.qam.qam(), th.getMessage());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase r4, int r5, int r6) {
            if (r5 <= r6) goto L7;
            qam(r4);     // Catch: Throwable -> L5
            return;
        L7:
            this.qam.nf(r4);     // Catch: Throwable -> L5
            this.qam.qam();     // Catch: Throwable -> L5
            this.qam.qam(r4, r5, r6);     // Catch: Throwable -> L5
            return;
        L5:
            th = move-exception;
            lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4gT", "ee8+kCe+QcKMWtJPyDWhPFrsLIYGk3nCjmLSUZwUsg==", "VOAYhQSuaMOF", Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE);
            qam(r4);
            vpf.lej(this.qam.qam(), th.getMessage());
        }
    }

    public qam(Context r3) {
        this.nf = new Object();
        this.lej = null;
        this.sh = null;
        this.qam = r3;
    }

    private synchronized void qgq() {
        monitor-enter(this);
        Object r3 = this.nf;     // Catch: Throwable -> L18
        monitor-enter(r3);     // Catch: Throwable -> L18
        SQLiteDatabase r4 = this.lej;     // Catch: Throwable -> L10
        if (r4 != null) goto L8;
    L12:
        C0068qam r5 = new C0068qam(this, this.qam, lej());     // Catch: Throwable -> L10
        this.sh = r5;     // Catch: Throwable -> L10
        SQLiteDatabase r6 = r5.getWritableDatabase();     // Catch: Throwable -> L10
        this.lej = r6;     // Catch: Throwable -> L10
        r6.setLockingEnabled(false);     // Catch: Throwable -> L10
    L13:
        monitor-exit(r3);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        if (r4.isOpen() == true) goto L13;
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4gT", "ee8+kCe+QcKMWtJP", "WOYolgiYS+6TZcdYgg==", 63);     // Catch: Throwable -> L22
        vpf.lej(qam(), th.getMessage());     // Catch: Throwable -> L22
        return;
    L22:
        th = move-exception;
        throw th;
    }

    protected boolean jdl() {
        return false;
    }

    protected String lej() {
        if (jgs.qam(this.qam) == false) goto L7;
        return nf() + ".db";
    L7:
        return nf() + "_" + jgs.lej(this.qam) + ".db";
    }

    @Override // com.bytedance.sdk.component.sh.nf
    public synchronized long nf(String r3, String r4, ContentValues r5) {
        monitor-enter(this);
        qgq();     // Catch: Throwable -> L5 Exception -> L7
        long r6 = this.lej.insertWithOnConflict(r3, r4, r5, 5);     // Catch: Throwable -> L5 Exception -> L7
    L10:
        monitor-exit(this);
        return r6;
    L7:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4gT", "ee8+kCe+QcKMWtJP", "UuA+kBGoRtWyT8dRjRKl", 148);     // Catch: Throwable -> L5
        vpf.lej(qam(), e.getMessage());     // Catch: Throwable -> L5
        r6 = -1;
    L5:
        th = move-exception;
        throw th;
    }

    protected abstract String nf();

    protected abstract void nf(SQLiteDatabase r3);

    public SQLiteOpenHelper no() {
        qgq();
        return this.sh;
    }

    protected abstract String qam();

    protected void qam(SQLiteDatabase r3) {
    }

    protected abstract void qam(SQLiteDatabase r3, int r4, int r5);

    protected abstract int sh();

    @Override // com.bytedance.sdk.component.sh.nf
    public synchronized SQLiteDatabase wc() {
        monitor-enter(this);
        qgq();     // Catch: Throwable -> L6
        SQLiteDatabase r3 = this.lej;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    protected void qam(SQLiteDatabase r4, String r5) {
        r4.execSQL(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4gT", "ee8+kCe+QcKMWtJP", "XvYoljC9b8I=", 97);
        vpf.lej("DBHelper", th.getMessage());
    }

    @Override // com.bytedance.sdk.component.sh.nf
    public synchronized Cursor qam(String r9, String[] r10, String r11, String[] r12, String r13, String r14, String r15) {
        monitor-enter(this);
        qgq();     // Catch: Throwable -> L5
        Cursor r16 = this.lej.query(r9, r10, r11, r12, r13, r14, r15);     // Catch: Throwable -> L5
    L8:
        monitor-exit(this);
        return r16;
    L5:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4gT", "ee8+kCe+QcKMWtJP", "Svsohxo=", 109);     // Catch: Throwable -> L10
        vpf.lej(qam(), th.getMessage());     // Catch: Throwable -> L10
        r16 = new nf(null);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.bytedance.sdk.component.sh.nf
    public synchronized int qam(String r3, ContentValues r4, String r5, String[] r6) {
        monitor-enter(this);
        qgq();     // Catch: Throwable -> L5 Exception -> L7
        int r7 = this.lej.update(r3, r4, r5, r6);     // Catch: Throwable -> L5 Exception -> L7
    L10:
        monitor-exit(this);
        return r7;
    L7:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4gT", "ee8+kCe+QcKMWtJP", "Tv4plBe5", 122);     // Catch: Throwable -> L5
        vpf.lej(qam(), e.getMessage());     // Catch: Throwable -> L5
        r7 = 0;
    L5:
        th = move-exception;
        throw th;
    }

    @Override // com.bytedance.sdk.component.sh.nf
    public synchronized long qam(String r3, String r4, ContentValues r5) {
        monitor-enter(this);
        qgq();     // Catch: Throwable -> L5 Exception -> L7
        long r6 = this.lej.replace(r3, r4, r5);     // Catch: Throwable -> L5 Exception -> L7
    L10:
        monitor-exit(this);
        return r6;
    L7:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4gT", "ee8+kCe+QcKMWtJP", "UuA+kBGo", 135);     // Catch: Throwable -> L5
        vpf.lej(qam(), e.getMessage());     // Catch: Throwable -> L5
        r6 = -1;
    L5:
        th = move-exception;
        throw th;
    }

    @Override // com.bytedance.sdk.component.sh.nf
    public synchronized int qam(String r3, String r4, String[] r5) {
        monitor-enter(this);
        qgq();     // Catch: Throwable -> L5 Exception -> L7
        int r6 = this.lej.delete(r3, r4, r5);     // Catch: Throwable -> L5 Exception -> L7
    L10:
        monitor-exit(this);
        return r6;
    L7:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4gT", "ee8+kCe+QcKMWtJP", "X+shkBe5", WebmConstants.MkvEbmlElement.BLOCK);     // Catch: Throwable -> L5
        vpf.lej(qam(), e.getMessage());     // Catch: Throwable -> L5
        r6 = 0;
    L5:
        th = move-exception;
        throw th;
    }
}
