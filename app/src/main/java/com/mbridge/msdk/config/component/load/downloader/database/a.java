package com.mbridge.msdk.config.component.load.downloader.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.tools.q0;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes5.dex */
public class a implements com.mbridge.msdk.config.component.load.downloader.database.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.load.downloader.database.d f52195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f52196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f52197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile SQLiteDatabase f52198d;

    /* JADX INFO: renamed from: com.mbridge.msdk.config.component.load.downloader.database.a$a, reason: collision with other inner class name */
    class RunnableC0238a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.database.c.a f52199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f52200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f52201c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f52202d;

        RunnableC0238a(a r3, com.mbridge.msdk.config.component.load.downloader.database.c.a r4, String r5, String r6) {
            this.f52202d = r3;
            this.f52199a = r4;
            this.f52200b = r5;
            this.f52201c = r6;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [boolean] */
        /* JADX WARN: Type inference failed for: r0v12, types: [android.database.Cursor] */
        /* JADX WARN: Type inference failed for: r0v14 */
        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.a(this.f52202d)) == false) goto L5;
            a r3 = this.f52202d;
            a.a(r3, a.b(r3).getWritableDatabase());
        L5:
            com.mbridge.msdk.config.component.load.downloader.database.b r4 = null;
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.a(this.f52202d)) == true) goto L44;
            ?? r5 = a.a(this.f52202d).isOpen();
            if (r5 == 0) goto L44;
            Cursor r6 = a.a(this.f52202d).rawQuery("SELECT * FROM " + a.c(this.f52202d) + " WHERE " + DataTypes.OBJ_URL + " = ? AND filePath = ?", new String[]{this.f52200b, this.f52201c});     // Catch: Throwable -> L25 Exception -> L27
            if (r6 != null) goto L48;
        L20:
            if (r6 == null) goto L22;
            r6.close();
        L22:
            com.mbridge.msdk.config.component.load.downloader.database.c.a r7 = this.f52199a;
            if (r7 == null) goto L52;
        L36:
            r7.a(r4);
            return;
        L52:
            return;
        L48:
        L18:
            e = e;
        L30:
            if (MBridgeConstans.DEBUG == false) goto L32;
            e.printStackTrace();     // Catch: Throwable -> L16
        L32:
            if (r6 == null) goto L34;
            r6.close();
        L34:
            r7 = this.f52199a;
            if (r7 != null) goto L36;
            return;
        L13:
            if (r6.moveToFirst() == false) goto L20;
            r4 = com.mbridge.msdk.config.component.load.downloader.database.b.a(r6);     // Catch: Throwable -> L16 Exception -> L18
            goto L20
        L27:
            e = e;
            r6 = null;
        L25:
            th = th;
            r5 = 0;
        L37:
            if (r5 == 0) goto L39;
            r5.close();
        L39:
            com.mbridge.msdk.config.component.load.downloader.database.c.a r8 = this.f52199a;
            if (r8 == null) goto L42;
            r8.a(null);
        L42:
            throw th;
        L16:
            th = th;
        L44:
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.a(this.f52199a) == false) goto L55;
            this.f52199a.a(null);
            return;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.database.b f52203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f52204b;

        b(a r3, com.mbridge.msdk.config.component.load.downloader.database.b r4) {
            this.f52204b = r3;
            this.f52203a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.a(this.f52204b)) == false) goto L6;
            a r3 = this.f52204b;
            a.a(r3, a.b(r3).getWritableDatabase());
        L6:
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.a(this.f52204b)) == false) goto L8;
            return;
        L8:
            if (a.a(this.f52204b).isOpen() == false) goto L48;
            a.a(this.f52204b).beginTransaction();     // Catch: Throwable -> L17 Exception -> L19
            a.a(this.f52204b).insert(a.c(this.f52204b), null, com.mbridge.msdk.config.component.load.downloader.database.b.a(this.f52203a));     // Catch: Throwable -> L17 Exception -> L19
            a.a(this.f52204b).setTransactionSuccessful();     // Catch: Throwable -> L17 Exception -> L19
        L37:
        L15:
            th = move-exception;
            q0.b(IDatabaseHelper.TAG, th.getMessage());
            return;
        L12:
            if (a.a(this.f52204b).inTransaction() == false) goto L44;
            a.a(this.f52204b).endTransaction();     // Catch: Throwable -> L15
            return;
        L44:
            return;
        L19:
            e = move-exception;
            q0.b(IDatabaseHelper.TAG, e.getMessage());     // Catch: Throwable -> L17
        L25:
            th = move-exception;
            q0.b(IDatabaseHelper.TAG, th.getMessage());
            return;
        L22:
            if (a.a(this.f52204b).inTransaction() == false) goto L46;
            a.a(this.f52204b).endTransaction();     // Catch: Throwable -> L25
            return;
        L46:
            return;
        L17:
            th = move-exception;
        L31:
            th = move-exception;
            q0.b(IDatabaseHelper.TAG, th.getMessage());
        L33:
            throw th;
        L28:
            if (a.a(this.f52204b).inTransaction() == false) goto L33;
            a.a(this.f52204b).endTransaction();     // Catch: Throwable -> L31
            goto L33
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.database.b f52205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f52206b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f52207c;

        c(a r3, com.mbridge.msdk.config.component.load.downloader.database.b r4, String r5) {
            this.f52207c = r3;
            this.f52205a = r4;
            this.f52206b = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.a(this.f52207c)) == false) goto L6;
            a r3 = this.f52207c;
            a.a(r3, a.b(r3).getWritableDatabase());
        L6:
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.a(this.f52207c)) == false) goto L8;
            return;
        L8:
            if (a.a(this.f52207c).isOpen() == false) goto L18;
            a.a(this.f52207c).update(a.c(this.f52207c), com.mbridge.msdk.config.component.load.downloader.database.b.a(this.f52205a), "URL = ? AND filePath = ?", new String[]{this.f52205a.c(), this.f52206b});     // Catch: Exception -> L12
            return;
        L12:
            e = move-exception;
            q0.b(IDatabaseHelper.TAG, e.getMessage());
            return;
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.database.b f52208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f52209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f52210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f52211d;

        d(a r3, com.mbridge.msdk.config.component.load.downloader.database.b r4, String r5, String r6) {
            this.f52211d = r3;
            this.f52208a = r4;
            this.f52209b = r5;
            this.f52210c = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.a(this.f52211d)) == false) goto L6;
            a r3 = this.f52211d;
            a.a(r3, a.b(r3).getWritableDatabase());
        L6:
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.a(this.f52211d)) == false) goto L8;
            return;
        L8:
            if (a.a(this.f52211d).isOpen() == false) goto L18;
            a.a(this.f52211d).update(a.c(this.f52211d), com.mbridge.msdk.config.component.load.downloader.database.b.a(this.f52208a), "URL = ? AND filePath = ?", new String[]{this.f52209b, this.f52210c});     // Catch: Exception -> L12
            return;
        L12:
            e = move-exception;
            q0.b(IDatabaseHelper.TAG, e.getMessage());
            return;
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f52212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f52213b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f52214c;

        e(a r3, String r4, String r5) {
            this.f52214c = r3;
            this.f52212a = r4;
            this.f52213b = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.a(this.f52214c)) == false) goto L6;
            a r3 = this.f52214c;
            a.a(r3, a.b(r3).getWritableDatabase());
        L6:
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.a(this.f52214c)) == false) goto L8;
            return;
        L8:
            if (a.a(this.f52214c).isOpen() == false) goto L18;
            a.a(this.f52214c).execSQL("DELETE FROM " + a.c(this.f52214c) + " WHERE " + DataTypes.OBJ_URL + " = ? AND filePath = ?", new Object[]{this.f52212a, this.f52213b});     // Catch: Exception -> L12
            return;
        L12:
            e = move-exception;
            q0.b(IDatabaseHelper.TAG, e.getMessage());
            return;
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f52215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f52216b;

        f(a r3, String r4) {
            this.f52216b = r3;
            this.f52215a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.a(this.f52216b)) == false) goto L6;
            a r3 = this.f52216b;
            a.a(r3, a.b(r3).getWritableDatabase());
        L6:
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(a.a(this.f52216b)) == false) goto L8;
            return;
        L8:
            if (a.a(this.f52216b).isOpen() == false) goto L18;
            a.a(this.f52216b).execSQL("DELETE FROM " + a.c(this.f52216b) + " WHERE " + DataTypes.OBJ_URL + " = ?", new Object[]{this.f52215a});     // Catch: Exception -> L12
            return;
        L12:
            e = move-exception;
            q0.b(IDatabaseHelper.TAG, e.getMessage());
            return;
        }
    }

    public a(Handler r3, com.mbridge.msdk.config.component.load.downloader.database.d r4) {
        this.f52196b = r3;
        this.f52195a = r4;
        this.f52197c = com.mbridge.msdk.config.component.database.c.TABLE_FILE_DB;
    }

    static /* synthetic */ SQLiteDatabase a(a r3) {
        return r3.f52198d;
    }

    static /* synthetic */ com.mbridge.msdk.config.component.load.downloader.database.d b(a r3) {
        return r3.f52195a;
    }

    static /* synthetic */ String c(a r3) {
        return r3.f52197c;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void remove(String r3, String r4) {
        this.f52196b.post(new e(this, r3, r4));
    }

    static /* synthetic */ SQLiteDatabase a(a r3, SQLiteDatabase r4) {
        r3.f52198d = r4;
        return r4;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void remove(String r3) {
        this.f52196b.post(new f(this, r3));
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void a(String r3, String r4, com.mbridge.msdk.config.component.load.downloader.database.c.a r5) {
        this.f52196b.post(new RunnableC0238a(this, r5, r3, r4));
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void a(com.mbridge.msdk.config.component.load.downloader.database.b r3) {
        this.f52196b.postAtFrontOfQueue(new b(this, r3));
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void a(com.mbridge.msdk.config.component.load.downloader.database.b r3, String r4) {
        this.f52196b.post(new c(this, r3, r4));
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c
    public void a(String r3, String r4, com.mbridge.msdk.config.component.load.downloader.database.b r5) {
        this.f52196b.post(new d(this, r5, r3, r4));
    }
}
