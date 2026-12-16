package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.AabEntity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.DomainCampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.out.Campaign;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public class e extends com.mbridge.msdk.foundation.db.a<Campaign> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static e f53504r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f53505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f53506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f53507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f53508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f53509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f53510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f53511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f53512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f53513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f53514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f53515k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f53516l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f53517m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f53518n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f53519o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f53520p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f53521q;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f53522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f53523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f53524c;

        a(e r3, List r4, String r5) {
            this.f53524c = r3;
            this.f53522a = r4;
            this.f53523b = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r3 = this.f53522a.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            CampaignEx r4 = (CampaignEx) r3.next();
            this.f53524c.a(r4, this.f53523b, 0);
            goto L4
        }
    }

    static {
    }

    protected e(f r3) {
        super(r3);
        this.f53505a = "rid";
        this.f53506b = "lrid";
        this.f53507c = "cid";
        this.f53508d = CampaignEx.JSON_KEY_PLCT;
        this.f53509e = CampaignEx.JSON_KEY_PLCTB;
        this.f53510f = CampaignEx.JSON_KEY_TIMESTAMP;
        this.f53511g = "ridCount";
        this.f53512h = " WHERE ";
        this.f53513i = " AND ";
        this.f53514j = "SELECT ";
        this.f53515k = ProxyConfig.MATCH_ALL_SCHEMES;
        this.f53516l = " FROM ";
        this.f53517m = " AND readyState = '0'";
        this.f53518n = " AND is_bid_campaign = 1";
        this.f53519o = " order by ts ASC";
        this.f53520p = " group by request_id";
        this.f53521q = " group by bid_token";
    }

    public static synchronized e a(f r3) {
        monitor-enter(e.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f53504r != null) goto L9;
        f53504r = new e(r3);     // Catch: Throwable -> L7
    L9:
        e r4 = f53504r;     // Catch: Throwable -> L7
        monitor-exit(e.class);
        return r4;
    }

    public synchronized void b(String r6, List<CampaignEx> r7) {
        monitor-enter(this);
        if (r7 != null) goto L24;
    L22:
        monitor-exit(this);
        return;
    L24:
    L14:
        th = move-exception;
        throw th;
    L5:
        if (r7.size() <= 0) goto L22;
        Iterator<CampaignEx> r8 = r7.iterator();     // Catch: Throwable -> L14
    L7:
        if (r8.hasNext() == false) goto L22;
        CampaignEx r3 = r8.next();     // Catch: Throwable -> L14
        ContentValues r4 = new ContentValues();     // Catch: Throwable -> L14 Exception -> L16
        r4.put("readyState", 0);     // Catch: Throwable -> L14 Exception -> L16
        SQLiteDatabase r5 = getWritableDatabase();     // Catch: Throwable -> L14 Exception -> L16
        if (r5 == null) goto L7;
        r5.update(MBInterstitialActivity.INTENT_CAMAPIGN, r4, "unitid = ? AND id = ? AND request_id = ? ", new String[]{r6, r3.getId(), r3.getRequestId()});     // Catch: Throwable -> L14 Exception -> L16
    L16:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L7;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L14
        goto L7
    }

    public synchronized List<CampaignEx> c(String r4) {
        monitor-enter(this);
        Cursor r5 = getReadableDatabase().rawQuery("SELECT * FROM " + MBInterstitialActivity.INTENT_CAMAPIGN + " WHERE unitid = ? AND readyState = 2", new String[]{r4});     // Catch: Throwable -> L12 Exception -> L14
        if (r5 != null) goto L7;
    L19:
        if (r5 == null) goto L21;
        r5.close();     // Catch: Throwable -> L12 Exception -> L14
    L21:
        monitor-exit(this);
        return null;
    L7:
        if (r5.getCount() <= 0) goto L19;
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L12 Exception -> L14
    L10:
        if (r5.moveToNext() == false) goto L16;
        r3.add(a(r5));     // Catch: Throwable -> L12 Exception -> L14
        goto L10
    L16:
        r5.close();     // Catch: Throwable -> L12 Exception -> L14
        monitor-exit(this);
        return r3;
    L27:
        th = move-exception;
        throw th;
    L12:
        th = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L30;
        q0.b("CampaignDao", th.getLocalizedMessage());     // Catch: Throwable -> L27
    L30:
        return null;
    L14:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L35;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L27
    L35:
        return null;
    }

    public synchronized void d(String r4, String r5) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            monitor-enter(r3)
            android.database.sqlite.SQLiteDatabase r0 = r3.getWritableDatabase()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            if (r0 != 0) goto L9
            monitor-exit(r3)
            return
        L9:
            java.lang.String r0 = "id = ? AND request_id = ? "
            java.lang.String[] r4 = new java.lang.String[]{r4, r5}     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            android.content.ContentValues r5 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r5.<init>()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            java.lang.String r1 = "readyState"
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r5.put(r1, r2)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            android.database.sqlite.SQLiteDatabase r1 = r3.getWritableDatabase()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            java.lang.String r2 = "campaign"
            r1.update(r2, r5, r0, r4)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            goto L38
        L28:
            r4 = move-exception
            goto L3a
        L2a:
            r4 = move-exception
            boolean r5 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch: java.lang.Throwable -> L28
            if (r5 == 0) goto L38
            java.lang.String r4 = r4.getLocalizedMessage()     // Catch: java.lang.Throwable -> L28
            java.lang.String r5 = "CampaignDao"
            com.mbridge.msdk.foundation.tools.q0.b(r5, r4)     // Catch: java.lang.Throwable -> L28
        L38:
            monitor-exit(r3)
            return
        L3a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.e.d(java.lang.String, java.lang.String):void");
    }

    public synchronized void e(String r3, String r4) {
        monitor-enter(this);
        String[] r5 = {r3, r4};     // Catch: Throwable -> L9 Exception -> L11
        if (getWritableDatabase() != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        getWritableDatabase().delete(MBInterstitialActivity.INTENT_CAMAPIGN, "id = ? AND unitid = ? ", r5);     // Catch: Throwable -> L9 Exception -> L11
    L15:
        monitor-exit(this);
        return;
    L11:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L15;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public int f(String r5, String r6) {
        if (TextUtils.isEmpty(r5) == true) goto L5;
        String[] r3 = {r6, r5};
        String r7 = "unitid = ?  AND request_id = ?  AND is_bid_campaign = 1";
    L6:
        String r8 = r7 + " AND readyState = '0'";
        ContentValues r9 = new ContentValues();     // Catch: Exception -> L9
        r9.put("readyState", 2);     // Catch: Exception -> L9
        return getWritableDatabase().update(MBInterstitialActivity.INTENT_CAMAPIGN, r9, r8, r3);
    L9:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L13;
        q0.b("CampaignDao", e.getLocalizedMessage());
    L13:
        return 0;
    L5:
        r3 = new String[]{r6};
        r7 = "unitid = ?  AND is_bid_campaign = 1";
        goto L6
    }

    public synchronized void a(String r3, int r4, int r5) {
        monitor-enter(this);
        String[] r6 = {r3, String.valueOf(r4), String.valueOf(r5)};     // Catch: Throwable -> L9 Exception -> L11
        if (getWritableDatabase() != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        getWritableDatabase().delete(MBInterstitialActivity.INTENT_CAMAPIGN, "unitid = ? AND level = ? AND adSource = ? ", r6);     // Catch: Throwable -> L9 Exception -> L11
    L15:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    L11:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L15;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L9
        goto L15
    }

    public List<String> e(String r7) {
        ArrayList r3 = new ArrayList();
        if (TextUtils.isEmpty(r7) == true) goto L32;
        Cursor r4 = null;
        Object r5 = new Object();     // Catch: Throwable -> L20 Exception -> L22
        monitor-enter(r5);     // Catch: Throwable -> L20 Exception -> L22
        r4 = getReadableDatabase().rawQuery("SELECT local_request_id as lrid FROM " + MBInterstitialActivity.INTENT_CAMAPIGN + " WHERE unitid = ? AND readyState = ?", new String[]{r7, String.valueOf(2)});     // Catch: Throwable -> L26
        monitor-exit(r5);     // Catch: Throwable -> L26
        if (r4 != null) goto L12;
    L24:
        if (r4 == null) goto L32;
    L31:
        r4.close();
        goto L32
    L12:
        if (r4.getCount() <= 0) goto L24;
    L14:
        if (r4.moveToNext() == false) goto L24;
        String r8 = r4.getString(r4.getColumnIndex("lrid"));     // Catch: Throwable -> L20 Exception -> L22
        if (TextUtils.isEmpty(r8) == true) goto L14;
        r3.add(r8);     // Catch: Throwable -> L20 Exception -> L22
    L26:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20 Exception -> L22
    L22:
        e = move-exception;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L20
        if (0 == 0) goto L32;
    L20:
        th = move-exception;
        if (0 == 0) goto L35;
        r4.close();
    L35:
        throw th;
    L32:
        return r3;
    }

    public synchronized void d() {
        monitor-enter(this);
        String[] r3 = {String.valueOf(System.currentTimeMillis() - 3600000)};     // Catch: Throwable -> L7 Exception -> L9
        if (getWritableDatabase() == null) goto L13;
        getWritableDatabase().delete(MBInterstitialActivity.INTENT_CAMAPIGN, "ts< ? AND ts>0", r3);     // Catch: Throwable -> L7 Exception -> L9
    L13:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    L9:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L13;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L7
        goto L13
    }

    public synchronized void a(String r3, int r4, int r5, boolean r6) {
        monitor-enter(this);
        String r7 = "unitid = ? AND level = ? AND adSource = ?  AND is_bid_campaign = ? ";     // Catch: Throwable -> L9 Exception -> L11
        String[] r8 = {r3, String.valueOf(r4), String.valueOf(r5), String.valueOf(r6 ? 1 : 0)};     // Catch: Throwable -> L9 Exception -> L11
        if (getWritableDatabase() != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        getWritableDatabase().delete(MBInterstitialActivity.INTENT_CAMAPIGN, r7, r8);     // Catch: Throwable -> L9 Exception -> L11
    L15:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    L11:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L15;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L9
        goto L15
    }

    public ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.c> f(String r11) {
        String[] r12 = {r11};
        String r3 = "SELECT request_id as rid, id as cid, plct as plct, plctb as plctb, ts as timestamp FROM campaign" + ((" WHERE unitid = ? AND level = 0 AND adSource = 1 AND is_bid_campaign = 1") + " AND readyState = '0'");
        ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.c> r4 = new ConcurrentHashMap();
        Cursor r5 = null;
        Object r6 = new Object();     // Catch: Throwable -> L19 Exception -> L21
        monitor-enter(r6);     // Catch: Throwable -> L19 Exception -> L21
        r5 = getReadableDatabase().rawQuery(r3, r12);     // Catch: Throwable -> L27
        monitor-exit(r6);     // Catch: Throwable -> L27
        if (r5 != null) goto L9;
    L25:
        if (r5 != null) goto L34;
    L35:
        return r4;
    L34:
        r5.close();
        goto L35
    L9:
        if (r5.getCount() <= 0) goto L25;
    L11:
        if (r5.moveToNext() == false) goto L25;
        String r13 = r5.getString(r5.getColumnIndex("rid"));     // Catch: Throwable -> L19 Exception -> L21
        String r7 = r5.getString(r5.getColumnIndex("cid"));     // Catch: Throwable -> L19 Exception -> L21
        long r8 = r5.getLong(r5.getColumnIndex(CampaignEx.JSON_KEY_PLCT));     // Catch: Throwable -> L19 Exception -> L21
        long r9 = r5.getLong(r5.getColumnIndex(CampaignEx.JSON_KEY_PLCTB));     // Catch: Throwable -> L19 Exception -> L21
        long r10 = r5.getLong(r5.getColumnIndex(CampaignEx.JSON_KEY_TIMESTAMP));     // Catch: Throwable -> L19 Exception -> L21
        if (r4.containsKey(r13) == true) goto L14;
        com.mbridge.msdk.foundation.entity.c r14 = new com.mbridge.msdk.foundation.entity.c();     // Catch: Throwable -> L19 Exception -> L21
        r14.a(r13);     // Catch: Throwable -> L19 Exception -> L21
        r14.a(r8);     // Catch: Throwable -> L19 Exception -> L21
        r14.b(r9);     // Catch: Throwable -> L19 Exception -> L21
        r14.c(r10);     // Catch: Throwable -> L19 Exception -> L21
        ArrayList r15 = new ArrayList();     // Catch: Throwable -> L19 Exception -> L21
        r15.add(r7);     // Catch: Throwable -> L19 Exception -> L21
        r14.a(r15);     // Catch: Throwable -> L19 Exception -> L21
        r4.put(r13, r14);     // Catch: Throwable -> L19 Exception -> L21
        goto L11
    L14:
        com.mbridge.msdk.foundation.entity.c r16 = r4.get(r13);     // Catch: Throwable -> L19 Exception -> L21
        if (r16 == null) goto L11;
        r16.a(r13);     // Catch: Throwable -> L19 Exception -> L21
        r16.a(r8);     // Catch: Throwable -> L19 Exception -> L21
        r16.b(r9);     // Catch: Throwable -> L19 Exception -> L21
        r16.c(r10);     // Catch: Throwable -> L19 Exception -> L21
        if (r16.c() == null) goto L11;
        r16.c().add(r7);     // Catch: Throwable -> L19 Exception -> L21
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19 Exception -> L21
    L19:
        th = move-exception;
        if (0 == 0) goto L38;
        r5.close();
    L38:
        throw th;
    L21:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L33;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L19
    L33:
        if (0 == 0) goto L35;
        goto L34
    }

    public synchronized void b(String r4) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r4) == false) goto L21;
        monitor-exit(this);
        return;
    L21:
        String[] r5 = {r4};     // Catch: Throwable -> L11 Exception -> L13
        SQLiteDatabase r3 = getWritableDatabase();     // Catch: Throwable -> L11 Exception -> L13
        if (r3 == null) goto L17;
        r3.delete(MBInterstitialActivity.INTENT_CAMAPIGN, "unitid = ? AND readyState = 2", r5);     // Catch: Throwable -> L11 Exception -> L13
    L17:
        monitor-exit(this);
        return;
    L13:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L17;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L11
        goto L17
    }

    public synchronized void c(String r4, String r5) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            monitor-enter(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            if (r0 == 0) goto L9
            monitor-exit(r3)
            return
        L9:
            java.lang.String r0 = ""
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r1.<init>()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            boolean r2 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            if (r2 != 0) goto L20
            java.lang.String r0 = "unitid = ? AND "
            r1.add(r4)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            goto L20
        L1c:
            r4 = move-exception
            goto L7a
        L1e:
            r4 = move-exception
            goto L6f
        L20:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r4.<init>()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r4.append(r0)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.lang.String r0 = "n_local_request_id"
            r4.append(r0)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.lang.String r0 = " = ? AND "
            r4.append(r0)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.lang.String r0 = "bid_token"
            r4.append(r0)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.lang.String r0 = " IS NOT NULL AND "
            r4.append(r0)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.lang.String r0 = "n_local_request_id"
            r4.append(r0)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.lang.String r0 = " IS NOT NULL"
            r4.append(r0)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r1.add(r5)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            android.content.ContentValues r5 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r5.<init>()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.lang.String r0 = "readyState"
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r5.put(r0, r2)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.lang.Object[] r0 = r1.toArray(r0)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.lang.String[] r0 = (java.lang.String[]) r0     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            android.database.sqlite.SQLiteDatabase r1 = r3.getWritableDatabase()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.lang.String r2 = "campaign"
            r1.update(r2, r5, r4, r0)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            goto L78
        L6f:
            java.lang.String r4 = r4.getLocalizedMessage()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r5 = "CampaignDao"
            com.mbridge.msdk.foundation.tools.q0.b(r5, r4)     // Catch: java.lang.Throwable -> L1c
        L78:
            monitor-exit(r3)
            return
        L7a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1c
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.e.c(java.lang.String, java.lang.String):void");
    }

    public List<com.mbridge.msdk.foundation.entity.c> d(String r11) {
        ArrayList r3 = new ArrayList();
        if (TextUtils.isEmpty(r11) == true) goto L37;
        String r4 = "SELECT request_id as rid ,count(*) as ridCount ,vcn,token_r,bid_token,local_request_id,ts as timestamp FROM campaign" + ((((" WHERE unitid = ? AND level = 0 AND adSource = 1 AND is_bid_campaign = 1") + " AND readyState = '0'") + " group by request_id") + " order by ts ASC");
        String[] r12 = {r11};
        Cursor r5 = null;
        Object r6 = new Object();     // Catch: Throwable -> L21 Exception -> L23
        monitor-enter(r6);     // Catch: Throwable -> L21 Exception -> L23
        r5 = getReadableDatabase().rawQuery(r4, r12);     // Catch: Throwable -> L29
        monitor-exit(r6);     // Catch: Throwable -> L29
        if (r5 != null) goto L12;
    L27:
        if (r5 == null) goto L37;
    L36:
        r5.close();
        goto L37
    L12:
        if (r5.getCount() <= 0) goto L27;
    L14:
        if (r5.moveToNext() == false) goto L27;
        com.mbridge.msdk.foundation.entity.c r13 = new com.mbridge.msdk.foundation.entity.c();     // Catch: Throwable -> L21 Exception -> L23
        String r7 = r5.getString(r5.getColumnIndex("rid"));     // Catch: Throwable -> L21 Exception -> L23
        if (TextUtils.isEmpty(r7) == true) goto L14;
        String r8 = r5.getString(r5.getColumnIndex("local_request_id"));     // Catch: Throwable -> L21 Exception -> L23
        String r9 = r5.getString(r5.getColumnIndex("bid_token"));     // Catch: Throwable -> L21 Exception -> L23
        int r10 = r5.getInt(r5.getColumnIndex("ridCount"));     // Catch: Throwable -> L21 Exception -> L23
        int r14 = r5.getInt(r5.getColumnIndex("token_r"));     // Catch: Throwable -> L21 Exception -> L23
        long r15 = r5.getLong(r5.getColumnIndex(CampaignEx.JSON_KEY_TIMESTAMP));     // Catch: Throwable -> L21 Exception -> L23
        int r16 = r5.getInt(r5.getColumnIndex("vcn"));     // Catch: Throwable -> L21 Exception -> L23
        r13.a(r7);     // Catch: Throwable -> L21 Exception -> L23
        r13.a(r10);     // Catch: Throwable -> L21 Exception -> L23
        r13.c(r15);     // Catch: Throwable -> L21 Exception -> L23
        r13.b(r14);     // Catch: Throwable -> L21 Exception -> L23
        r13.c(r16);     // Catch: Throwable -> L21 Exception -> L23
        r13.c(r8);     // Catch: Throwable -> L21 Exception -> L23
        if (TextUtils.isEmpty(r9) == true) goto L25;
        r13.b(r9);     // Catch: Throwable -> L21 Exception -> L23
    L25:
        r3.add(r13);     // Catch: Throwable -> L21 Exception -> L23
    L29:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21 Exception -> L23
    L21:
        th = move-exception;
        if (0 == 0) goto L40;
        r5.close();
    L40:
        throw th;
    L23:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L35;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L21
    L35:
        if (0 != 0) goto L36;
    L37:
        return r3;
    }

    public synchronized void a(String r6, List<CampaignEx> r7) {
        monitor-enter(this);
        if (r7 != null) goto L28;
    L26:
        monitor-exit(this);
        return;
    L28:
    L12:
        th = move-exception;
        throw th;
    L5:
        if (r7.size() <= 0) goto L26;
        Iterator<CampaignEx> r8 = r7.iterator();     // Catch: Throwable -> L12
    L7:
        if (r8.hasNext() == false) goto L26;
        CampaignEx r3 = r8.next();     // Catch: Throwable -> L12
        ContentValues r4 = new ContentValues();     // Catch: Throwable -> L12
        r4.put("readyState", 2);     // Catch: Throwable -> L12
        String r5 = "id = ? AND unitid = ? AND request_id = ?  AND is_bid_campaign = ? ";     // Catch: Throwable -> L12
        String r9 = r3.getId();     // Catch: Throwable -> L12
        String r10 = r3.getRequestId();     // Catch: Throwable -> L12
        if (r3.isBidCampaign() == false) goto L14;
        String r11 = "1";
    L15:
        String[] r12 = {r9, r6, r10, r11};     // Catch: Throwable -> L12
        SQLiteDatabase r13 = getWritableDatabase();     // Catch: Throwable -> L12 SQLException -> L20
        if (r13 == null) goto L7;
        r13.update(MBInterstitialActivity.INTENT_CAMAPIGN, r4, r5, r12);     // Catch: Throwable -> L12 SQLException -> L20
    L20:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L7;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L12
        goto L7
    L14:
        r11 = "0";
        goto L15
    }

    public synchronized void b(List<CampaignEx> r6, String r7) {
        monitor-enter(this);
        if (r6 != null) goto L26;
    L22:
        monitor-exit(this);
        return;
    L26:
    L14:
        th = move-exception;
        throw th;
    L5:
        if (r6.size() <= 0) goto L22;
        Iterator<CampaignEx> r8 = r6.iterator();     // Catch: Throwable -> L14
    L7:
        if (r8.hasNext() == false) goto L22;
        CampaignEx r3 = r8.next();     // Catch: Throwable -> L14
        String[] r4 = {r7, r3.getId(), r3.getRequestId()};     // Catch: Throwable -> L14 SQLException -> L16
        ContentValues r5 = new ContentValues();     // Catch: Throwable -> L14 SQLException -> L16
        r5.put("readyState", 2);     // Catch: Throwable -> L14 SQLException -> L16
        SQLiteDatabase r9 = getWritableDatabase();     // Catch: Throwable -> L14 SQLException -> L16
        if (r9 == null) goto L7;
        r9.update(MBInterstitialActivity.INTENT_CAMAPIGN, r5, "unitid = ? AND id = ? AND request_id = ? ", r4);     // Catch: Throwable -> L14 SQLException -> L16
    L16:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L7;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L14
        goto L7
    }

    public synchronized void a(String r3, CampaignEx r4, boolean r5, String r6) {
        monitor-enter(this);
        StringBuilder r7 = new StringBuilder();     // Catch: Throwable -> L8 SQLException -> L10
        if (r4 == null) goto L6;
    L12:
        if (r4 != null) goto L14;
    L16:
        ArrayList r8 = new ArrayList();     // Catch: Throwable -> L8 SQLException -> L10
        r8.add(r3);     // Catch: Throwable -> L8 SQLException -> L10
        if (r4 != null) goto L19;
    L21:
        r8.add(r6);     // Catch: Throwable -> L8 SQLException -> L10
    L23:
        if (TextUtils.isEmpty(r7) == false) goto L25;
    L35:
        monitor-exit(this);
        return;
    L25:
        if (s0.a().a("c_n_c_s", true) == false) goto L27;
        r7.append(" AND readyState");     // Catch: Throwable -> L8 SQLException -> L10
        r7.append(" != 0");     // Catch: Throwable -> L8 SQLException -> L10
    L27:
        if (r5 == false) goto L29;
        r7.append(" AND is_bid_campaign = 1");     // Catch: Throwable -> L8 SQLException -> L10
    L30:
        ContentValues r9 = new ContentValues();     // Catch: Throwable -> L8 SQLException -> L10
        r9.put("readyState", 2);     // Catch: Throwable -> L8 SQLException -> L10
        SQLiteDatabase r10 = getWritableDatabase();     // Catch: Throwable -> L8 SQLException -> L10
        String[] r11 = (String[]) r8.toArray(new String[0]);     // Catch: Throwable -> L8 SQLException -> L10
        if (r10 == null) goto L35;
        r10.update(MBInterstitialActivity.INTENT_CAMAPIGN, r9, r7.toString(), r11);     // Catch: Throwable -> L8 SQLException -> L10
    L29:
        r7.append(" AND is_bid_campaign = 0");     // Catch: Throwable -> L8 SQLException -> L10
        goto L30
    L19:
        if (r4.getLoadTimeoutState() != 0) goto L21;
        r8.add(String.valueOf(r4.getId()));     // Catch: Throwable -> L8 SQLException -> L10
        r8.add(r4.getRequestId());     // Catch: Throwable -> L8 SQLException -> L10
        goto L23
    L14:
        if (r4.getLoadTimeoutState() != 0) goto L16;
        r7.append("unitid");     // Catch: Throwable -> L8 SQLException -> L10
        r7.append(" = ? AND ");     // Catch: Throwable -> L8 SQLException -> L10
        r7.append("id");     // Catch: Throwable -> L8 SQLException -> L10
        r7.append(" = ? AND ");     // Catch: Throwable -> L8 SQLException -> L10
        r7.append("request_id");     // Catch: Throwable -> L8 SQLException -> L10
        r7.append(" = ?");     // Catch: Throwable -> L8 SQLException -> L10
        goto L16
    L6:
        if (TextUtils.isEmpty(r6) == true) goto L12;
        r7.append("unitid");     // Catch: Throwable -> L8 SQLException -> L10
        r7.append(" = ? AND ");     // Catch: Throwable -> L8 SQLException -> L10
        r7.append("request_id");     // Catch: Throwable -> L8 SQLException -> L10
        r7.append(" = ?");     // Catch: Throwable -> L8 SQLException -> L10
    L10:
        e = move-exception;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void b(long r5, String r7) {
        monitor-enter(this);
        long r3 = System.currentTimeMillis();     // Catch: Throwable -> L7 Exception -> L9
        String r6 = "(plctb>0 and (plctb* 1000+ts)< " + r3 + " ) or (" + CampaignEx.JSON_KEY_PLCTB + "<=0 and ts< " + (r3 - r5) + " ) and unitid=?";     // Catch: Throwable -> L7 Exception -> L9
        String[] r8 = {r7};     // Catch: Throwable -> L7 Exception -> L9
        if (getWritableDatabase() == null) goto L13;
        getWritableDatabase().delete(MBInterstitialActivity.INTENT_CAMAPIGN, r6, r8);     // Catch: Throwable -> L7 Exception -> L9
    L13:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    L9:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L13;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L7
        goto L13
    }

    public synchronized List<CampaignEx> b(String r3, int r4, int r5, int r6) {
        monitor-enter(this);
        ArrayList r7 = new ArrayList();     // Catch: Throwable -> L6
        r7.add(r3);     // Catch: Throwable -> L6
        r7.add(String.valueOf(r5));     // Catch: Throwable -> L6
        r7.add(String.valueOf(r6));     // Catch: Throwable -> L6
        String r8 = "";
        if (r4 <= 0) goto L8;
        r8 = " LIMIT ?";
        r7.add(String.valueOf(r4));     // Catch: Throwable -> L6
    L8:
        List<CampaignEx> r9 = a("SELECT * FROM campaign WHERE unitid = ? AND level = ? AND adSource = ?" + r8, (String[]) r7.toArray(new String[0]));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r9;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void a(String r3, List<CampaignEx> r4, boolean r5) {
        monitor-enter(this);
        if (r4 != null) goto L15;
    L13:
        monitor-exit(this);
        return;
    L15:
    L10:
        th = move-exception;
        throw th;
    L5:
        if (r4.size() <= 0) goto L13;
        Iterator<CampaignEx> r6 = r4.iterator();     // Catch: Throwable -> L10
    L8:
        if (r6.hasNext() == false) goto L13;
        CampaignEx r7 = r6.next();     // Catch: Throwable -> L10
        a(r3, r7, r5, r7.getRequestId());     // Catch: Throwable -> L10
        goto L8
    }

    public synchronized void b(String r4, String r5) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            monitor-enter(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            if (r0 == 0) goto L9
            monitor-exit(r3)
            return
        L9:
            java.lang.String r0 = "unitid = ?"
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r1.<init>()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r1.add(r4)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            boolean r4 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            if (r4 != 0) goto L32
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r4.<init>()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r4.append(r0)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.lang.String r0 = " AND bid_token != ?"
            r4.append(r0)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r1.add(r5)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            goto L32
        L2e:
            r4 = move-exception
            goto L85
        L30:
            r4 = move-exception
            goto L76
        L32:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r4.<init>()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r4.append(r0)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.lang.String r5 = " AND is_bid_campaign = 1"
            r4.append(r5)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r5.<init>()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r5.append(r4)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.lang.String r4 = " AND bid_token IS NOT NULL"
            r5.append(r4)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            android.content.ContentValues r5 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r5.<init>()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.lang.String r0 = "readyState"
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r5.put(r0, r2)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.lang.Object[] r0 = r1.toArray(r0)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.lang.String[] r0 = (java.lang.String[]) r0     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            android.database.sqlite.SQLiteDatabase r1 = r3.getWritableDatabase()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.lang.String r2 = "campaign"
            r1.update(r2, r5, r4, r0)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            goto L83
        L76:
            boolean r5 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch: java.lang.Throwable -> L2e
            if (r5 == 0) goto L83
            java.lang.String r4 = r4.getLocalizedMessage()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r5 = "CampaignDao"
            com.mbridge.msdk.foundation.tools.q0.b(r5, r4)     // Catch: java.lang.Throwable -> L2e
        L83:
            monitor-exit(r3)
            return
        L85:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2e
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.e.b(java.lang.String, java.lang.String):void");
    }

    public synchronized void a(String r6, List<CampaignEx> r7, String r8, int r9) {
        monitor-enter(this);
    L29:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r6) == true) goto L31;
        if (r7 == null) goto L31;
        if (r7.size() <= 0) goto L31;
        if (TextUtils.isEmpty(r8) == true) goto L31;
        SQLiteDatabase r3 = getWritableDatabase();     // Catch: Throwable -> L29
        if (r3 != null) goto L36;
        monitor-exit(this);
        return;
    L36:
        Iterator<CampaignEx> r10 = r7.iterator();     // Catch: Throwable -> L21 Exception -> L23
    L16:
        if (r10.hasNext() == false) goto L31;
        CampaignEx r4 = r10.next();     // Catch: Throwable -> L21 Exception -> L23
        if (r4 == null) goto L16;
        String[] r5 = {r6, r4.getId(), r4.getRequestId()};     // Catch: Throwable -> L21 Exception -> L23
        ContentValues r11 = new ContentValues();     // Catch: Throwable -> L21 Exception -> L23
        r11.put(r8, Integer.valueOf(r9));     // Catch: Throwable -> L21 Exception -> L23
        r3.update(MBInterstitialActivity.INTENT_CAMAPIGN, r11, "unitid = ? AND id = ? AND request_id = ? ", r5);     // Catch: Throwable -> L21 Exception -> L23
    L23:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L31;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    L31:
        monitor-exit(this);
    }

    public synchronized void a(String r6, List<CampaignEx> r7, List<CampaignEx> r8, boolean r9) {
        monitor-enter(this);
    L55:
        th = move-exception;
        throw th;
    L4:
        if (getWritableDatabase() != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        if (r7 != null) goto L65;
    L29:
        if (r8 != null) goto L31;
    L57:
        monitor-exit(this);
        return;
    L31:
        if (r8.size() <= 0) goto L57;
        Iterator<CampaignEx> r10 = r8.iterator();     // Catch: Throwable -> L17 Exception -> L27
    L33:
        if (r10.hasNext() == false) goto L57;
        CampaignEx r11 = r10.next();     // Catch: Throwable -> L17 Exception -> L27
        if (r11.getLoadTimeoutState() != 0) goto L33;
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L17 Exception -> L27 SQLException -> L41
        r3.append("unitid");     // Catch: Throwable -> L17 Exception -> L27 SQLException -> L41
        r3.append(" = ? AND ");     // Catch: Throwable -> L17 Exception -> L27 SQLException -> L41
        r3.append("id");     // Catch: Throwable -> L17 Exception -> L27 SQLException -> L41
        r3.append(" = ? AND ");     // Catch: Throwable -> L17 Exception -> L27 SQLException -> L41
        r3.append("request_id");     // Catch: Throwable -> L17 Exception -> L27 SQLException -> L41
        r3.append(" = ? ");     // Catch: Throwable -> L17 Exception -> L27 SQLException -> L41
        String[] r12 = {r6, r11.getId(), r11.getRequestId()};     // Catch: Throwable -> L17 Exception -> L27 SQLException -> L41
        if (r9 == false) goto L43;
        r3.append(" AND is_bid_campaign = 1");     // Catch: Throwable -> L17 Exception -> L27 SQLException -> L41
    L44:
        ContentValues r4 = new ContentValues();     // Catch: Throwable -> L17 Exception -> L27 SQLException -> L41
        r4.put("readyState", 2);     // Catch: Throwable -> L17 Exception -> L27 SQLException -> L41
        getWritableDatabase().update(MBInterstitialActivity.INTENT_CAMAPIGN, r4, r3.toString(), r12);     // Catch: Throwable -> L17 Exception -> L27 SQLException -> L41
        goto L33
    L43:
        r3.append(" AND is_bid_campaign = 0");     // Catch: Throwable -> L17 Exception -> L27 SQLException -> L41
    L41:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L33;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L17 Exception -> L27
        goto L33
    L27:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L57;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L55
    L65:
        if (r7.size() <= 0) goto L29;
        Iterator<CampaignEx> r13 = r7.iterator();     // Catch: Throwable -> L17 Exception -> L27
    L12:
        if (r13.hasNext() == false) goto L29;
        CampaignEx r5 = r13.next();     // Catch: Throwable -> L17 Exception -> L27
        ContentValues r14 = new ContentValues();     // Catch: Throwable -> L17 Exception -> L19
        r14.put("readyState", 0);     // Catch: Throwable -> L17 Exception -> L19
        String[] r15 = {r6, r5.getId(), r5.getRequestId()};     // Catch: Throwable -> L17 Exception -> L19
        if (r9 == false) goto L21;
        String r16 = "unitid = ? AND id = ? AND request_id = ?  AND is_bid_campaign = 1";     // Catch: Throwable -> L17 Exception -> L19
    L22:
        getWritableDatabase().update(MBInterstitialActivity.INTENT_CAMAPIGN, r14, r16, r15);     // Catch: Throwable -> L17 Exception -> L19
        goto L12
    L21:
        r16 = "unitid = ? AND id = ? AND request_id = ?  AND is_bid_campaign = 0";     // Catch: Throwable -> L17 Exception -> L19
    L19:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L12;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L17 Exception -> L27
        goto L12
    }

    public List<CampaignEx> b(String r4, int r5, boolean r6) {
        Cursor r3 = null;
        ArrayList r7 = null;
        r7 = null;
        if (r6 == false) goto L9;
        String r8 = "placement_id = ? AND ad_type = ? ";
        String[] r9 = {r4, String.valueOf(r5)};     // Catch: Throwable -> L5 Exception -> L7
    L10:
        Cursor r10 = getReadableDatabase().rawQuery("SELECT * FROM campaign WHERE " + r8, r9);     // Catch: Throwable -> L5 Exception -> L7
        if (r10 != null) goto L39;
    L27:
        if (r10 != null) goto L34;
        return r7;
    L34:
        r10.close();
        return r7;
    L39:
    L19:
        th = move-exception;
        r3 = r10;
        th = th;
    L36:
        if (r3 == null) goto L38;
        r3.close();
    L38:
        throw th;
    L25:
        e = move-exception;
        Cursor r11 = r10;
        e = e;
    L30:
        r3 = r11;
        ArrayList r12 = null;
        Exception e3 = e;
    L31:
        q0.b("CampaignDao", e3.getLocalizedMessage());     // Catch: Throwable -> L5
        if (r3 == null) goto L48;
        r10 = r3;
        r7 = r12;
        goto L34
    L48:
        return r12;
    L13:
        if (r10.getCount() <= 0) goto L27;
        r12 = new ArrayList();     // Catch: Throwable -> L19 Exception -> L25
    L42:
    L21:
        e3 = e;
        r3 = r10;
        goto L31
    L16:
        if (r10.moveToNext() == false) goto L23;
        r12.add(a(r10));     // Catch: Throwable -> L19 Exception -> L21
    L23:
        r7 = r12;
        goto L27
    L9:
        r8 = "ad_type = ? ";
        r9 = new String[]{String.valueOf(r5)};     // Catch: Throwable -> L5 Exception -> L7
    L5:
        th = th;
    L7:
        e = e;
        r11 = null;
        goto L30
    }

    public synchronized void a(String r6, List<CampaignEx> r7, String r8) {
        monitor-enter(this);
        if (r7 != null) goto L26;
    L22:
        monitor-exit(this);
        return;
    L26:
    L14:
        th = move-exception;
        throw th;
    L5:
        if (r7.size() <= 0) goto L22;
        Iterator<CampaignEx> r9 = r7.iterator();     // Catch: Throwable -> L14
    L7:
        if (r9.hasNext() == false) goto L22;
        CampaignEx r3 = r9.next();     // Catch: Throwable -> L14
        ContentValues r4 = new ContentValues();     // Catch: Throwable -> L14 Exception -> L16
        r4.put("local_request_id", r8);     // Catch: Throwable -> L14 Exception -> L16
        SQLiteDatabase r5 = getWritableDatabase();     // Catch: Throwable -> L14 Exception -> L16
        if (r5 == null) goto L7;
        r5.update(MBInterstitialActivity.INTENT_CAMAPIGN, r4, "unitid = ? AND id = ? AND request_id = ? ", new String[]{r6, r3.getId(), r3.getRequestId()});     // Catch: Throwable -> L14 Exception -> L16
    L16:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L7;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L14
        goto L7
    }

    public synchronized void a(String r3, String r4, boolean r5, String r6) {
        monitor-enter(this);
        if (r5 == false) goto L10;
        String r7 = "1";
    L24:
        String[] r8 = {r3, r4, r7, r6};     // Catch: Throwable -> L6 Exception -> L8
        if (getWritableDatabase() != null) goto L15;
        monitor-exit(this);
        return;
    L15:
        ContentValues r9 = new ContentValues();     // Catch: Throwable -> L6 Exception -> L8
        r9.put("readyState", 2);     // Catch: Throwable -> L6 Exception -> L8
        getWritableDatabase().update(MBInterstitialActivity.INTENT_CAMAPIGN, r9, "id = ? AND unitid = ? AND is_bid_campaign = ? AND request_id = ? ", r8);     // Catch: Throwable -> L6 Exception -> L8
    L20:
        monitor-exit(this);
        return;
    L8:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L20;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    L10:
        r7 = "0";
        goto L24
    }

    public synchronized void a(String r3, String r4, String r5) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            monitor-enter(r1)
            android.database.sqlite.SQLiteDatabase r0 = r1.getWritableDatabase()     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            if (r0 != 0) goto L9
            monitor-exit(r1)
            return
        L9:
            java.lang.String r0 = "unitid = ? AND (local_request_id = ?  OR local_request_id = ? )"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4}     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            android.database.sqlite.SQLiteDatabase r3 = r1.getWritableDatabase()     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            java.lang.String r4 = "campaign"
            r3.delete(r4, r0, r2)     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            goto L29
        L19:
            r2 = move-exception
            goto L2b
        L1b:
            r2 = move-exception
            boolean r3 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch: java.lang.Throwable -> L19
            if (r3 == 0) goto L29
            java.lang.String r2 = r2.getLocalizedMessage()     // Catch: java.lang.Throwable -> L19
            java.lang.String r3 = "CampaignDao"
            com.mbridge.msdk.foundation.tools.q0.b(r3, r2)     // Catch: java.lang.Throwable -> L19
        L29:
            monitor-exit(r1)
            return
        L2b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.e.a(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public synchronized void a(String r3, String r4, int r5, int r6, boolean r7) {
        monitor-enter(this);
        String[] r8 = {r3, r4, String.valueOf(r5), String.valueOf(r6)};     // Catch: Throwable -> L6 Exception -> L8
        if (r7 == false) goto L10;
        String r9 = "id = ? AND unitid = ? AND level = ? AND adSource = ?  AND is_bid_campaign = 1";     // Catch: Throwable -> L6 Exception -> L8
    L12:
        if (getWritableDatabase() != null) goto L15;
        monitor-exit(this);
        return;
    L15:
        getWritableDatabase().delete(MBInterstitialActivity.INTENT_CAMAPIGN, r9, r8);     // Catch: Throwable -> L6 Exception -> L8
    L20:
        monitor-exit(this);
        return;
    L10:
        r9 = "id = ? AND unitid = ? AND level = ? AND adSource = ?  AND is_bid_campaign = 0";     // Catch: Throwable -> L6 Exception -> L8
    L6:
        th = move-exception;
        throw th;
    L8:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L20;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L6
        goto L20
    }

    public synchronized void a(String r4) {
        monitor-enter(this);
        String[] r5 = {r4};     // Catch: Throwable -> L9 Exception -> L11
        if (getWritableDatabase() != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        getWritableDatabase().delete(MBInterstitialActivity.INTENT_CAMAPIGN, "unitid = ? ", r5);     // Catch: Throwable -> L9 Exception -> L11
    L15:
        monitor-exit(this);
        return;
    L11:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L15;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized void a(String r3, int r4, boolean r5) {
        monitor-enter(this);
        if (r5 == false) goto L9;
        String r6 = "placement_id = ? AND ad_type = ? ";
        String[] r7 = {r3, String.valueOf(r4)};     // Catch: Throwable -> L5 Exception -> L7
    L11:
        if (getWritableDatabase() != null) goto L14;
        monitor-exit(this);
        return;
    L14:
        getWritableDatabase().delete(MBInterstitialActivity.INTENT_CAMAPIGN, r6, r7);     // Catch: Throwable -> L5 Exception -> L7
    L19:
        monitor-exit(this);
        return;
    L9:
        r6 = "ad_type = " + r4;     // Catch: Throwable -> L5 Exception -> L7
        r7 = new String[]{String.valueOf(r4)};     // Catch: Throwable -> L5 Exception -> L7
    L7:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L19;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        throw th;
    }

    public synchronized void a(long r3, String r5) {
        monitor-enter(this);
        String[] r4 = {String.valueOf(System.currentTimeMillis() - r3), r5};     // Catch: Throwable -> L7 Exception -> L9
        if (getWritableDatabase() == null) goto L13;
        getWritableDatabase().delete(MBInterstitialActivity.INTENT_CAMAPIGN, "ts< ? and unitid= ? ", r4);     // Catch: Throwable -> L7 Exception -> L9
    L13:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    L9:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L13;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L7
        goto L13
    }

    public synchronized void a(List<CampaignEx> r3, String r4, String r5, int r6) {
        monitor-enter(this);
        if (r3 != null) goto L24;
    L22:
        monitor-exit(this);
        return;
    L24:
    L16:
        th = move-exception;
        throw th;
    L5:
        if (r3.size() == 0) goto L22;
        if (getWritableDatabase() != null) goto L11;
        monitor-exit(this);
        return;
    L11:
        Iterator<CampaignEx> r7 = r3.iterator();     // Catch: Throwable -> L16
    L13:
        if (r7.hasNext() == false) goto L18;
        a(r7.next(), r4, r5, r6);     // Catch: Throwable -> L16
        goto L13
    L18:
        monitor-exit(this);
    }

    public synchronized long a(CampaignEx r6, String r7, String r8, int r9) {
        monitor-enter(this);
        if (r6 != null) goto L47;
        monitor-exit(this);
        return 0;
    L47:
    L20:
        th = move-exception;
        throw th;
    L22:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L44;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L20
    L44:
        return -1;
    L9:
        if (getWritableDatabase() != null) goto L12;
        monitor-exit(this);
        return -1;
    L12:
        ContentValues r10 = new ContentValues();     // Catch: Throwable -> L20 Exception -> L22
        if (r6.getPv_urls() != null) goto L15;
    L25:
        r10.put("id", r6.getId());     // Catch: Throwable -> L20 Exception -> L22
        if (TextUtils.isEmpty(r7) == false) goto L28;
        r7 = "";
    L28:
        r10.put("placement_id", r7);     // Catch: Throwable -> L20 Exception -> L22
        r10.put("unitid", r8);     // Catch: Throwable -> L20 Exception -> L22
        r10.put("tab", Integer.valueOf(r6.getTab()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("package_name", r6.getPackageName());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, r6.getAppName());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("app_desc", r6.getAppDesc());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_APP_SIZE, r6.getSize());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_IMAGE_SIZE, r6.getImageSize());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_ICON_URL, r6.getIconUrl());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_IMAGE_URL, r6.getImageUrl());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_IMPRESSION_URL, r6.getImpressionURL());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_NOTICE_URL, r6.getNoticeUrl());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(DownloadModel.DOWNLOAD_URL, r6.getClickURL());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_WITHOUT_INSTALL_CHECK, Integer.valueOf(r6.getWtick()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("deeplink_url", r6.getDeepLinkURL());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_USER_ACTIVATION, Boolean.toString(r6.getUserActivation()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("only_impression", r6.getOnlyImpressionURL());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_C_I, r6.getNetAddress());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_ACTIVITY_CHECK_SWITCH, Integer.valueOf(r6.getAc_s()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, r6.getAc());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("ts", Long.valueOf(r6.getTimestamp()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("template", Integer.valueOf(r6.getTemplate()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_CLICK_MODE, r6.getClick_mode());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_LANDING_TYPE, r6.getLandingType());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_LINK_TYPE, Integer.valueOf(r6.getLinkType()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("star", Double.valueOf(r6.getRating()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("cti", Integer.valueOf(r6.getClickInterval()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("level", Integer.valueOf(r6.getCacheLevel()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("adSource", Integer.valueOf(r6.getType()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("ad_call", r6.getAdCall());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("fc_a", Integer.valueOf(r6.getFca()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("fc_b", Integer.valueOf(r6.getFcb()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_AD_URL_LIST, r6.getAd_url_list());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_VIDEO_URL, r6.getVideoUrlEncode());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_VIDEO_SIZE, Integer.valueOf(r6.getVideoSize()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_VIDEO_LENGTHL, Integer.valueOf(r6.getVideoLength()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, r6.getVideoResolution());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_ENDCARD_CLICK, Integer.valueOf(r6.getEndcard_click_result()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_WATCH_MILE, Integer.valueOf(r6.getWatchMile()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("advImp", r6.getAdvImp());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("bty", Integer.valueOf(r6.getBty()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_T_IMP, Integer.valueOf(r6.getTImp()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_GUIDELINES, r6.getGuidelines());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_OFFER_TYPE, Integer.valueOf(r6.getOfferType()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_HTML_URL, r6.getHtmlUrl());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_END_SCREEN_URL, r6.getEndScreenUrl());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, Integer.valueOf(r6.getRewardAmount()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_REWARD_NAME, r6.getRewardName());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("reward_play_status", Integer.valueOf(r6.getRewardPlayStatus()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("retarget", Integer.valueOf(r6.getRetarget_offer()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("native_ad_tracking", r6.getNativeVideoTrackingString());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.PLAYABLE_ADS_WITHOUT_VIDEO, Integer.valueOf(r6.getPlayable_ads_without_video()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.ENDCARD_URL, r6.getendcard_url());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.VIDEO_END_TYPE, Integer.valueOf(r6.getVideo_end_type()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_REWARD_VIDEO_MD5, r6.getVideoMD5Value());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_NV_T2, Integer.valueOf(r6.getNvT2()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_GIF_URL, r6.getGifUrl());     // Catch: Throwable -> L20 Exception -> L22
        if (r6.getRewardTemplateMode() == null) goto L31;
        r10.put("reward_teamplate", r6.getRewardTemplateMode().i());     // Catch: Throwable -> L20 Exception -> L22
    L31:
        r10.put("c_coi", Integer.valueOf(r6.getClickTimeOutInterval()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_C_UA, Integer.valueOf(r6.getcUA()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_IMP_UA, Integer.valueOf(r6.getImpUA()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_JM_PD, Integer.valueOf(r6.getJmPd()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("is_deleted", Integer.valueOf(r6.getIsDeleted()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("is_click", Integer.valueOf(r6.getIsClick()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("is_add_sucesful", Integer.valueOf(r6.getIsAddSuccesful()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("short_ctime", String.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("ia_icon", r6.getKeyIaIcon());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("ia_url", r6.getKeyIaUrl());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("ia_rst", Integer.valueOf(r6.getKeyIaRst()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("ia_ori", Integer.valueOf(r6.getKeyIaOri()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("ad_type", Integer.valueOf(r6.getAdType()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_IA_EXT1, r6.getIa_ext1());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_IA_EXT2, r6.getIa_ext2());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_IS_DOWNLOAD, Integer.valueOf(r6.getIsDownLoadZip()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_IA_CACHE, r6.getInteractiveCache());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_OC_TIME, Integer.valueOf(r6.getOc_time()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_OC_TYPE, Integer.valueOf(r6.getOc_type()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_T_LIST, r6.getT_list());     // Catch: Throwable -> L20 Exception -> L22
        CampaignEx.a r11 = r6.getAdchoice();     // Catch: Throwable -> L20 Exception -> L22
        if (r11 == null) goto L34;
        r10.put(CampaignEx.KEY_ADCHOICE, r11.d());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("adchoice_size_height", Integer.valueOf(r11.j()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("adchoice_size_width", Integer.valueOf(r11.k()));     // Catch: Throwable -> L20 Exception -> L22
    L34:
        r10.put(CampaignEx.JSON_KEY_PLCT, Long.valueOf(r6.getPlct()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_PLCTB, Long.valueOf(r6.getPlctb()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_C_C_TIME, Long.valueOf(r6.getCandidateCacheTime()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_AD_HTML, r6.getAdHtml());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("ad_zip", r6.getAdZip());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_BANNER_URL, r6.getBannerUrl());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_BANNER_HTML, r6.getBannerHtml());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_CREATIVE_ID, Long.valueOf(r6.getCreativeId()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_VIDEO_CREATIVE_ID, Long.valueOf(r6.getVidCrtvId()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_EC_CREATIVE_ID, Long.valueOf(r6.getEcCrtvId()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_EC_TEMP_ID, Long.valueOf(r6.getEcTemplateId()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("is_bid_campaign", Boolean.valueOf(r6.isBidCampaign()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("bid_token", r6.getBidToken());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_MRAID, r6.getMraid());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("is_mraid_campaign", Boolean.valueOf(r6.isMraid()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_OMID, r6.getOmid());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_MOF_TPLID, Integer.valueOf(r6.getMof_tplid()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_READY_RATE, Integer.valueOf(r6.getReady_rate()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_EXT_DATA, r6.getExt_data());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_NSCPT, Integer.valueOf(r6.getNscpt()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_MOF_TEMPLATE_URL, r6.getMof_template_url());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_REQ_EXT_DATA, r6.getReq_ext_data());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("readyState", Integer.valueOf(r6.getReadyState()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("request_id", r6.getRequestId());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("n_request_id", r6.getNRid());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("local_request_id", r6.getLocalRequestId());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("n_local_request_id", r6.getNLRid());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("err_type_default_ad", Integer.valueOf(r6.getTyped()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("err_reason_default_ad", r6.getReasond());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("load_timeout", Integer.valueOf(r6.getLoadTimeoutState()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_MAITVE, Integer.valueOf(r6.getMaitve()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_MAITVESRC, r6.getMaitve_src());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_FLB, Integer.valueOf(r6.getFlb()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_FLB_SKIP_TIME, Integer.valueOf(r6.getFlbSkipTime()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, Integer.valueOf(r6.getAdSpaceT()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_CBD, Integer.valueOf(r6.getCbd()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_VST, Integer.valueOf(r6.getVst()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_USE_SKIP_TIME, Integer.valueOf(r6.getUseSkipTime()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_PROG_BAR, Integer.valueOf(r6.getProgressBarShow()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("vcn", Integer.valueOf(r6.getVcn()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("token_r", Integer.valueOf(r6.getTokenRule()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("encrypt_p", r6.getEncryptPrice());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_VIDEO_CHECK_TYPE, Integer.valueOf(r6.getVideoCheckType()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_VIDEO_CTN_TYPE, Integer.valueOf(r6.getVideoCtnType()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_RS_IGNORE_CHECK_RULE, r6.getRsIgnoreCheckRuleString());     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_VIDEO_COMPLETE_TIME, Integer.valueOf(r6.getVideoCompleteTime()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_TP_OFFER, Integer.valueOf(r6.getTpOffer()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_FAC, Integer.valueOf(r6.getFac()));     // Catch: Throwable -> L20 Exception -> L22
        if (r6.getAabEntity() == null) goto L37;
        r10.put(CampaignEx.JSON_KEY_AAB, r6.getAabEntity().toJson().toString());     // Catch: Throwable -> L20 Exception -> L22
    L37:
        r10.put(CampaignEx.JSON_KEY_PRIVACY_URL, r6.getPrivacyUrl());     // Catch: Throwable -> L20 Exception -> L22
        r10.put("privacy_button_video", Integer.valueOf(r6.getPrivacyButtonTemplateVisibility()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.JSON_KEY_IMP_REPORT_TYPE, Integer.valueOf(r6.getImpReportType()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("auto_minicard", Integer.valueOf(r6.getAutoShowStoreMiniCard()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("mincard_trigger_time", Integer.valueOf(r6.getShowStoreMiniCardDelayTime()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_SECOND_FILTER_AD_SHOW_CALL_STATE, Integer.valueOf(r6.getFilterAdsShowCallState()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_SECOND_FILTER_AD_VIDEO_CALL_STATE, Integer.valueOf(r6.getFilterAdsVideoCallState()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(r6.getFilterCallBackState()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("r_index", Integer.valueOf(r6.getSecondRequestIndex()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put("s_show_index", Integer.valueOf(r6.getSecondShowIndex()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_LOCAL_CHECK_STATE, Integer.valueOf(r6.getLocalCheckShow()));     // Catch: Throwable -> L20 Exception -> L22
        r10.put(CampaignEx.KEY_LOCAL_ALLOW_TRACK_CLICK, Integer.valueOf(r6.getLocalAllowTrackClick()));     // Catch: Throwable -> L20 Exception -> L22
        long r12 = getWritableDatabase().insert(MBInterstitialActivity.INTENT_CAMAPIGN, null, r10);     // Catch: Throwable -> L20 Exception -> L22
        monitor-exit(this);
        return r12;
    L15:
        if (r6.getPv_urls().size() <= 0) goto L25;
        JSONArray r3 = new JSONArray();     // Catch: Throwable -> L20 Exception -> L22
        Iterator<String> r4 = r6.getPv_urls().iterator();     // Catch: Throwable -> L20 Exception -> L22
    L18:
        if (r4.hasNext() == false) goto L24;
        r3.put(r4.next());     // Catch: Throwable -> L20 Exception -> L22
        goto L18
    L24:
        r10.put("pv_urls", r3.toString());     // Catch: Throwable -> L20 Exception -> L22
        goto L25
    }

    public synchronized long a(CampaignEx r13, String r14, int r15) {
        monitor-enter(this);
        if (r13 != null) goto L55;
        monitor-exit(this);
        return 0;
    L55:
    L22:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L51;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L20
    L51:
        return -1;
    L9:
        if (getWritableDatabase() != null) goto L12;
        monitor-exit(this);
        return -1;
    L12:
        ContentValues r3 = new ContentValues();     // Catch: Throwable -> L20 Exception -> L22
        r3.put("id", r13.getId());     // Catch: Throwable -> L20 Exception -> L22
        if (r13.getPv_urls() != null) goto L15;
    L25:
        r3.put("unitid", r14);     // Catch: Throwable -> L20 Exception -> L22
        r3.put("request_id", r13.getRequestId());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("n_request_id", r13.getNRid());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("local_request_id", r13.getLocalRequestId());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("n_local_request_id", r13.getNLRid());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("err_type_default_ad", Integer.valueOf(r13.getTyped()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("err_reason_default_ad", r13.getReasond());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("tab", Integer.valueOf(r13.getTab()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("package_name", r13.getPackageName());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, r13.getAppName());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("app_desc", r13.getAppDesc());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_APP_SIZE, r13.getSize());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_IMAGE_SIZE, r13.getImageSize());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_ICON_URL, r13.getIconUrl());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_IMAGE_URL, r13.getImageUrl());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_IMPRESSION_URL, r13.getImpressionURL());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_NOTICE_URL, r13.getNoticeUrl());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(DownloadModel.DOWNLOAD_URL, r13.getClickURL());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_WITHOUT_INSTALL_CHECK, Integer.valueOf(r13.getWtick()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("deeplink_url", r13.getDeepLinkURL());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_USER_ACTIVATION, Boolean.toString(r13.getUserActivation()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("only_impression", r13.getOnlyImpressionURL());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_C_I, r13.getNetAddress());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_ACTIVITY_CHECK_SWITCH, Integer.valueOf(r13.getAc_s()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, r13.getAc());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("ts", Long.valueOf(r13.getTimestamp()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("template", Integer.valueOf(r13.getTemplate()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_CLICK_MODE, r13.getClick_mode());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_LANDING_TYPE, r13.getLandingType());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_LINK_TYPE, Integer.valueOf(r13.getLinkType()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("star", Double.valueOf(r13.getRating()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("cti", Integer.valueOf(r13.getClickInterval()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("level", Integer.valueOf(r13.getCacheLevel()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("adSource", Integer.valueOf(r13.getType()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("ad_call", r13.getAdCall());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("fc_a", Integer.valueOf(r13.getFca()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("fc_b", Integer.valueOf(r13.getFcb()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_AD_URL_LIST, r13.getAd_url_list());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_VIDEO_URL, r13.getVideoUrlEncode());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_VIDEO_SIZE, Integer.valueOf(r13.getVideoSize()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_VIDEO_LENGTHL, Integer.valueOf(r13.getVideoLength()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, r13.getVideoResolution());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_ENDCARD_CLICK, Integer.valueOf(r13.getEndcard_click_result()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_WATCH_MILE, Integer.valueOf(r13.getWatchMile()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("advImp", r13.getAdvImp());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("bty", Integer.valueOf(r13.getBty()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_T_IMP, Integer.valueOf(r13.getTImp()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_GUIDELINES, r13.getGuidelines());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_OFFER_TYPE, Integer.valueOf(r13.getOfferType()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_HTML_URL, r13.getHtmlUrl());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_END_SCREEN_URL, r13.getEndScreenUrl());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, Integer.valueOf(r13.getRewardAmount()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_REWARD_NAME, r13.getRewardName());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("reward_play_status", Integer.valueOf(r13.getRewardPlayStatus()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("retarget", Integer.valueOf(r13.getRetarget_offer()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("native_ad_tracking", r13.getNativeVideoTrackingString());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.PLAYABLE_ADS_WITHOUT_VIDEO, Integer.valueOf(r13.getPlayable_ads_without_video()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.ENDCARD_URL, r13.getendcard_url());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.VIDEO_END_TYPE, Integer.valueOf(r13.getVideo_end_type()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_REWARD_VIDEO_MD5, r13.getVideoMD5Value());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_NV_T2, Integer.valueOf(r13.getNvT2()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_GIF_URL, r13.getGifUrl());     // Catch: Throwable -> L20 Exception -> L22
        if (r13.getRewardTemplateMode() == null) goto L28;
        r3.put("reward_teamplate", r13.getRewardTemplateMode().i());     // Catch: Throwable -> L20 Exception -> L22
    L28:
        r3.put("c_coi", Integer.valueOf(r13.getClickTimeOutInterval()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_C_UA, Integer.valueOf(r13.getcUA()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_IMP_UA, Integer.valueOf(r13.getImpUA()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_JM_PD, Integer.valueOf(r13.getJmPd()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("is_deleted", Integer.valueOf(r13.getIsDeleted()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("is_click", Integer.valueOf(r13.getIsClick()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("is_add_sucesful", Integer.valueOf(r13.getIsAddSuccesful()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("short_ctime", String.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("ia_icon", r13.getKeyIaIcon());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("ia_url", r13.getKeyIaUrl());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("ia_rst", Integer.valueOf(r13.getKeyIaRst()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("ia_ori", Integer.valueOf(r13.getKeyIaOri()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("ad_type", Integer.valueOf(r13.getAdType()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_IA_EXT1, r13.getIa_ext1());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_IA_EXT2, r13.getIa_ext2());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_IS_DOWNLOAD, Integer.valueOf(r13.getIsDownLoadZip()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_IA_CACHE, r13.getInteractiveCache());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_OC_TIME, Integer.valueOf(r13.getOc_time()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_OC_TYPE, Integer.valueOf(r13.getOc_type()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_T_LIST, r13.getT_list());     // Catch: Throwable -> L20 Exception -> L22
        CampaignEx.a r4 = r13.getAdchoice();     // Catch: Throwable -> L20 Exception -> L22
        if (r4 == null) goto L31;
        r3.put(CampaignEx.KEY_ADCHOICE, r4.d());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("adchoice_size_height", Integer.valueOf(r4.j()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("adchoice_size_width", Integer.valueOf(r4.k()));     // Catch: Throwable -> L20 Exception -> L22
    L31:
        r3.put(CampaignEx.JSON_KEY_PLCT, Long.valueOf(r13.getPlct()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_PLCTB, Long.valueOf(r13.getPlctb()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_C_C_TIME, Long.valueOf(r13.getCandidateCacheTime()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_AD_HTML, r13.getAdHtml());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("ad_zip", r13.getAdZip());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_BANNER_URL, r13.getBannerUrl());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_BANNER_HTML, r13.getBannerHtml());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_CREATIVE_ID, Long.valueOf(r13.getCreativeId()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_VIDEO_CREATIVE_ID, Long.valueOf(r13.getVidCrtvId()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_EC_CREATIVE_ID, Long.valueOf(r13.getEcCrtvId()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_EC_TEMP_ID, Long.valueOf(r13.getEcTemplateId()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("is_bid_campaign", Boolean.valueOf(r13.isBidCampaign()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("bid_token", r13.getBidToken());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_MRAID, r13.getMraid());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("is_mraid_campaign", Boolean.valueOf(r13.isMraid()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_OMID, r13.getOmid());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_MOF_TPLID, Integer.valueOf(r13.getMof_tplid()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_READY_RATE, Integer.valueOf(r13.getReady_rate()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_EXT_DATA, r13.getExt_data());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_NSCPT, Integer.valueOf(r13.getNscpt()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_MOF_TEMPLATE_URL, r13.getMof_template_url());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_REQ_EXT_DATA, r13.getReq_ext_data());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("readyState", Integer.valueOf(r13.getReadyState()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("load_timeout", Integer.valueOf(r13.getLoadTimeoutState()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("placement_id", r13.getPlacementId());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_MAITVE, Integer.valueOf(r13.getMaitve()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_MAITVESRC, r13.getMaitve_src());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_FLB, Integer.valueOf(r13.getFlb()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_FLB_SKIP_TIME, Integer.valueOf(r13.getFlbSkipTime()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, Integer.valueOf(r13.getAdSpaceT()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_CBD, Integer.valueOf(r13.getCbd()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_VST, Integer.valueOf(r13.getVst()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_USE_SKIP_TIME, Integer.valueOf(r13.getUseSkipTime()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_PROG_BAR, Integer.valueOf(r13.getProgressBarShow()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("vcn", Integer.valueOf(r13.getVcn()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("token_r", Integer.valueOf(r13.getTokenRule()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("encrypt_p", r13.getEncryptPrice());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_VIDEO_CHECK_TYPE, Integer.valueOf(r13.getVideoCheckType()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_VIDEO_CTN_TYPE, Integer.valueOf(r13.getVideoCtnType()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_RS_IGNORE_CHECK_RULE, r13.getRsIgnoreCheckRuleString());     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_VIDEO_COMPLETE_TIME, Integer.valueOf(r13.getVideoCompleteTime()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_TP_OFFER, Integer.valueOf(r13.getTpOffer()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_FAC, Integer.valueOf(r13.getFac()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_PRIVACY_URL, r13.getPrivacyUrl());     // Catch: Throwable -> L20 Exception -> L22
        r3.put("privacy_button_video", Integer.valueOf(r13.getPrivacyButtonTemplateVisibility()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.JSON_KEY_IMP_REPORT_TYPE, Integer.valueOf(r13.getImpReportType()));     // Catch: Throwable -> L20 Exception -> L22
        if (r13.getAabEntity() == null) goto L34;
        r3.put(CampaignEx.JSON_KEY_AAB, r13.getAabEntity().toJson().toString());     // Catch: Throwable -> L20 Exception -> L22
    L34:
        r3.put("auto_minicard", Integer.valueOf(r13.getAutoShowStoreMiniCard()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("mincard_trigger_time", Integer.valueOf(r13.getShowStoreMiniCardDelayTime()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_SECOND_FILTER_AD_SHOW_CALL_STATE, Integer.valueOf(r13.getFilterAdsShowCallState()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_SECOND_FILTER_AD_VIDEO_CALL_STATE, Integer.valueOf(r13.getFilterAdsVideoCallState()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(r13.getFilterCallBackState()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("r_index", Integer.valueOf(r13.getSecondRequestIndex()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put("s_show_index", Integer.valueOf(r13.getSecondShowIndex()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_LOCAL_CHECK_STATE, Integer.valueOf(r13.getLocalCheckShow()));     // Catch: Throwable -> L20 Exception -> L22
        r3.put(CampaignEx.KEY_LOCAL_ALLOW_TRACK_CLICK, Integer.valueOf(r13.getLocalAllowTrackClick()));     // Catch: Throwable -> L20 Exception -> L22
        if (a(r13.getId(), r13.getTab(), r14, r15, r13.getType(), r13.isBidCampaign()) == true) goto L37;
        long r16 = getWritableDatabase().insert(MBInterstitialActivity.INTENT_CAMAPIGN, null, r3);     // Catch: Throwable -> L20 Exception -> L22
        monitor-exit(this);
        return r16;
    L37:
        if (r13.isBidCampaign() == false) goto L39;
        String r17 = "unitid = ? AND is_bid_campaign = 1";
        String[] r18 = {r14};     // Catch: Throwable -> L20 Exception -> L22
    L41:
        long r19 = getWritableDatabase().update(MBInterstitialActivity.INTENT_CAMAPIGN, r3, r17, r18);     // Catch: Throwable -> L20 Exception -> L22
        monitor-exit(this);
        return r19;
    L39:
        r18 = new String[]{r13.getId(), r14};     // Catch: Throwable -> L20 Exception -> L22
        r17 = "id = ? AND unitid = ? AND is_bid_campaign = 0";
        goto L41
    L15:
        if (r13.getPv_urls().size() <= 0) goto L25;
        JSONArray r5 = new JSONArray();     // Catch: Throwable -> L20 Exception -> L22
        Iterator<String> r6 = r13.getPv_urls().iterator();     // Catch: Throwable -> L20 Exception -> L22
    L18:
        if (r6.hasNext() == false) goto L24;
        r5.put(r6.next());     // Catch: Throwable -> L20 Exception -> L22
        goto L18
    L24:
        r3.put("pv_urls", r5.toString());     // Catch: Throwable -> L20 Exception -> L22
    L20:
        th = move-exception;
        throw th;
    }

    public synchronized void a(List<CampaignEx> r3, String r4) {
        monitor-enter(this);
        if (r3 != null) goto L15;
    L13:
        monitor-exit(this);
        return;
    L15:
    L10:
        th = move-exception;
        throw th;
    L5:
        if (r3.size() == 0) goto L13;
        new Thread(new a(this, r3, r4)).start();     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public synchronized int a(String r11, long r12) {
        monitor-enter(this);
        com.mbridge.msdk.setting.g r3 = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());     // Catch: Throwable -> L36 Exception -> L38
        if (r3 == null) goto L51;
    L12:
        long r4 = r3.c0() * 1000;     // Catch: Throwable -> L36 Exception -> L38
        b(r4, r11);     // Catch: Throwable -> L36 Exception -> L38
    L47:
        List<CampaignEx> r13 = a(r11, 0, 0, 1, false);     // Catch: Throwable -> L26 Exception -> L28
        if (r13 != null) goto L17;
    L33:
        monitor-exit(this);
        return -1;
    L17:
        if (r13.isEmpty() == true) goto L33;
        Iterator<CampaignEx> r14 = r13.iterator();     // Catch: Throwable -> L26 Exception -> L28
    L21:
        if (r14.hasNext() == false) goto L30;
        if (r14.next().isSpareOffer(r12, r4) == true) goto L21;
        monitor-exit(this);
        return 0;
    L30:
        monitor-exit(this);
        return 1;
    L28:
        e = e;
    L29:
        Exception r15 = e;
    L41:
        if (MBridgeConstans.DEBUG == false) goto L43;
        q0.b("CampaignDao", r15.getLocalizedMessage());     // Catch: Throwable -> L26
    L43:
        monitor-exit(this);
        return 0;
    L51:
        r3 = com.mbridge.msdk.setting.h.b().a();     // Catch: Throwable -> L8 Exception -> L10
    L10:
        e = move-exception;
        r15 = e;
    L8:
        th = move-exception;
        Throwable r16 = th;
    L45:
        monitor-exit(this);     // Catch: Throwable -> L26
        throw r16;
    L26:
        th = th;
    L27:
        r16 = th;
    L38:
        e = e;
    L36:
        th = th;
        goto L27
    }

    public synchronized boolean a(String r3, int r4, String r5, int r6, int r7, boolean r8) {
        monitor-enter(this);
        if (r8 == false) goto L8;
        String r9 = "SELECT id FROM campaign WHERE unitid = ? AND is_bid_campaign = 1";     // Catch: Throwable -> L6
        String[] r10 = {r5};     // Catch: Throwable -> L6
    L9:
        Cursor r11 = getReadableDatabase().rawQuery(r9, r10);     // Catch: Throwable -> L6
        if (r11 != null) goto L12;
    L17:
        if (r11 == null) goto L19;
        r11.close();     // Catch: Throwable -> L6
    L19:
        monitor-exit(this);
        return false;
    L12:
        if (r11.getCount() <= 0) goto L17;
        r11.close();     // Catch: Throwable -> L6
        monitor-exit(this);
        return true;
    L8:
        r10 = new String[]{r3, String.valueOf(r4), r5, String.valueOf(r6), String.valueOf(r7)};     // Catch: Throwable -> L6
        r9 = "SELECT id FROM campaign WHERE id= ? AND tab= ? AND unitid = ? AND level = ? AND adSource = ? AND is_bid_campaign = 0";     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public List<CampaignEx> a(String r3, int r4, int r5, int r6) {
        ArrayList r7 = new ArrayList();
        r7.add(r3);
        r7.add(String.valueOf(r5));
        r7.add(String.valueOf(r6));
        if (r4 <= 0) goto L5;
        r7.add(String.valueOf(r4));
        String r8 = " LIMIT ?";
    L7:
        return a("SELECT * FROM campaign WHERE unitid = ? AND level = ? AND adSource = ?" + r8, (String[]) r7.toArray(new String[0]));
    L5:
        r8 = "";
        goto L7
    }

    public synchronized List<CampaignEx> a(String r3, int r4, int r5, int r6, boolean r7) {
        monitor-enter(this);
        ArrayList r8 = new ArrayList();     // Catch: Throwable -> L6
        r8.add(r3);     // Catch: Throwable -> L6
        r8.add(String.valueOf(r5));     // Catch: Throwable -> L6
        r8.add(String.valueOf(r6));     // Catch: Throwable -> L6
        if (r7 == false) goto L8;
        String r9 = " WHERE unitid = ? AND level = ? AND adSource = ? AND is_bid_campaign = 1";     // Catch: Throwable -> L6
    L9:
        String r10 = "";
        if (r4 <= 0) goto L12;
        r10 = " LIMIT ?";
        r8.add(String.valueOf(r4));     // Catch: Throwable -> L6
    L12:
        List<CampaignEx> r11 = a("SELECT * FROM campaign" + r9 + r10, (String[]) r8.toArray(new String[0]));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r11;
    L8:
        r9 = " WHERE unitid = ? AND level = ? AND adSource = ? AND is_bid_campaign = 0";     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized List<CampaignEx> a(String r3, int r4, int r5, int r6, String r7) {
        monitor-enter(this);
        String r8 = (" WHERE unitid = ?  AND level = ?  AND adSource = ?  AND is_bid_campaign = 1") + " AND readyState = '0'";     // Catch: Throwable -> L6
        ArrayList r9 = new ArrayList();     // Catch: Throwable -> L6
        r9.add(r3);     // Catch: Throwable -> L6
        r9.add(String.valueOf(r5));     // Catch: Throwable -> L6
        r9.add(String.valueOf(r6));     // Catch: Throwable -> L6
        if (TextUtils.isEmpty(r7) == true) goto L8;
        r8 = r8 + " AND request_id = ? ";     // Catch: Throwable -> L6
        r9.add(r7);     // Catch: Throwable -> L6
    L8:
        String r10 = "";
        if (r4 <= 0) goto L11;
        r10 = " LIMIT ?";
        r9.add(String.valueOf(r4));     // Catch: Throwable -> L6
    L11:
        List<CampaignEx> r11 = a("SELECT * FROM campaign" + (r8 + " order by ts ASC") + r10, (String[]) r9.toArray(new String[0]));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r11;
    L6:
        th = move-exception;
        throw th;
    }

    private synchronized List<CampaignEx> a(String r8, String[] r9) {
        monitor-enter(this);
        Cursor r3 = null;
        Cursor r10 = getReadableDatabase().rawQuery(r8, r9);     // Catch: Throwable -> L41 Exception -> L43
        if (r10 != null) goto L58;
    L39:
        if (r10 != null) goto L49;
    L50:
        monitor-exit(this);
        return null;
    L49:
        r10.close();     // Catch: Throwable -> L37
        goto L50
    L58:
    L19:
        e = e;
    L46:
        if (MBridgeConstans.DEBUG == false) goto L48;
        q0.b("CampaignDao", e.getLocalizedMessage());     // Catch: Throwable -> L17
    L48:
        if (r10 == null) goto L50;
    L17:
        th = th;
        r3 = r10;
    L52:
        if (r3 == null) goto L54;
        r3.close();     // Catch: Throwable -> L37
    L54:
        throw th;     // Catch: Throwable -> L37
    L7:
        if (r10.getCount() <= 0) goto L39;
        ArrayList r11 = new ArrayList();     // Catch: Throwable -> L17 Exception -> L19
    L9:
        if (r10.moveToNext() == false) goto L34;
        CampaignEx r4 = new CampaignEx();     // Catch: Throwable -> L17 Exception -> L19
        String r5 = r10.getString(r10.getColumnIndex("pv_urls"));     // Catch: Throwable -> L17 Exception -> L19
        boolean r6 = false;
        if (TextUtils.isEmpty(r5) == true) goto L22;
        JSONArray r7 = new JSONArray(r5);     // Catch: Throwable -> L17 Exception -> L19
        ArrayList r12 = new ArrayList();     // Catch: Throwable -> L17 Exception -> L19
        int r13 = 0;
    L15:
        if (r13 >= r7.length()) goto L21;
        r12.add(r7.getString(r13));     // Catch: Throwable -> L17 Exception -> L19
        r13 = r13 + 1;     // Catch: Throwable -> L17 Exception -> L19
        goto L15
    L21:
        r4.setPv_urls(r12);     // Catch: Throwable -> L17 Exception -> L19
    L22:
        r4.setId(r10.getString(r10.getColumnIndex("id")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setTab(r10.getInt(r10.getColumnIndex("tab")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setPackageName(r10.getString(r10.getColumnIndex("package_name")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setAppName(r10.getString(r10.getColumnIndex(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setAppDesc(r10.getString(r10.getColumnIndex("app_desc")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setSize(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_APP_SIZE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setImageSize(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_IMAGE_SIZE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setIconUrl(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_ICON_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setImageUrl(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_IMAGE_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setImpressionURL(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_IMPRESSION_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setNoticeUrl(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_NOTICE_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setClickURL(r10.getString(r10.getColumnIndex(DownloadModel.DOWNLOAD_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setWtick(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_WITHOUT_INSTALL_CHECK)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setDeepLinkUrl(r10.getString(r10.getColumnIndex("deeplink_url")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setUserActivation(Boolean.parseBoolean(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_USER_ACTIVATION))));     // Catch: Throwable -> L17 Exception -> L19
        r4.setOnlyImpressionURL(r10.getString(r10.getColumnIndex("only_impression")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setNetAddress(r10.getString(r10.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_C_I)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setAc(r10.getString(r10.getColumnIndex(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setAc_s(r10.getInt(r10.getColumnIndex(CampaignEx.KEY_ACTIVITY_CHECK_SWITCH)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setTemplate(r10.getInt(r10.getColumnIndex("template")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setLandingType(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_LANDING_TYPE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setLinkType(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_LINK_TYPE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setClick_mode(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_CLICK_MODE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setRating(Double.parseDouble(r10.getString(r10.getColumnIndex("star"))));     // Catch: Throwable -> L17 Exception -> L19
        r4.setNumberRating(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_NUMBER_RATING)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setClickInterval(r10.getInt(r10.getColumnIndex("cti")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setTimestamp(r10.getLong(r10.getColumnIndex("ts")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setCacheLevel(r10.getInt(r10.getColumnIndex("level")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setType(r10.getInt(r10.getColumnIndex("adSource")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setAdCall(r10.getString(r10.getColumnIndex("ad_call")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setFca(r10.getInt(r10.getColumnIndex("fc_a")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setFcb(r10.getInt(r10.getColumnIndex("fc_b")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setAd_url_list(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_AD_URL_LIST)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setVideoLength(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_LENGTHL)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setVideoSize(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_SIZE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setVideoResolution(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_RESOLUTION)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setEndcard_click_result(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_ENDCARD_CLICK)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setVideoUrlEncode(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setWatchMile(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_WATCH_MILE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setTImp(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_T_IMP)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setBty(r10.getInt(r10.getColumnIndex("bty")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setAdvImp(r10.getString(r10.getColumnIndex("advImp")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setLocalRequestId(r10.getString(r10.getColumnIndex("local_request_id")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setNRid(r10.getString(r10.getColumnIndex("n_request_id")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setNLRid(r10.getString(r10.getColumnIndex("n_local_request_id")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setTyped(r10.getInt(r10.getColumnIndex("err_type_default_ad")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setReasond(r10.getString(r10.getColumnIndex("err_reason_default_ad")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setOfferType(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_OFFER_TYPE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setGuidelines(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_GUIDELINES)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setHtmlUrl(r10.getString(r10.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_HTML_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setEndScreenUrl(r10.getString(r10.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_END_SCREEN_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setRewardName(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_REWARD_NAME)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setRewardAmount(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_REWARD_AMOUNT)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setRewardPlayStatus(r10.getInt(r10.getColumnIndex("reward_play_status")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setRetarget_offer(r10.getInt(r10.getColumnIndex("retarget")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setCampaignUnitId(r10.getString(r10.getColumnIndex("unitid")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setNativeVideoTracking(CampaignEx.TrackingStr2Object(r10.getString(r10.getColumnIndex("native_ad_tracking"))));     // Catch: Throwable -> L17 Exception -> L19
        r4.setNativeVideoTrackingString(r10.getString(r10.getColumnIndex("native_ad_tracking")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setVideo_end_type(r10.getInt(r10.getColumnIndex(CampaignEx.VIDEO_END_TYPE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setendcard_url(r10.getString(r10.getColumnIndex(CampaignEx.ENDCARD_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setPlayable_ads_without_video(r10.getInt(r10.getColumnIndex(CampaignEx.PLAYABLE_ADS_WITHOUT_VIDEO)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setMof_template_url(r10.getString(r10.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_MOF_TEMPLATE_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setMof_tplid(r10.getInt(r10.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_MOF_TPLID)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setRewardTemplateMode(CampaignEx.c.a(r10.getString(r10.getColumnIndex("reward_teamplate"))));     // Catch: Throwable -> L17 Exception -> L19
        r4.setVideoMD5Value(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_REWARD_VIDEO_MD5)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setGifUrl(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_GIF_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setNvT2(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_NV_T2)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setClickTimeOutInterval(r10.getInt(r10.getColumnIndex("c_coi")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setcUA(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_C_UA)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setImpUA(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_IMP_UA)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setOc_time(r10.getInt(r10.getColumnIndex(CampaignEx.KEY_OC_TIME)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setOc_type(r10.getInt(r10.getColumnIndex(CampaignEx.KEY_OC_TYPE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setT_list(r10.getString(r10.getColumnIndex(CampaignEx.KEY_T_LIST)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setGhId(r10.getString(r10.getColumnIndex(DomainCampaignEx.KEY_GH_ID)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setGhPath(r10.getString(r10.getColumnIndex(DomainCampaignEx.KEY_GH_PATH)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setBindId(r10.getString(r10.getColumnIndex(DomainCampaignEx.KEY_BIND_ID)));     // Catch: Throwable -> L17 Exception -> L19
        String r14 = r10.getString(r10.getColumnIndex(CampaignEx.KEY_ADCHOICE));     // Catch: Throwable -> L17 Exception -> L19
        if (TextUtils.isEmpty(r14) == true) goto L25;
        r4.setAdchoice(CampaignEx.a.c(r14));     // Catch: Throwable -> L17 Exception -> L19
    L25:
        r4.setAdchoiceSizeHeight(r10.getInt(r10.getColumnIndex("adchoice_size_height")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setAdchoiceSizeWidth(r10.getInt(r10.getColumnIndex("adchoice_size_width")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setPlct(r10.getLong(r10.getColumnIndex(CampaignEx.JSON_KEY_PLCT)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setPlctb(r10.getLong(r10.getColumnIndex(CampaignEx.JSON_KEY_PLCTB)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setCandidateCacheTime(r10.getLong(r10.getColumnIndex(CampaignEx.JSON_KEY_C_C_TIME)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setAdZip(r10.getString(r10.getColumnIndex("ad_zip")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setAdHtml(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_AD_HTML)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setBannerUrl(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_BANNER_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setBannerHtml(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_BANNER_HTML)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setCreativeId(r10.getLong(r10.getColumnIndex(CampaignEx.JSON_KEY_CREATIVE_ID)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setVidCrtvId(r10.getLong(r10.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_CREATIVE_ID)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setEcCrtvId(r10.getLong(r10.getColumnIndex(CampaignEx.JSON_KEY_EC_CREATIVE_ID)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setEcTemplateId(r10.getLong(r10.getColumnIndex(CampaignEx.JSON_KEY_EC_TEMP_ID)));     // Catch: Throwable -> L17 Exception -> L19
        if (r10.getInt(r10.getColumnIndex("is_bid_campaign")) != 1) goto L28;
        boolean r15 = true;
    L29:
        r4.setIsBidCampaign(r15);     // Catch: Throwable -> L17 Exception -> L19
        r4.setBidToken(r10.getString(r10.getColumnIndex("bid_token")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setAdType(r10.getInt(r10.getColumnIndex("ad_type")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setFac(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_FAC)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setTpOffer(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_TP_OFFER)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setMraid(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_MRAID)));     // Catch: Throwable -> L17 Exception -> L19
        if (r10.getInt(r10.getColumnIndex("is_mraid_campaign")) != 1) goto L32;
        r6 = true;
    L32:
        r4.setIsMraid(r6);     // Catch: Throwable -> L17 Exception -> L19
        r4.setOmid(r10.getString(r10.getColumnIndex(CampaignEx.KEY_OMID)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setReady_rate(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_READY_RATE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setExt_data(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_EXT_DATA)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setNscpt(r10.getInt(r10.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_NSCPT)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setReq_ext_data(r10.getString(r10.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_REQ_EXT_DATA)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setReadyState(r10.getInt(r10.getColumnIndex("readyState")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setLoadTimeoutState(r10.getInt(r10.getColumnIndex("load_timeout")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setPlacementId(r10.getString(r10.getColumnIndex("placement_id")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setMaitve(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_MAITVE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setMaitve_src(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_MAITVESRC)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setFlb(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_FLB)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setFlbSkipTime(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_FLB_SKIP_TIME)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setCbd(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_CBD)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setVst(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_VST)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setUseSkipTime(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_USE_SKIP_TIME)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setProgressBarShow(r10.getColumnIndex(CampaignEx.JSON_KEY_PROG_BAR));     // Catch: Throwable -> L17 Exception -> L19
        r4.setAdSpaceT(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setVcn(r10.getInt(r10.getColumnIndex("vcn")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setTokenRule(r10.getInt(r10.getColumnIndex("token_r")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setEncryptPrice(r10.getString(r10.getColumnIndex("encrypt_p")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setVideoCheckType(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_CHECK_TYPE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setVideoCtnType(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_CTN_TYPE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setRsIgnoreCheckRuleByString(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_RS_IGNORE_CHECK_RULE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setVideoCompleteTime(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_COMPLETE_TIME)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setAabEntity(AabEntity.parser(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_AAB))));     // Catch: Throwable -> L17 Exception -> L19
        r4.setPrivacyUrl(r10.getString(r10.getColumnIndex(CampaignEx.JSON_KEY_PRIVACY_URL)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setPrivacyButtonTemplateVisibility(r10.getInt(r10.getColumnIndex("privacy_button_video")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setImpReportType(r10.getInt(r10.getColumnIndex(CampaignEx.JSON_KEY_IMP_REPORT_TYPE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setAutoShowStoreMiniCard(r10.getInt(r10.getColumnIndex("auto_minicard")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setShowStoreMiniCardDelayTime(r10.getInt(r10.getColumnIndex("mincard_trigger_time")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setFilterAdsVideoCallState(r10.getInt(r10.getColumnIndex(CampaignEx.KEY_SECOND_FILTER_AD_VIDEO_CALL_STATE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setSecondRequestIndex(r10.getInt(r10.getColumnIndex("r_index")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setSecondShowIndex(r10.getInt(r10.getColumnIndex("s_show_index")));     // Catch: Throwable -> L17 Exception -> L19
        r4.setFilterCallBackState(r10.getInt(r10.getColumnIndex(CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setFilterAdsShowCallState(r10.getInt(r10.getColumnIndex(CampaignEx.KEY_SECOND_FILTER_AD_SHOW_CALL_STATE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setLocalCheckShow(r10.getInt(r10.getColumnIndex(CampaignEx.KEY_LOCAL_CHECK_STATE)));     // Catch: Throwable -> L17 Exception -> L19
        r4.setLocalAllowTrackClick(r10.getInt(r10.getColumnIndex(CampaignEx.KEY_LOCAL_ALLOW_TRACK_CLICK)));     // Catch: Throwable -> L17 Exception -> L19
        r11.add(r4);     // Catch: Throwable -> L17 Exception -> L19
        goto L9
    L28:
        r15 = false;
        goto L29
    L34:
        r10.close();     // Catch: Throwable -> L37
        monitor-exit(this);
        return r11;
    L37:
        th = move-exception;
        throw th;
    L43:
        e = e;
        r10 = null;
    L41:
        th = th;
        goto L52
    }

    private CampaignEx a(Cursor r7) {
        if (r7 != null) goto L4;
        return null;
    L4:
        if (r7.getCount() <= 0) goto L36;
        CampaignEx r3 = new CampaignEx();
        boolean r4 = false;
        String r5 = r7.getString(r7.getColumnIndex("pv_urls"));     // Catch: JSONException -> L12
        if (TextUtils.isEmpty(r5) == true) goto L19;
        JSONArray r6 = new JSONArray(r5);     // Catch: JSONException -> L12
        ArrayList r8 = new ArrayList();     // Catch: JSONException -> L12
        int r9 = 0;
    L10:
        if (r9 >= r6.length()) goto L14;
        r8.add(r6.getString(r9));     // Catch: JSONException -> L12
        r9 = r9 + 1;     // Catch: JSONException -> L12
        goto L10
    L14:
        r3.setPv_urls(r8);     // Catch: JSONException -> L12
    L19:
        r3.setId(r7.getString(r7.getColumnIndex("id")));
        r3.setTab(r7.getInt(r7.getColumnIndex("tab")));
        r3.setPackageName(r7.getString(r7.getColumnIndex("package_name")));
        r3.setAppName(r7.getString(r7.getColumnIndex(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING)));
        r3.setAppDesc(r7.getString(r7.getColumnIndex("app_desc")));
        r3.setSize(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_APP_SIZE)));
        r3.setImageSize(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_IMAGE_SIZE)));
        r3.setIconUrl(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_ICON_URL)));
        r3.setImageUrl(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_IMAGE_URL)));
        r3.setImpressionURL(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_IMPRESSION_URL)));
        r3.setNoticeUrl(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_NOTICE_URL)));
        r3.setClickURL(r7.getString(r7.getColumnIndex(DownloadModel.DOWNLOAD_URL)));
        r3.setWtick(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_WITHOUT_INSTALL_CHECK)));
        r3.setDeepLinkUrl(r7.getString(r7.getColumnIndex("deeplink_url")));
        r3.setUserActivation(Boolean.parseBoolean(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_USER_ACTIVATION))));
        r3.setOnlyImpressionURL(r7.getString(r7.getColumnIndex("only_impression")));
        r3.setNetAddress(r7.getString(r7.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_C_I)));
        r3.setAc(r7.getString(r7.getColumnIndex(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME)));
        r3.setAc_s(r7.getInt(r7.getColumnIndex(CampaignEx.KEY_ACTIVITY_CHECK_SWITCH)));
        r3.setTemplate(r7.getInt(r7.getColumnIndex("template")));
        r3.setLandingType(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_LANDING_TYPE)));
        r3.setLinkType(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_LINK_TYPE)));
        r3.setClick_mode(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_CLICK_MODE)));
        r3.setRating(Double.parseDouble(r7.getString(r7.getColumnIndex("star"))));
        r3.setNumberRating(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_NUMBER_RATING)));
        r3.setClickInterval(r7.getInt(r7.getColumnIndex("cti")));
        r3.setTimestamp(r7.getLong(r7.getColumnIndex("ts")));
        r3.setCacheLevel(r7.getInt(r7.getColumnIndex("level")));
        r3.setAdCall(r7.getString(r7.getColumnIndex("ad_call")));
        r3.setFcb(r7.getInt(r7.getColumnIndex("fc_b")));
        r3.setAd_url_list(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_AD_URL_LIST)));
        r3.setVideoLength(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_LENGTHL)));
        r3.setVideoSize(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_SIZE)));
        r3.setVideoResolution(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_RESOLUTION)));
        r3.setEndcard_click_result(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_ENDCARD_CLICK)));
        r3.setVideoUrlEncode(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_URL)));
        r3.setWatchMile(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_WATCH_MILE)));
        r3.setTImp(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_T_IMP)));
        r3.setBty(r7.getInt(r7.getColumnIndex("bty")));
        r3.setAdvImp(r7.getString(r7.getColumnIndex("advImp")));
        r3.setLocalRequestId(r7.getString(r7.getColumnIndex("local_request_id")));
        r3.setNRid(r7.getString(r7.getColumnIndex("n_request_id")));
        r3.setNLRid(r7.getString(r7.getColumnIndex("n_local_request_id")));
        r3.setTyped(r7.getInt(r7.getColumnIndex("err_type_default_ad")));
        r3.setReasond(r7.getString(r7.getColumnIndex("err_reason_default_ad")));
        r3.setGuidelines(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_GUIDELINES)));
        r3.setOfferType(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_OFFER_TYPE)));
        r3.setHtmlUrl(r7.getString(r7.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_HTML_URL)));
        r3.setGuidelines(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_GUIDELINES)));
        r3.setHtmlUrl(r7.getString(r7.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_HTML_URL)));
        r3.setEndScreenUrl(r7.getString(r7.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_END_SCREEN_URL)));
        r3.setRewardName(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_REWARD_NAME)));
        r3.setRewardAmount(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_REWARD_AMOUNT)));
        r3.setRewardPlayStatus(r7.getInt(r7.getColumnIndex("reward_play_status")));
        r3.setRetarget_offer(r7.getInt(r7.getColumnIndex("retarget")));
        r3.setCampaignUnitId(r7.getString(r7.getColumnIndex("unitid")));
        r3.setNativeVideoTracking(CampaignEx.TrackingStr2Object(r7.getString(r7.getColumnIndex("native_ad_tracking"))));
        r3.setNativeVideoTrackingString(r7.getString(r7.getColumnIndex("native_ad_tracking")));
        r3.setVideo_end_type(r7.getInt(r7.getColumnIndex(CampaignEx.VIDEO_END_TYPE)));
        r3.setendcard_url(r7.getString(r7.getColumnIndex(CampaignEx.ENDCARD_URL)));
        r3.setPlayable_ads_without_video(r7.getInt(r7.getColumnIndex(CampaignEx.PLAYABLE_ADS_WITHOUT_VIDEO)));
        r3.setMof_template_url(r7.getString(r7.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_MOF_TEMPLATE_URL)));
        r3.setMof_tplid(r7.getInt(r7.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_MOF_TPLID)));
        r3.setRewardTemplateMode(CampaignEx.c.a(r7.getString(r7.getColumnIndex("reward_teamplate"))));
        r3.setVideoMD5Value(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_REWARD_VIDEO_MD5)));
        r3.setGifUrl(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_GIF_URL)));
        r3.setNvT2(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_NV_T2)));
        r3.setClickTimeOutInterval(r7.getInt(r7.getColumnIndex("c_coi")));
        r3.setcUA(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_C_UA)));
        r3.setImpUA(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_IMP_UA)));
        r3.setJmPd(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_JM_PD)));
        r3.setIsDeleted(r7.getInt(r7.getColumnIndex("is_deleted")));
        r3.setIsClick(r7.getInt(r7.getColumnIndex("is_click")));
        r3.setIsAddSuccesful(r7.getInt(r7.getColumnIndex("is_add_sucesful")));
        r3.setIsDownLoadZip(r7.getInt(r7.getColumnIndex(CampaignEx.KEY_IS_DOWNLOAD)));
        r3.setInteractiveCache(r7.getString(r7.getColumnIndex(CampaignEx.KEY_IA_CACHE)));
        r3.setKeyIaOri(r7.getInt(r7.getColumnIndex("ia_ori")));
        r3.setAdType(r7.getInt(r7.getColumnIndex("ad_type")));
        r3.setFac(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_FAC)));
        r3.setTpOffer(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_TP_OFFER)));
        r3.setIa_ext1(r7.getString(r7.getColumnIndex(CampaignEx.KEY_IA_EXT1)));
        r3.setIa_ext2(r7.getString(r7.getColumnIndex(CampaignEx.KEY_IA_EXT2)));
        r3.setKeyIaRst(r7.getInt(r7.getColumnIndex("ia_rst")));
        r3.setKeyIaUrl(r7.getString(r7.getColumnIndex("ia_url")));
        r3.setKeyIaIcon(r7.getString(r7.getColumnIndex("ia_icon")));
        r3.setOc_time(r7.getInt(r7.getColumnIndex(CampaignEx.KEY_OC_TIME)));
        r3.setOc_type(r7.getInt(r7.getColumnIndex(CampaignEx.KEY_OC_TYPE)));
        r3.setT_list(r7.getString(r7.getColumnIndex(CampaignEx.KEY_T_LIST)));
        r3.setGhId(r7.getString(r7.getColumnIndex(DomainCampaignEx.KEY_GH_ID)));
        r3.setGhPath(r7.getString(r7.getColumnIndex(DomainCampaignEx.KEY_GH_PATH)));
        r3.setBindId(r7.getString(r7.getColumnIndex(DomainCampaignEx.KEY_BIND_ID)));
        String r10 = r7.getString(r7.getColumnIndex(CampaignEx.KEY_ADCHOICE));
        if (TextUtils.isEmpty(r10) == true) goto L22;
        r3.setAdchoice(CampaignEx.a.c(r10));
    L22:
        r3.setAdchoiceSizeHeight(r7.getInt(r7.getColumnIndex("adchoice_size_height")));
        r3.setAdchoiceSizeWidth(r7.getInt(r7.getColumnIndex("adchoice_size_width")));
        r3.setPlct(r7.getLong(r7.getColumnIndex(CampaignEx.JSON_KEY_PLCT)));
        r3.setPlctb(r7.getLong(r7.getColumnIndex(CampaignEx.JSON_KEY_PLCTB)));
        r3.setCandidateCacheTime(r7.getLong(r7.getColumnIndex(CampaignEx.JSON_KEY_C_C_TIME)));
        r3.setAdZip(r7.getString(r7.getColumnIndex("ad_zip")));
        r3.setAdHtml(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_AD_HTML)));
        r3.setBannerUrl(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_BANNER_URL)));
        r3.setBannerHtml(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_BANNER_HTML)));
        r3.setCreativeId(r7.getLong(r7.getColumnIndex(CampaignEx.JSON_KEY_CREATIVE_ID)));
        r3.setVidCrtvId(r7.getLong(r7.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_CREATIVE_ID)));
        r3.setEcCrtvId(r7.getLong(r7.getColumnIndex(CampaignEx.JSON_KEY_EC_CREATIVE_ID)));
        r3.setEcTemplateId(r7.getLong(r7.getColumnIndex(CampaignEx.JSON_KEY_EC_TEMP_ID)));
        if (r7.getInt(r7.getColumnIndex("is_bid_campaign")) != 1) goto L25;
        boolean r11 = true;
    L26:
        r3.setIsBidCampaign(r11);
        r3.setBidToken(r7.getString(r7.getColumnIndex("bid_token")));
        r3.setMraid(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_MRAID)));
        if (r7.getInt(r7.getColumnIndex("is_mraid_campaign")) != 1) goto L29;
        r4 = true;
    L29:
        r3.setIsMraid(r4);
        r3.setOmid(r7.getString(r7.getColumnIndex(CampaignEx.KEY_OMID)));
        r3.setReady_rate(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_READY_RATE)));
        r3.setExt_data(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_EXT_DATA)));
        r3.setNscpt(r7.getInt(r7.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_NSCPT)));
        r3.setReq_ext_data(r7.getString(r7.getColumnIndex(com.mbridge.msdk.foundation.entity.b.JSON_KEY_REQ_EXT_DATA)));
        r3.setReadyState(r7.getInt(r7.getColumnIndex("readyState")));
        r3.setLoadTimeoutState(r7.getInt(r7.getColumnIndex("load_timeout")));
        r3.setPlacementId(r7.getString(r7.getColumnIndex("placement_id")));
        r3.setMaitve(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_MAITVE)));
        r3.setMaitve_src(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_MAITVESRC)));
        r3.setFlb(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_FLB)));
        r3.setFlbSkipTime(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_FLB_SKIP_TIME)));
        r3.setCbd(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_CBD)));
        r3.setVst(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_VST)));
        r3.setUseSkipTime(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_USE_SKIP_TIME)));
        r3.setProgressBarShow(r7.getColumnIndex(CampaignEx.JSON_KEY_PROG_BAR));
        r3.setAdSpaceT(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T)));
        r3.setVcn(r7.getInt(r7.getColumnIndex("vcn")));
        r3.setTokenRule(r7.getInt(r7.getColumnIndex("token_r")));
        r3.setEncryptPrice(r7.getString(r7.getColumnIndex("encrypt_p")));
        r3.setVideoCheckType(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_CHECK_TYPE)));
        r3.setVideoCtnType(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_CTN_TYPE)));
        r3.setRsIgnoreCheckRuleByString(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_RS_IGNORE_CHECK_RULE)));
        r3.setVideoCompleteTime(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_VIDEO_COMPLETE_TIME)));
        r3.setAabEntity(AabEntity.parser(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_AAB))));
        r3.setPrivacyUrl(r7.getString(r7.getColumnIndex(CampaignEx.JSON_KEY_PRIVACY_URL)));
        r3.setPrivacyButtonTemplateVisibility(r7.getInt(r7.getColumnIndex("privacy_button_video")));
        r3.setImpReportType(r7.getInt(r7.getColumnIndex(CampaignEx.JSON_KEY_IMP_REPORT_TYPE)));
        r3.setAutoShowStoreMiniCard(r7.getInt(r7.getColumnIndex("auto_minicard")));
        r3.setShowStoreMiniCardDelayTime(r7.getInt(r7.getColumnIndex("mincard_trigger_time")));
        r3.setFilterAdsVideoCallState(r7.getInt(r7.getColumnIndex(CampaignEx.KEY_SECOND_FILTER_AD_VIDEO_CALL_STATE)));
        r3.setSecondRequestIndex(r7.getInt(r7.getColumnIndex("r_index")));
        r3.setSecondShowIndex(r7.getInt(r7.getColumnIndex("s_show_index")));
        r3.setFilterCallBackState(r7.getInt(r7.getColumnIndex(CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE)));
        r3.setFilterAdsShowCallState(r7.getInt(r7.getColumnIndex(CampaignEx.KEY_SECOND_FILTER_AD_SHOW_CALL_STATE)));
        r3.setLocalCheckShow(r7.getInt(r7.getColumnIndex(CampaignEx.KEY_LOCAL_CHECK_STATE)));
        r3.setLocalAllowTrackClick(r7.getInt(r7.getColumnIndex(CampaignEx.KEY_LOCAL_ALLOW_TRACK_CLICK)));
        return r3;
    L25:
        r11 = false;
    L12:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L19;
        q0.b("CampaignDao", e.getLocalizedMessage());
        goto L19
    L36:
        return null;
    }

    public synchronized void a(String r4, String r5) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            monitor-enter(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r0 != 0) goto L31
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            if (r0 == 0) goto Le
            goto L31
        Le:
            java.lang.String r0 = "unitid = ? AND bid_token = ? AND bid_token IS NOT NULL"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5}     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            android.content.ContentValues r5 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            r5.<init>()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.lang.String r1 = "readyState"
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            r5.put(r1, r2)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            android.database.sqlite.SQLiteDatabase r1 = r3.getWritableDatabase()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            java.lang.String r2 = "campaign"
            r1.update(r2, r5, r0, r4)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            goto L3c
        L2d:
            r4 = move-exception
            goto L3e
        L2f:
            r4 = move-exception
            goto L33
        L31:
            monitor-exit(r3)
            return
        L33:
            java.lang.String r4 = r4.getLocalizedMessage()     // Catch: java.lang.Throwable -> L2d
            java.lang.String r5 = "CampaignDao"
            com.mbridge.msdk.foundation.tools.q0.b(r5, r4)     // Catch: java.lang.Throwable -> L2d
        L3c:
            monitor-exit(r3)
            return
        L3e:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2d
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.e.a(java.lang.String, java.lang.String):void");
    }
}
