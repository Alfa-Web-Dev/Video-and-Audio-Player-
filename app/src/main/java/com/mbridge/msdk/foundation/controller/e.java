package com.mbridge.msdk.foundation.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class e implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f53486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f53487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f53488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f53489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f53490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f53491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f53492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f53493k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f53494l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f53495m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f53496n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f53497o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final SharedPreferences f53498p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<String> f53499q;

    public interface a {
        void a();
    }

    public e(Context r9) {
        this.f53483a = "";
        this.f53484b = "";
        this.f53485c = "";
        this.f53486d = "";
        this.f53487e = "";
        this.f53488f = 0;
        this.f53489g = 0;
        this.f53490h = false;
        this.f53499q = Arrays.asList(new String[]{"IABTCF_gdprApplies", AndroidTcfDataSource.TCF_TCSTRING_KEY, "IABTCF_VendorConsents", "IABTCF_PurposeConsents", "IABTCF_AddtlConsent", "IABTCF_DisclosedVendors", "IABTCF_PolicyVersion"});
        SharedPreferences r10 = PreferenceManager.getDefaultSharedPreferences(r9.getApplicationContext());
        this.f53498p = r10;
        if (r10 == null) goto L5;
        r10.registerOnSharedPreferenceChangeListener(this);
    L5:
        a();
    }

    private void a() {
        SharedPreferences r3 = this.f53498p;
        if (r3 == null) goto L6;
        d(r3.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, ""));
        b(this.f53498p.getInt("IABTCF_gdprApplies", 0));
        c(this.f53498p.getString("IABTCF_PurposeConsents", ""));
        e(this.f53498p.getString("IABTCF_VendorConsents", ""));
        b(this.f53498p.getString("IABTCF_AddtlConsent", ""));
        a(this.f53498p.getInt("IABTCF_PolicyVersion", 0));
        f(this.f53498p.getString("IABTCF_DisclosedVendors", ""));
        return;
    }

    public String b() {
        return this.f53483a;
    }

    public void c(String r3) {
        this.f53491i = a(r3, 1);
        this.f53492j = a(r3, 2);
        this.f53484b = r3;
    }

    public void d(String r3) {
        this.f53483a = r3;
    }

    public void e(String r3) {
        this.f53493k = a(r3, 867);
        this.f53485c = r3;
    }

    public void f(String r3) {
        this.f53496n = a(r3, 867);
        this.f53487e = r3;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences r11, String r12) {
    L10:
        th = move-exception;
        q0.b("TCStringManager", th.getMessage());
        return;
    L4:
        if (TextUtils.isEmpty(r12) == true) goto L45;
        List<String> r7 = this.f53499q;     // Catch: Throwable -> L10
        if (r7 == null) goto L14;
        if (r7.contains(r12) == true) goto L14;
        return;
    L14:
        switch(r12.hashCode()) {
            case -2004976699: goto L35;
            case -1595774028: goto L32;
            case -1573968861: goto L29;
            case 83641339: goto L26;
            case 1218895378: goto L23;
            case 1342914771: goto L20;
            case 1450203731: goto L17;
            default: goto L37;
        };
    L37:
        a r13 = this.f53497o;     // Catch: Throwable -> L10
        if (r13 == null) goto L47;
        r13.a();     // Catch: Throwable -> L10
        return;
    L47:
        return;
    L17:
        if (r12.equals("IABTCF_VendorConsents") == false) goto L37;
        e(r11.getString("IABTCF_VendorConsents", ""));     // Catch: Throwable -> L10
        goto L37
    L20:
        if (r12.equals("IABTCF_AddtlConsent") == false) goto L37;
        b(r11.getString("IABTCF_AddtlConsent", ""));     // Catch: Throwable -> L10
        goto L37
    L23:
        if (r12.equals(AndroidTcfDataSource.TCF_TCSTRING_KEY) == false) goto L37;
        d(r11.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, ""));     // Catch: Throwable -> L10
        goto L37
    L26:
        if (r12.equals("IABTCF_gdprApplies") == false) goto L37;
        b(r11.getInt("IABTCF_gdprApplies", 0));     // Catch: Throwable -> L10
        goto L37
    L29:
        if (r12.equals("IABTCF_DisclosedVendors") == false) goto L37;
        f(r11.getString("IABTCF_DisclosedVendors", ""));     // Catch: Throwable -> L10
        goto L37
    L32:
        if (r12.equals("IABTCF_PolicyVersion") == false) goto L37;
        a(r11.getInt("IABTCF_PolicyVersion", 0));     // Catch: Throwable -> L10
        goto L37
    L35:
        if (r12.equals("IABTCF_PurposeConsents") == false) goto L37;
        c(r11.getString("IABTCF_PurposeConsents", ""));     // Catch: Throwable -> L10
        goto L37
    }

    public void b(int r3) {
        this.f53488f = r3;
    }

    public void b(String r5) {
        this.f53486d = r5;
        if (TextUtils.isEmpty(r5) == false) goto L7;
        this.f53494l = true;
        return;
    L7:
        if (MBridgeConstans.GOOGLE_ATP_ID != (-1)) goto L10;
        this.f53495m = false;
        return;
    L10:
        this.f53495m = true;
        String[] r3 = r5.split("~");     // Catch: Throwable -> L17
        if (r3.length > 1) goto L14;
        return;
    L14:
        if (TextUtils.isEmpty(r3[1]) == false) goto L19;
        this.f53494l = false;     // Catch: Throwable -> L17
        return;
    L19:
        this.f53494l = r5.contains(String.valueOf(MBridgeConstans.GOOGLE_ATP_ID));     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        q0.b("TCStringManager", th.getMessage());
    }

    public boolean c() {
        boolean r3 = true;
        if (this.f53488f != 0) goto L7;
        a(true);
        return this.f53490h;
    L7:
        if (MBridgeConstans.VERIFY_ATP_CONSENT == false) goto L25;
        if (this.f53495m == true) goto L11;
    L13:
        boolean r4 = false;
    L15:
        if (this.f53493k == true) goto L18;
        if (r4 == true) goto L18;
    L22:
        r3 = false;
    L23:
        a(r3);
    L47:
        return this.f53490h;
    L18:
        if (this.f53491i == false) goto L22;
        if (this.f53492j == false) goto L22;
    L11:
        if (this.f53494l == false) goto L13;
        r4 = true;
        goto L15
    L25:
        if (this.f53489g < 5) goto L38;
        if (this.f53496n == true) goto L29;
    L35:
        r3 = false;
    L36:
        a(r3);
        goto L47
    L29:
        if (this.f53493k == false) goto L35;
        if (this.f53491i == false) goto L35;
        if (this.f53492j == false) goto L35;
    L38:
        if (this.f53493k == true) goto L40;
    L44:
        r3 = false;
    L45:
        a(r3);
        goto L47
    L40:
        if (this.f53491i == false) goto L44;
        if (this.f53492j == false) goto L44;
        goto L44
    }

    public void a(a r3) {
        if (r3 == null) goto L5;
        this.f53497o = r3;
        return;
    }

    public void a(int r3) {
        this.f53489g = r3;
    }

    public void a(boolean r3) {
        this.f53490h = r3;
    }

    private boolean a(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        return r3.matches("[01]+");
    }

    private boolean a(String r3, int r4) {
        if (a(r3) == true) goto L5;
    L11:
        return false;
    L5:
        if (r4 > r3.length()) goto L11;
        if (r4 < 1) goto L11;
        if ('1' != r3.charAt(r4 - 1)) goto L11;
        return true;
    }
}
