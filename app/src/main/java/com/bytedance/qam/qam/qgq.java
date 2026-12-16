package com.bytedance.qam.qam;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteStatement;
import android.os.SystemClock;
import com.bytedance.qam.qam;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes2.dex */
public class qgq<T extends com.bytedance.qam.qam<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f26004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final nf f26005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bytedance.qam.nf f26006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet f26007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet f26008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet f26009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashSet f26010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicInteger f26011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    volatile AtomicInteger f26012i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.bytedance.qam.qam.qam.qam f26013j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SQLiteStatement f26014k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile long f26015l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile long f26016m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile boolean f26017n;

    public qgq(nf r5, com.bytedance.qam.nf r6) {
        this.f26004a = new ArrayList();
        this.f26007d = new HashSet();
        this.f26008e = new HashSet();
        this.f26009f = new HashSet();
        this.f26010g = new HashSet();
        this.f26011h = new AtomicInteger(0);
        this.f26012i = new AtomicInteger(0);
        this.f26005b = r5;
        this.f26006c = r6;
        if (r6.no() == false) goto L8;
        com.bytedance.qam.lej.InterfaceC0051lej r3 = r6.qgq();
        if (r3 == null) goto L8;
        this.f26013j = new com.bytedance.qam.qam.qam.qam(r5, C(), r3);
    L8:
        if (r5.b().qgq() < r6.qam()) goto L11;
        r6.toString();
        return;
    }

    static /* synthetic */ boolean B(qgq r3, boolean r4) {
        r3.f26017n = r4;
        return r4;
    }

    static /* synthetic */ long D(qgq r3) {
        return r3.f26015l;
    }

    static /* synthetic */ com.bytedance.qam.qam.qam.qam H(qgq r3) {
        return r3.f26013j;
    }

    private void I(xi r8) {
        if (this.f26008e.isEmpty() == true) goto L63;
        HashSet r3 = this.f26008e;
        monitor-enter(r3);
        HashSet r4 = new HashSet(this.f26008e);     // Catch: Throwable -> L38
        this.f26008e.clear();     // Catch: Throwable -> L38
        monitor-exit(r3);     // Catch: Throwable -> L38
        SQLiteDatabase r9 = r8.getWritableDatabase();     // Catch: Throwable -> L21
        r9.beginTransaction();     // Catch: Throwable -> L41
        HashSet r5 = new HashSet();     // Catch: Throwable -> L41
        Iterator r6 = r4.iterator();     // Catch: Throwable -> L41
    L12:
        if (r6.hasNext() == false) goto L16;
        String r7 = (String) r6.next();     // Catch: Throwable -> L41
        if (r9.delete(this.f26006c.jdl(), "data_id = ?", new String[]{r7}) != 0) goto L12;
        r5.add(r7);     // Catch: Throwable -> L41
        goto L12
    L16:
        r9.setTransactionSuccessful();     // Catch: Throwable -> L41
        r4.size();     // Catch: Throwable -> L41
        r5.size();     // Catch: Throwable -> L41
        if (r9.inTransaction() == false) goto L60;
        r9.endTransaction();     // Catch: Exception -> L43
        return;
    L60:
        return;
    L46:
        com.bytedance.qam.qam.qam.qam r10 = this.f26013j;     // Catch: Throwable -> L26
        if (r10 == null) goto L28;
        r10.d(10002);     // Catch: Throwable -> L26
    L28:
        if (r9 != null) goto L30;
        return;
    L30:
        if (r9.inTransaction() == false) goto L62;
        r9.endTransaction();     // Catch: Exception -> L43
        return;
    L62:
        return;
    L26:
        th = move-exception;
        if (r9 != null) goto L49;
    L37:
        throw th;
    L49:
        if (r9.inTransaction() == false) goto L37;
        r9.endTransaction();     // Catch: Exception -> L42
    L21:
        r9 = null;
        goto L46
    L64:
        return;
    L38:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ nf c(qgq r3) {
        return r3.f26005b;
    }

    static /* synthetic */ long g(qgq r3) {
        return r3.f26016m;
    }

    static /* synthetic */ ArrayList i(qgq r3) {
        return r3.f26004a;
    }

    static /* synthetic */ void j(qgq r3, ArrayList r4) {
        r3.m(r4);
    }

    private void l(xi r5, ArrayList r6) {
        SQLiteDatabase r7 = r5.getWritableDatabase();     // Catch: Throwable -> L11
        StringBuilder r3 = new StringBuilder("(");     // Catch: Throwable -> L11
        String[] r4 = new String[r6.size()];     // Catch: Throwable -> L11
        int r8 = 0;
    L4:
        if (r8 >= r6.size()) goto L9;
        r4[r8] = (String) r6.get(r8);     // Catch: Throwable -> L11
        if (r8 <= 0) goto L8;
        r3.append(",");     // Catch: Throwable -> L11
    L8:
        r3.append("?");     // Catch: Throwable -> L11
        r8 = r8 + 1;     // Catch: Throwable -> L11
        goto L4
    L9:
        r3.append(")");     // Catch: Throwable -> L11
        r7.execSQL("UPDATE " + this.f26006c.jdl() + " SET upload_retry_count = upload_retry_count+1 WHERE data_id IN " + r3, r4);     // Catch: Throwable -> L11
        r6.size();     // Catch: Throwable -> L11
        return;
    L11:
        com.bytedance.qam.qam.qam.qam r9 = this.f26013j;
        if (r9 == null) goto L20;
        r9.d(10000);
        return;
    }

    private void m(ArrayList r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.isEmpty() == true) goto L23;
        HashSet r3 = this.f26010g;
        monitor-enter(r3);
        int r4 = 0;
    L20:
    L12:
        th = move-exception;
        throw th;
    L10:
        if (r4 >= r5.size()) goto L14;
        com.bytedance.qam.qam r6 = (com.bytedance.qam.qam) r5.get(r4);     // Catch: Throwable -> L12
        r6.nf(r6.jdl() + 1);     // Catch: Throwable -> L12
        this.f26010g.add(r6.wc());     // Catch: Throwable -> L12
        r4 = r4 + 1;     // Catch: Throwable -> L12
        goto L20
    L14:
        monitor-exit(r3);     // Catch: Throwable -> L12
        this.f26005b.f(this);
        return;
    }

    static /* synthetic */ com.bytedance.qam.nf r(qgq r3) {
        return r3.f26006c;
    }

    static /* synthetic */ void s(qgq r3, ArrayList r4) {
        r3.y(r4);
    }

    private void x(xi r7, ArrayList r8, boolean r9) {
        boolean r3 = false;
        SQLiteDatabase r10 = r7.getWritableDatabase();     // Catch: Throwable -> L31
        r10.beginTransaction();     // Catch: Throwable -> L58
        HashSet r4 = new HashSet();     // Catch: Throwable -> L58
        StringBuilder r5 = new StringBuilder("(");     // Catch: Throwable -> L58
        String[] r6 = new String[r8.size()];     // Catch: Throwable -> L58
        int r11 = 0;
    L6:
        if (r11 >= r8.size()) goto L11;
        r6[r11] = (String) r8.get(r11);     // Catch: Throwable -> L58
        if (r11 <= 0) goto L10;
        r5.append(",");     // Catch: Throwable -> L58
    L10:
        r5.append("?");     // Catch: Throwable -> L58
        r11 = r11 + 1;     // Catch: Throwable -> L58
        goto L6
    L11:
        r5.append(")");     // Catch: Throwable -> L58
        if (r10.delete(this.f26006c.jdl(), "data_id in ".concat(String.valueOf(r5)), r6) != 0) goto L14;
        r4.addAll(r8);     // Catch: Throwable -> L58
    L15:
        r10.setTransactionSuccessful();     // Catch: Throwable -> L58
        r8.size();     // Catch: Throwable -> L58
        r4.size();     // Catch: Throwable -> L58
        r4.size();     // Catch: Throwable -> L58
        if (r9 == false) goto L28;
        if (r4.isEmpty() == true) goto L28;
        HashSet r12 = this.f26008e;     // Catch: Throwable -> L58
        monitor-enter(r12);     // Catch: Throwable -> L58
        this.f26008e.addAll(r4);     // Catch: Throwable -> L24
        monitor-exit(r12);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;     // Catch: Throwable -> L58
    L28:
        if (r10.inTransaction() == false) goto L74;
        r10.endTransaction();     // Catch: Exception -> L57
        return;
    L74:
        return;
    L14:
        r3 = true;
    L32:
        if (r9 == false) goto L44;
        if (r3 == true) goto L44;
        HashSet r13 = this.f26008e;     // Catch: Throwable -> L42
        monitor-enter(r13);     // Catch: Throwable -> L42
        this.f26008e.addAll(r8);     // Catch: Throwable -> L39
        monitor-exit(r13);     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        throw th;     // Catch: Throwable -> L42
    L42:
        th = move-exception;
        if (r10 != null) goto L69;
    L56:
        throw th;
    L69:
        if (r10.inTransaction() == false) goto L56;
        r10.endTransaction();     // Catch: Exception -> L59
    L44:
        com.bytedance.qam.qam.qam.qam r14 = this.f26013j;     // Catch: Throwable -> L42
        if (r14 == null) goto L47;
        r14.d(10001);     // Catch: Throwable -> L42
    L47:
        if (r10 != null) goto L49;
        return;
    L49:
        if (r10.inTransaction() == false) goto L76;
        r10.endTransaction();     // Catch: Exception -> L57
        return;
    L76:
        return;
    L31:
        r10 = null;
        goto L32
    }

    private void y(ArrayList r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.isEmpty() == true) goto L23;
        HashSet r3 = this.f26009f;
        monitor-enter(r3);
        int r4 = 0;
    L20:
    L12:
        th = move-exception;
        throw th;
    L10:
        if (r4 >= r5.size()) goto L14;
        com.bytedance.qam.qam r6 = (com.bytedance.qam.qam) r5.get(r4);     // Catch: Throwable -> L12
        this.f26009f.add(r6.wc());     // Catch: Throwable -> L12
        r4 = r4 + 1;     // Catch: Throwable -> L12
        goto L20
    L14:
        monitor-exit(r3);     // Catch: Throwable -> L12
        this.f26005b.l(this);
        return;
    }

    private void z(ArrayList r3, xi r4, final boolean r5, final com.bytedance.qam.lej.nf r6) {
        r3.size();
        toString();
        this.f26015l = SystemClock.elapsedRealtime();
        this.f26006c.qam(r3, new AnonymousClass2(this, r5, r6));
    }

    public boolean A(com.bytedance.qam.lej.jdl r14, xi r15) {
        ArrayList r3 = this.f26004a;
        monitor-enter(r3);
        ArrayList r4 = new ArrayList(this.f26004a);     // Catch: Throwable -> L84
        monitor-exit(r3);     // Catch: Throwable -> L84
        boolean r5 = false;
        if (r4.isEmpty() == false) goto L9;
        return false;
    L9:
        SQLiteDatabase r6 = null;
        r6 = r15.getWritableDatabase();     // Catch: Throwable -> L51 SQLiteFullException -> L62
        r6.beginTransaction();     // Catch: Throwable -> L51 SQLiteFullException -> L62
        if (this.f26014k != null) goto L13;
        this.f26014k = r6.compileStatement("INSERT OR REPLACE INTO " + this.f26006c.jdl() + "(data_id,data,priority,upload_retry_count,create_time,cypher_type) VALUES (?,?,?,?,?,?)");     // Catch: Throwable -> L51 SQLiteFullException -> L62
    L13:
        int r7 = r4.size();     // Catch: Throwable -> L51 SQLiteFullException -> L62
        int r8 = 0;
    L16:
        if (r8 >= r7) goto L46;
        com.bytedance.qam.qam r9 = (com.bytedance.qam.qam) r4.get(r8);     // Catch: Exception -> L42 Throwable -> L51
        byte[] r10 = r9.sh();     // Catch: Exception -> L42 Throwable -> L51
        if (r10 != null) goto L20;
    L38:
        r9.toString();     // Catch: Exception -> L42 Throwable -> L51
        com.bytedance.qam.qam.qam.qam r11 = this.f26013j;     // Catch: Exception -> L42 Throwable -> L51
        if (r11 == null) goto L45;
        r11.d(9);     // Catch: Exception -> L42 Throwable -> L51
    L45:
        r8 = r8 + 1;     // Catch: Throwable -> L51 SQLiteFullException -> L62
        goto L16
    L20:
        if (r10.length == 0) goto L38;
        com.bytedance.qam.lej.qam r12 = r14.jdl();     // Catch: Exception -> L42 Throwable -> L51
        int r13 = -1;
        if (r12 == null) goto L37;
        int r16 = r14.lej();     // Catch: Exception -> L42 Throwable -> L51
        byte[] r17 = r12.qam(r10, r16);     // Catch: Exception -> L42 Throwable -> L51
        if (r17 == null) goto L32;
        com.bytedance.qam.qam.qam.qam r18 = this.f26013j;     // Catch: Exception -> L42 Throwable -> L51
        if (r18 == null) goto L31;
        if (r16 != 1) goto L30;
        r18.d(13);     // Catch: Exception -> L42 Throwable -> L51
        goto L31
    L30:
        r18.d(5);     // Catch: Exception -> L42 Throwable -> L51
    L31:
        r10 = r17;
        r13 = r16;
        goto L37
    L32:
        com.bytedance.qam.qam.qam.qam r19 = this.f26013j;     // Catch: Exception -> L42 Throwable -> L51
        if (r19 == null) goto L37;
        if (r16 != 1) goto L36;
        r19.d(14);     // Catch: Exception -> L42 Throwable -> L51
        goto L37
    L36:
        r19.d(6);     // Catch: Exception -> L42 Throwable -> L51
    L37:
        this.f26014k.clearBindings();     // Catch: Exception -> L42 Throwable -> L51
        this.f26014k.bindString(1, r9.wc());     // Catch: Exception -> L42 Throwable -> L51
        this.f26014k.bindBlob(2, r10);     // Catch: Exception -> L42 Throwable -> L51
        this.f26014k.bindLong(3, r9.nf());     // Catch: Exception -> L42 Throwable -> L51
        this.f26014k.bindLong(4, r9.jdl());     // Catch: Exception -> L42 Throwable -> L51
        this.f26014k.bindLong(5, r9.qam());     // Catch: Exception -> L42 Throwable -> L51
        this.f26014k.bindLong(6, r13);     // Catch: Exception -> L42 Throwable -> L51
        this.f26014k.executeInsert();     // Catch: Exception -> L42 Throwable -> L51
        r9.wc();     // Catch: Exception -> L42 Throwable -> L51
    L42:
        com.bytedance.qam.qam.qam.qam r20 = this.f26013j;     // Catch: Throwable -> L51 SQLiteFullException -> L62
        if (r20 == null) goto L45;
        r20.d(12);     // Catch: Throwable -> L51 SQLiteFullException -> L62
        goto L45
    L46:
        r6.setTransactionSuccessful();     // Catch: Throwable -> L51 SQLiteFullException -> L62
        r4.size();     // Catch: Throwable -> L51 SQLiteFullException -> L62
    L98:
        if (r6.inTransaction() == false) goto L50;
        r6.endTransaction();     // Catch: Exception -> L87
    L50:
        r5 = true;
    L55:
        th = move-exception;
        if (r6 != null) goto L100;
    L83:
        throw th;
    L100:
        if (r6.inTransaction() == false) goto L83;
        r6.endTransaction();     // Catch: Exception -> L89
    L62:
        r4.size();     // Catch: Throwable -> L55
        com.bytedance.qam.qam.qam.qam r110 = this.f26013j;     // Catch: Throwable -> L55
        if (r110 == null) goto L65;
        r110.d(10006);     // Catch: Throwable -> L55
    L65:
        if (r6 == null) goto L69;
        if (r6.inTransaction() == false) goto L69;
    L60:
        r6.endTransaction();     // Catch: Exception -> L88
    L51:
        com.bytedance.qam.qam.qam.qam r111 = this.f26013j;     // Catch: Throwable -> L55
        if (r111 == null) goto L57;
        r111.d(10004);     // Catch: Throwable -> L55
    L57:
        if (r6 == null) goto L69;
        if (r6.inTransaction() == true) goto L60;
    L69:
        if (r5 == false) goto L78;
        this.f26016m = SystemClock.elapsedRealtime();
        this.f26011h.addAndGet(r4.size());
        ArrayList r112 = this.f26004a;
        monitor-enter(r112);
        this.f26004a.removeAll(r4);     // Catch: Throwable -> L75
        r4.size();     // Catch: Throwable -> L75
        monitor-exit(r112);     // Catch: Throwable -> L75
        I(r15);
    L75:
        th = move-exception;
        throw th;
    L78:
        return r5;
    L84:
        th = move-exception;
        throw th;
    }

    public String C() {
        return this.f26006c.jdl();
    }

    public com.bytedance.qam.qam.qam.qam E() {
        return this.f26013j;
    }

    public void F(xi r4) {
        HashSet r3 = this.f26009f;
        monitor-enter(r3);
        ArrayList r5 = new ArrayList(this.f26009f);     // Catch: Throwable -> L18
        this.f26009f.clear();     // Catch: Throwable -> L18
        monitor-exit(r3);     // Catch: Throwable -> L18
        x(r4, r5, false);
        HashSet r6 = this.f26007d;
        monitor-enter(r6);
        Iterator r7 = r5.iterator();     // Catch: Throwable -> L12
    L10:
        if (r7.hasNext() == false) goto L14;
        String r8 = (String) r7.next();     // Catch: Throwable -> L12
        this.f26007d.remove(r8);     // Catch: Throwable -> L12
        goto L10
    L14:
        monitor-exit(r6);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L18:
        th = move-exception;
        throw th;
    }

    public final int G() {
        int r3 = (int) (this.f26006c.lej() * wc.a(true));
        if (r3 > 0) goto L6;
        return 100;
    L6:
        return r3;
    }

    public boolean J() {
        if (this.f26007d.isEmpty() == true) goto L6;
        return true;
    L6:
        return false;
    }

    public long a() {
        long r3 = (long) (this.f26006c.dvi() * wc.a(true));
        if (r3 > 0) goto L6;
        return 100;
    L6:
        return r3;
    }

    public final long b() {
        long r3 = this.f26006c.qam();
        long r4 = (long) (r3 * wc.a(false));
        long r5 = this.f26006c.nf();
        if (r5 < r3) goto L7;
        r3 = r5;
    L7:
        if (r4 > 0) goto L9;
    L10:
        r4 = 15000;
    L12:
        if (this.f26012i.get() != 0) goto L14;
        return r4;
    L14:
        long r6 = Math.min(r3, ((long) this.f26012i.get()) * r4);
        this.f26012i.get();
        return r6;
    L9:
        if (r4 <= r3) goto L12;
        goto L10
    }

    public void d(xi r4) {
        HashSet r3 = this.f26010g;
        monitor-enter(r3);
        ArrayList r5 = new ArrayList(this.f26010g);     // Catch: Throwable -> L18
        this.f26010g.clear();     // Catch: Throwable -> L18
        monitor-exit(r3);     // Catch: Throwable -> L18
        l(r4, r5);
        HashSet r6 = this.f26007d;
        monitor-enter(r6);
        Iterator r7 = r5.iterator();     // Catch: Throwable -> L12
    L10:
        if (r7.hasNext() == false) goto L14;
        String r8 = (String) r7.next();     // Catch: Throwable -> L12
        this.f26007d.remove(r8);     // Catch: Throwable -> L12
        goto L10
    L14:
        monitor-exit(r6);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L18:
        th = move-exception;
        throw th;
    }

    public int e() {
        return this.f26004a.size();
    }

    public final int f(xi r10) {
        Cursor r11 = r10.getReadableDatabase().query(this.f26006c.jdl(), new String[]{"count(*)"}, null, null, null, null, null);     // Catch: Throwable -> L13
        if (r11 != null) goto L34;
    L10:
        if (r11 != null) goto L30;
    L22:
        return 0;
    L30:
        r11.close();     // Catch: Exception -> L27
        goto L22
    L34:
        if (r11.moveToFirst() == false) goto L10;
        int r3 = r11.getInt(0);     // Catch: Throwable -> L28
        r11.close();     // Catch: Exception -> L26
    L9:
        return r3;
    L40:
        com.bytedance.qam.qam.qam.qam r4 = this.f26013j;     // Catch: Throwable -> L18
        if (r4 == null) goto L20;
        r4.d(10007);     // Catch: Throwable -> L18
    L20:
        if (r11 == null) goto L22;
    L18:
        th = move-exception;
        if (r11 != null) goto L38;
    L25:
        throw th;
    L38:
        r11.close();     // Catch: Exception -> L29
    L13:
        r11 = null;
        goto L40
    }

    public int h() {
        int r3 = (int) (this.f26006c.nih() * wc.a(true));
        if (r3 > 0) goto L5;
        return 1;
    L5:
        return r3;
    }

    public final void k(xi r7) {
        ArrayList r3 = new ArrayList(this.f26004a.size());
        ArrayList r4 = this.f26004a;
        monitor-enter(r4);
        int r5 = this.f26004a.size();     // Catch: Throwable -> L7
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L9;
        com.bytedance.qam.qam r8 = (com.bytedance.qam.qam) this.f26004a.get(r6);     // Catch: Throwable -> L7
        r3.add(r8);     // Catch: Throwable -> L7
        r8.wc();     // Catch: Throwable -> L7
        r6 = r6 + 1;     // Catch: Throwable -> L7
        goto L5
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
        HashSet r9 = this.f26007d;
        monitor-enter(r9);
        Iterator r10 = r3.iterator();     // Catch: Throwable -> L18
    L14:
        if (r10.hasNext() == false) goto L21;
        com.bytedance.qam.qam r11 = (com.bytedance.qam.qam) r10.next();     // Catch: Throwable -> L18
        if (this.f26007d.contains(r11.wc()) == true) goto L17;
        this.f26007d.add(r11.wc());     // Catch: Throwable -> L18
        goto L14
    L17:
        r11.toString();     // Catch: Throwable -> L18
        r10.remove();     // Catch: Throwable -> L18
        goto L14
    L21:
        monitor-exit(r9);     // Catch: Throwable -> L18
        w(r7, r3);
        return;
    L18:
        th = move-exception;
        throw th;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean n() {
        if (this.f26017n == true) goto L5;
        return false;
    L5:
        if (this.f26011h.get() < this.f26006c.xi()) goto L10;
        return true;
    L10:
        return false;
    }

    public String o() {
        return this.f26006c.sh();
    }

    public int p(com.bytedance.qam.qam r3) {
        ArrayList r4 = this.f26004a;
        monitor-enter(r4);
        this.f26004a.add(r3);     // Catch: Throwable -> L15
        int r5 = this.f26004a.size();     // Catch: Throwable -> L15
        monitor-exit(r4);     // Catch: Throwable -> L15
        if (r3.nf() != 1) goto L11;
        return 6;
    L11:
        if ((r5 % h()) != 0) goto L14;
        return 2;
    L14:
        return 1;
    L15:
        th = move-exception;
        throw th;
    }

    public com.bytedance.qam.nf q() {
        return this.f26006c;
    }

    public void t(xi r7) {
        long r3 = this.f26006c.wc();
        if (r3 <= 0) goto L20;
        int r8 = r7.getWritableDatabase().delete(this.f26006c.jdl(), "create_time < ?", new String[]{String.valueOf(System.currentTimeMillis() - r3)});     // Catch: Throwable -> L11
        if (r8 <= 0) goto L17;
        com.bytedance.qam.qam.qam.qam r4 = this.f26013j;     // Catch: Throwable -> L11
        if (r4 == null) goto L18;
        r4.e(4, r8);     // Catch: Throwable -> L11
        return;
    L18:
        return;
    L17:
        return;
    L11:
        com.bytedance.qam.qam.qam.qam r9 = this.f26013j;
        if (r9 == null) goto L19;
        r9.d(IjkMediaPlayer.FFP_PROP_FLOAT_PLAYBACK_RATE);
        return;
    L19:
        return;
    }

    public final void u(xi r18, int r19) {
        this.f26011h.set(0);
        SQLiteDatabase r6 = r18.getReadableDatabase();     // Catch: Throwable -> L19
        int r15 = G();     // Catch: Throwable -> L19
        if (this.f26007d.isEmpty() == true) goto L22;
        StringBuilder r3 = new StringBuilder("data_id NOT IN (");     // Catch: Throwable -> L19
        ArrayList r7 = new ArrayList();     // Catch: Throwable -> L19
        HashSet r8 = this.f26007d;     // Catch: Throwable -> L19
        monitor-enter(r8);     // Catch: Throwable -> L19
        Iterator r9 = this.f26007d.iterator();     // Catch: Throwable -> L13
    L9:
        if (r9.hasNext() == false) goto L17;
        String r10 = (String) r9.next();     // Catch: Throwable -> L13
        if (r7.isEmpty() == true) goto L15;
        r3.append(",");     // Catch: Throwable -> L13
    L15:
        r3.append("?");     // Catch: Throwable -> L13
        r7.add(r10);     // Catch: Throwable -> L13
        if (r7.size() < r15) goto L9;
    L17:
        monitor-exit(r8);     // Catch: Throwable -> L13
        r3.append(")");     // Catch: Throwable -> L19
        String r4 = r3.toString();     // Catch: Throwable -> L19
        String[] r11 = (String[]) r7.toArray(new String[0]);     // Catch: Throwable -> L19
        Arrays.toString(r11);     // Catch: Throwable -> L19
        String r12 = r4;
        String[] r13 = r11;
    L23:
        Cursor r14 = r6.query(this.f26006c.jdl(), null, r12, r13, null, null, "priority DESC, create_time DESC", String.valueOf((r15 * r19) * 2));     // Catch: Throwable -> L19
        if (r14 != null) goto L120;
    L96:
        if (r14 == null) goto L145;
        r14.close();     // Catch: Exception -> L99
        return;
    L99:
        return;
    L145:
        return;
    L120:
    L95:
        Cursor r5 = r14;
    L132:
        com.bytedance.qam.qam.qam.qam r16 = this.f26013j;     // Catch: Throwable -> L104
        if (r16 == null) goto L106;
        r16.d(10005);     // Catch: Throwable -> L104
    L106:
        if (r5 == null) goto L146;
        r5.close();     // Catch: Exception -> L114
        return;
    L148:
        return;
    L146:
        return;
    L104:
        th = move-exception;
        if (r5 != null) goto L136;
    L111:
        throw th;
    L136:
        r5.close();     // Catch: Exception -> L115
        goto L111
    L26:
        if (r14.moveToFirst() == true) goto L30;
        toString();     // Catch: Throwable -> L95
        r14.close();     // Catch: Exception -> L112
        return;
    L144:
        return;
    L30:
        int r17 = r14.getColumnIndexOrThrow("data");     // Catch: Throwable -> L95
        int r20 = r14.getColumnIndexOrThrow("data_id");     // Catch: Throwable -> L95
        int r21 = r14.getColumnIndexOrThrow(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);     // Catch: Throwable -> L95
        int r110 = r14.getColumnIndexOrThrow("upload_retry_count");     // Catch: Throwable -> L95
        int r111 = r14.getColumnIndexOrThrow("cypher_type");     // Catch: Throwable -> L95
        ArrayList r112 = new ArrayList();     // Catch: Throwable -> L95
        int r113 = 0;
    L128:
        String r22 = r14.getString(r20);     // Catch: Exception -> L81 Throwable -> L95
        HashSet r114 = this.f26007d;     // Catch: Exception -> L81 Throwable -> L95
        monitor-enter(r114);     // Catch: Exception -> L81 Throwable -> L95
        if (this.f26007d.contains(r22) == false) goto L40;
        monitor-exit(r114);     // Catch: Throwable -> L38
        int r115 = r17;
    L88:
        if (r14.moveToNext() == false) goto L89;
        r17 = r115;
        goto L128
    L89:
        ArrayList r23 = r112;
    L91:
        if (r23.isEmpty() == true) goto L96;
        z(r23, r18, false, null);     // Catch: Throwable -> L95
        goto L96
    L40:
        this.f26007d.add(r22);     // Catch: Throwable -> L38
        monitor-exit(r114);     // Catch: Throwable -> L38
        byte[] r24 = r14.getBlob(r17);     // Catch: Exception -> L81 Throwable -> L95
        int r116 = r14.getInt(r111);     // Catch: Exception -> L81 Throwable -> L95
        com.bytedance.qam.lej.qam r25 = this.f26005b.b().jdl();     // Catch: Exception -> L81 Throwable -> L95
        r115 = r17;
        if (r25 != null) goto L138;
    L56:
        if (r24 != null) goto L65;
        HashSet r26 = this.f26007d;     // Catch: Exception -> L113 Throwable -> L95
        monitor-enter(r26);     // Catch: Exception -> L113 Throwable -> L95
        this.f26007d.remove(r22);     // Catch: Throwable -> L62
        monitor-exit(r26);     // Catch: Throwable -> L62
    L62:
        th = move-exception;
        throw th;     // Catch: Exception -> L113 Throwable -> L95
    L65:
        com.bytedance.qam.qam r27 = this.f26006c.qam(r22, r24, r14.getInt(r21), r14.getInt(r110));     // Catch: Exception -> L113 Throwable -> L95
        if (r27 != null) goto L75;
        HashSet r28 = this.f26007d;     // Catch: Exception -> L113 Throwable -> L95
        monitor-enter(r28);     // Catch: Exception -> L113 Throwable -> L95
        this.f26007d.remove(r22);     // Catch: Throwable -> L72
        monitor-exit(r28);     // Catch: Throwable -> L72
    L72:
        th = move-exception;
        throw th;     // Catch: Exception -> L113 Throwable -> L95
    L75:
        r112.add(r27);     // Catch: Exception -> L113 Throwable -> L95
        if (r112.size() < r15) goto L88;
        z(r112, r18, true, null);     // Catch: Exception -> L113 Throwable -> L95
        r113 = r113 + 1;     // Catch: Exception -> L113 Throwable -> L95
        r23 = new ArrayList();     // Catch: Exception -> L113 Throwable -> L95
        if (r113 >= r19) goto L91;
        r112 = r23;
        goto L88
    L138:
        r24 = r25.nf(r24, r116);     // Catch: Exception -> L113 Throwable -> L95
        com.bytedance.qam.qam.qam.qam r29 = this.f26013j;     // Catch: Exception -> L113 Throwable -> L95
        if (r29 == null) goto L56;
        if (r116 != 1) goto L52;
        if (r24 == null) goto L50;
        int r117 = 15;
    L51:
        r29.d(r117);     // Catch: Exception -> L113 Throwable -> L95
        goto L56
    L50:
        r117 = 16;
        goto L51
    L52:
        if (r24 == null) goto L54;
        int r118 = 7;
    L55:
        r29.d(r118);     // Catch: Exception -> L113 Throwable -> L95
        goto L56
    L54:
        r118 = 8;
    L84:
        com.bytedance.qam.qam.qam.qam r30 = this.f26013j;     // Catch: Throwable -> L95
        if (r30 == null) goto L88;
        r30.d(11);     // Catch: Throwable -> L95
    L38:
        th = move-exception;
        throw th;     // Catch: Exception -> L113 Throwable -> L95
    L81:
        r115 = r17;
        goto L84
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L22:
        r12 = null;
        r13 = null;
    L19:
        r5 = null;
        goto L132
    }

    public final void v(xi r4, com.bytedance.qam.qam r5) {
        String r3 = r5.wc();
        HashSet r6 = this.f26007d;
        monitor-enter(r6);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.f26007d.contains(r3) == false) goto L10;
        monitor-exit(r6);     // Catch: Throwable -> L8
        return;
    L10:
        this.f26007d.add(r3);     // Catch: Throwable -> L8
        monitor-exit(r6);     // Catch: Throwable -> L8
        ArrayList r7 = new ArrayList();
        r7.add(r5);
        w(r4, r7);
    }

    public final void w(xi r3, ArrayList r4) {
        r4.size();
        if (r4.isEmpty() == false) goto L5;
        return;
    L5:
        z(r4, r3, false, new AnonymousClass1(this));
    }
}
