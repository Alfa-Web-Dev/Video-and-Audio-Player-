package com.mbridge.msdk.foundation.controller.authoritycontroller;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.e;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.OnCompletionListener;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f53447h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f53448i = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<String> f53449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected AuthorityInfoBean f53450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f53454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f53455g;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f53456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OnCompletionListener f53457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f53458c;

        a(b r3, Context r4, OnCompletionListener r5) {
            this.f53458c = r3;
            this.f53456a = r4;
            this.f53457b = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.a(this.f53458c, this.f53456a);
            this.f53457b.onCompletion();
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.authoritycontroller.b$b, reason: collision with other inner class name */
    class C0250b implements e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f53459a;

        C0250b(b r3) {
            this.f53459a = r3;
        }

        @Override // com.mbridge.msdk.foundation.controller.e.a
        public void a() {
            b.a(this.f53459a);
        }
    }

    static {
    }

    protected b() {
        this.f53449a = new ArrayList();
        this.f53451c = 3;
        this.f53452d = 0;
        this.f53453e = 0;
        this.f53454f = "";
        h();
    }

    static /* synthetic */ void a(b r3, Context r4) {
        r3.a(r4);
    }

    public static void b(boolean r3) {
        f53448i = r3;
    }

    public static boolean i() {
        return f53447h;
    }

    public static boolean j() {
        return f53448i;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void k() {
        boolean r3 = this.f53455g.c();
        b(this.f53455g.b());
        if (r3 == false) goto L5;
        int r4 = 1;
    L6:
        d(r4);
        this.f53450b.authDeviceIdStatus(r3 ? 1 : 0);
        return;
    L5:
        r4 = 2;
        goto L6
    }

    protected abstract int a(g r3, String r4);

    public int c() {
        return this.f53452d;
    }

    public int d() {
        return this.f53453e;
    }

    public int e() {
        return this.f53451c;
    }

    public String f() {
        return this.f53454f;
    }

    public String g() {
        JSONArray r3 = new JSONArray();
        g r4 = h.b().c();
        int r5 = 0;
    L4:
        if (r5 >= this.f53449a.size()) goto L12;
        JSONObject r6 = new JSONObject();
        r6.put("keyname", String.valueOf(this.f53449a.get(r5)));     // Catch: JSONException -> L8
        r6.put("client_status", a(this.f53449a.get(r5)));     // Catch: JSONException -> L8
        r6.put("server_status", a(r4, this.f53449a.get(r5)));     // Catch: JSONException -> L8
        r3.put(r6);     // Catch: JSONException -> L8
    L10:
        r5 = r5 + 1;
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L10
    L12:
        return r3.toString();
    }

    protected void h() {
        AuthorityInfoBean r3 = new AuthorityInfoBean();
        this.f53450b = r3;
        r3.authGenDataStatus(1);     // Catch: Exception -> L5
        this.f53450b.authDeviceIdStatus(1);     // Catch: Exception -> L5
        this.f53450b.authSerialIdStatus(1);     // Catch: Exception -> L5
        this.f53450b.authOtherDataStatus(1);     // Catch: Exception -> L5
        this.f53449a.add(MBridgeConstans.AUTHORITY_GENERAL_DATA);     // Catch: Exception -> L5
        this.f53449a.add(MBridgeConstans.AUTHORITY_DEVICE_ID);     // Catch: Exception -> L5
        this.f53449a.add(MBridgeConstans.AUTHORITY_SERIAL_ID);     // Catch: Exception -> L5
        this.f53449a.add(MBridgeConstans.AUTHORITY_OTHER);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        q0.b("SDKAuthorityController", e.getMessage());
    }

    static /* synthetic */ void a(b r3) {
        r3.k();
    }

    private void d(int r3) {
        int r4 = 1;
        if (r3 == 1) goto L6;
        r4 = 2;
    L6:
        this.f53451c = r4;
    }

    public boolean b() {
        int r3 = this.f53451c;
        if (r3 != 1) goto L5;
    L9:
        return true;
    L5:
        if (r3 == 3) goto L9;
        return false;
    }

    public void c(int r3) {
        this.f53453e = r3;
    }

    public static void a(boolean r3) {
        f53447h = r3;
    }

    public void b(int r3) {
        this.f53452d = r3;
    }

    private void b(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        this.f53454f = r3;
        return;
    }

    public AuthorityInfoBean a() {
        AuthorityInfoBean r3 = this.f53450b;
        if (r3 == null) goto L5;
        return r3;
    L5:
        AuthorityInfoBean r4 = new AuthorityInfoBean();
        r4.a(1);
        return r4;
    }

    public void a(int r3) {
        int r4 = 1;
        if (r3 == 1) goto L6;
        r4 = 2;
    L6:
        this.f53451c = r4;
        if (this.f53450b == null) goto L10;
        d(r3);
        return;
    }

    public void a(Context r3, OnCompletionListener r4) {
        if (r4 == null) goto L5;
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new a(this, r3, r4));
        return;
    L5:
        a(r3);
    }

    protected int a(String r3) {
    L8:
        e = move-exception;
        q0.b("SDKAuthorityController", e.getMessage());
        return 0;
    L3:
        if (TextUtils.isEmpty(r3) == true) goto L14;
        AuthorityInfoBean r4 = this.f53450b;     // Catch: Exception -> L8
        if (r4 == null) goto L15;
        return r4.getStatusByKey(r3);
    L15:
        return 0;
    L14:
        return 0;
    }

    public void a(String r3, int r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        if (this.f53450b == null) goto L42;
        r3.getClass();
        byte r5 = -1;
        switch(r3.hashCode()) {
            case -1262204598: goto L26;
            case -1133763064: goto L22;
            case -663505496: goto L18;
            case 1026848797: goto L14;
            case 1564683028: goto L10;
            default: goto L29;
        };
    L29:
        switch(r5) {
            case 0: goto L39;
            case 1: goto L37;
            case 2: goto L35;
            case 3: goto L33;
            case 4: goto L31;
            default: goto L43;
        };
    L31:
        this.f53450b.authOtherDataStatus(r4);
        return;
    L33:
        this.f53450b.authGenDataStatus(r4);
        return;
    L35:
        this.f53450b.authDeviceIdStatus(r4);
        return;
    L37:
        this.f53450b.a(r4);
        return;
    L39:
        this.f53450b.authSerialIdStatus(r4);
        return;
    L43:
        return;
    L10:
        if (r3.equals(MBridgeConstans.AUTHORITY_OTHER) == false) goto L29;
        r5 = 4;
        goto L29
    L14:
        if (r3.equals(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L29;
        r5 = 3;
        goto L29
    L18:
        if (r3.equals(MBridgeConstans.AUTHORITY_DEVICE_ID) == false) goto L29;
        r5 = 2;
        goto L29
    L22:
        if (r3.equals(MBridgeConstans.AUTHORITY_ALL_INFO) == false) goto L29;
        r5 = 1;
        goto L29
    L26:
        if (r3.equals(MBridgeConstans.AUTHORITY_SERIAL_ID) == false) goto L29;
        r5 = 0;
        goto L29
    }

    private void a(Context r3) {
    L5:
        th = move-exception;
        q0.b("SDKAuthorityController", th.getMessage());
        return;
    L3:
        if (this.f53455g != null) goto L7;
        e r4 = new e(r3);     // Catch: Throwable -> L5
        this.f53455g = r4;     // Catch: Throwable -> L5
        r4.a(new C0250b(this));     // Catch: Throwable -> L5
    L7:
        k();     // Catch: Throwable -> L5
    }
}
