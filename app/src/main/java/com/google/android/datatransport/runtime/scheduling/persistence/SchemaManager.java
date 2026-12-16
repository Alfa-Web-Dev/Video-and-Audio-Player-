package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class SchemaManager extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f33326c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static int f33327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Migration f33328e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Migration f33329f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Migration f33330g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Migration f33331h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Migration f33332i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Migration f33333j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Migration f33334k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final List f33335l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f33337b;

    public interface Migration {
        void a(SQLiteDatabase r3);
    }

    static {
        f33326c = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";
        f33327d = 7;
        Migration r3 = new b0();
        f33328e = r3;
        Migration r4 = new c0();
        f33329f = r4;
        Migration r5 = new d0();
        f33330g = r5;
        Migration r6 = new e0();
        f33331h = r6;
        Migration r7 = new f0();
        f33332i = r7;
        Migration r8 = new g0();
        f33333j = r8;
        Migration r9 = new h0();
        f33334k = r9;
        f33335l = Arrays.asList(new Migration[]{r3, r4, r5, r6, r7, r8, r9});
    }

    SchemaManager(Context r3, String r4, int r5) {
        super(r3, r4, null, r5);
        this.f33337b = false;
        this.f33336a = r5;
    }

    public static /* synthetic */ void a(SQLiteDatabase r3) {
        r3.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        r3.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        r3.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        r3.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        r3.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }

    public static /* synthetic */ void b(SQLiteDatabase r3) {
        r3.execSQL("ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
        r3.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
        r3.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
    }

    public static /* synthetic */ void c(SQLiteDatabase r3) {
        r3.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
    }

    public static /* synthetic */ void d(SQLiteDatabase r3) {
        r3.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        r3.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        r3.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        r3.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        r3.execSQL(f33326c);
    }

    public static /* synthetic */ void e(SQLiteDatabase r3) {
        r3.execSQL("ALTER TABLE events ADD COLUMN product_id INTEGER");
    }

    public static /* synthetic */ void g(SQLiteDatabase r3) {
        r3.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        r3.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        r3.execSQL("DROP INDEX contexts_backend_priority");
    }

    public static /* synthetic */ void h(SQLiteDatabase r3) {
        r3.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        r3.execSQL("DROP TABLE IF EXISTS event_payloads");
        r3.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }

    private void j(SQLiteDatabase r3) {
        if (this.f33337b == true) goto L6;
        onConfigure(r3);
        return;
    }

    private void k(SQLiteDatabase r3, int r4) {
        j(r3);
        l(r3, 0, r4);
    }

    private void l(SQLiteDatabase r4, int r5, int r6) {
        List r3 = f33335l;
        if (r6 > r3.size()) goto L8;
    L4:
        if (r5 >= r6) goto L6;
        ((Migration) f33335l.get(r5)).a(r4);
        r5 = r5 + 1;
        goto L4
    L6:
        return;
    L8:
        throw new IllegalArgumentException("Migration from " + r5 + " to " + r6 + " was requested, but cannot be performed. Only " + r3.size() + " migrations are provided");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase r4) {
        this.f33337b = true;
        r4.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        r4.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r3) {
        k(r3, this.f33336a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase r3, int r4, int r5) {
        r3.execSQL("DROP TABLE events");
        r3.execSQL("DROP TABLE event_metadata");
        r3.execSQL("DROP TABLE transport_contexts");
        r3.execSQL("DROP TABLE IF EXISTS event_payloads");
        r3.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        r3.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        k(r3, r5);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase r3) {
        j(r3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
        j(r3);
        l(r3, r4, r5);
    }
}
