package com.bytedance.sdk.component.no.qam.qam.qam;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.sdk.component.no.qam.no;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class nf {
    private Context nf;
    private C0066nf qam;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.no.qam.qam.qam.nf$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.no.qam.qam.qam.nf$nf, reason: collision with other inner class name */
    public class C0066nf {
        private volatile SQLiteDatabase nf;
        final /* synthetic */ nf qam;

        public C0066nf(nf r3) {
            this.qam = r3;
            this.nf = null;
        }

        private boolean nf() {
            SQLiteDatabase r3 = this.nf;
            if (r3 != null) goto L5;
            return false;
        L5:
            if (r3.inTransaction() == false) goto L10;
            return true;
        L10:
            return false;
        }

        private void qam() {
        L7:
            th = move-exception;
            if (nf() == false) goto L30;
            throw th;
        L30:
            return;
        L3:
            if (this.nf != null) goto L5;
        L9:
            monitor-enter(this);     // Catch: Throwable -> L7
        L15:
            th = move-exception;
            throw th;     // Catch: Throwable -> L7
        L11:
            if (this.nf != null) goto L13;
        L17:
            this.nf = no.wc().lej().qam(no.wc().jdl());     // Catch: Throwable -> L15
            this.nf.setLockingEnabled(false);     // Catch: Throwable -> L15
        L18:
            monitor-exit(this);     // Catch: Throwable -> L15
            return;
        L13:
            if (this.nf.isOpen() == true) goto L18;
        L5:
            if (this.nf.isOpen() == false) goto L9;
        }

        public void qam(String r3) throws SQLException {
            qam();     // Catch: Throwable -> L4
            this.nf.execSQL(r3);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            if (nf() == true) goto L8;
            return;
        L8:
            throw th;
        }

        public Cursor qam(String r9, String[] r10, String r11, String[] r12, String r13, String r14, String r15) {
            qam();     // Catch: Throwable -> L4
            return this.nf.query(r9, r10, r11, r12, r13, r14, r15);
        L4:
            th = move-exception;
            qam r16 = new qam(this.qam, null);
            if (nf() == true) goto L8;
            return r16;
        L8:
            throw th;
        }

        public int qam(String r3, ContentValues r4, String r5, String[] r6) {
            qam();     // Catch: Exception -> L4
            return this.nf.update(r3, r4, r5, r6);
        L4:
            e = move-exception;
            if (nf() == true) goto L9;
            return 0;
        L9:
            throw e;
        }

        public long qam(String r3, String r4, ContentValues r5) {
            qam();     // Catch: Exception -> L4
            return this.nf.insert(r3, r4, r5);
        L4:
            e = move-exception;
            if (nf() == true) goto L9;
            return -1;
        L9:
            throw e;
        }

        public synchronized void qam(String r8, String r9, List<com.bytedance.sdk.component.no.qam.sh.qam> r10) {
            monitor-enter(this);
            qam();     // Catch: Throwable -> L21 Exception -> L23
            this.nf.beginTransaction();     // Catch: Throwable -> L21 Exception -> L23
            ContentValues r3 = new ContentValues();     // Catch: Throwable -> L21 Exception -> L23
            int r4 = 0;
        L5:
            if (r4 >= r10.size()) goto L29;
            com.bytedance.sdk.component.no.qam.sh.qam r5 = r10.get(r4);     // Catch: Throwable -> L21 Exception -> L23
            if (r5 == null) goto L28;
            JSONObject r6 = r5.wc();     // Catch: Throwable -> L21 Exception -> L23
            if (r6 == null) goto L28;
            r3.put("id", r5.lej());     // Catch: Throwable -> L21 Exception -> L23
            String r7 = no.wc().qi().nf(r6.toString());     // Catch: Throwable -> L21 Exception -> L23
            if (TextUtils.isEmpty(r7) == true) goto L27;
            r3.put("value", r7);     // Catch: Throwable -> L21 Exception -> L23
            r3.put("gen_time", Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L21 Exception -> L23
            r3.put("retry", 0);     // Catch: Throwable -> L21 Exception -> L23
            r3.put("encrypt", 1);     // Catch: Throwable -> L21 Exception -> L23
            if (com.bytedance.sdk.component.no.qam.lej.qam.sh() == true) goto L15;
        L26:
            this.nf.insert(r8, r9, r3);     // Catch: Throwable -> L21 Exception -> L23
            goto L27
        L15:
            if (r5.xi() <= 0) goto L26;
            if (r5.sh() != 0) goto L19;
        L25:
            r3.put("channel", Integer.valueOf(r5.xi()));     // Catch: Throwable -> L21 Exception -> L23
            goto L26
        L19:
            if (r5.sh() != 3) goto L26;
        L27:
            r3.clear();     // Catch: Throwable -> L21 Exception -> L23
        L28:
            r4 = r4 + 1;     // Catch: Throwable -> L21 Exception -> L23
            goto L5
        L29:
            this.nf.setTransactionSuccessful();     // Catch: Throwable -> L21 Exception -> L23
            r10.size();     // Catch: Throwable -> L21 Exception -> L23
        L31:
            if (this.nf == null) goto L44;
            this.nf.endTransaction();     // Catch: Throwable -> L35
            monitor-exit(this);
            return;
        L44:
            monitor-exit(this);
            return;
        L23:
            e = move-exception;
            r10.size();     // Catch: Throwable -> L21
            if (nf() == false) goto L40;
            throw e;     // Catch: Throwable -> L21
        L40:
            if (this.nf == null) goto L44;
            this.nf.endTransaction();     // Catch: Throwable -> L35
            return;
        L21:
            th = move-exception;
            if (this.nf == null) goto L50;
            this.nf.endTransaction();     // Catch: Throwable -> L35
        L50:
            throw th;     // Catch: Throwable -> L35
        L35:
            th = move-exception;
            throw th;
        }

        public int qam(String r3, String r4, String[] r5) {
            qam();     // Catch: Exception -> L4
            return this.nf.delete(r3, r4, r5);
        L4:
            e = move-exception;
            if (nf() == true) goto L9;
            return 0;
        L9:
            throw e;
        }
    }

    private class qam extends AbstractCursor {
        final /* synthetic */ nf qam;

        private qam(nf r3) {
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

        /* synthetic */ qam(nf r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    nf(Context r3) {
        this.nf = r3.getApplicationContext();     // Catch: Throwable -> L7
        if (this.qam != null) goto L10;
        this.qam = new C0066nf(this);     // Catch: Throwable -> L7
        return;
    L10:
        return;
    }

    public C0066nf qam() {
        return this.qam;
    }
}
