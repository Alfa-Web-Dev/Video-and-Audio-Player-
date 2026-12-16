package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.utils.wr;
import com.vungle.ads.internal.protos.Sdk;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nih {
    private static boolean dvi = false;
    public static final Set<String> nf = null;
    public static mug qam;
    private String cd;
    private String jdl;
    private boolean lej;
    private boolean mug;
    private int nih;
    private int no;
    private String oe;

    @Nullable
    private String qgq;
    private com.bytedance.sdk.openadsdk.core.cd.lej.lej qi;
    private volatile ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.core.lej.no.qam> rmk;

    @NonNull
    private String sh;

    @NonNull
    private String wc;
    private int xi;

    private static class qam {
        private static final nih qam = null;

        static {
            qam = new nih(null);
        }

        static /* synthetic */ nih qam() {
            return qam;
        }
    }

    static {
        nf = new AnonymousClass1();
    }

    /* synthetic */ nih(AnonymousClass1 r3) {
        this();
    }

    public static void as() {
        if (Build.VERSION.SDK_INT == 26) goto L5;
        return;
    L5:
        if ("MI 6".equals(Build.MODEL) == false) goto L9;
        dvi = true;
        return;
    }

    public static boolean ev() {
        return dvi;
    }

    public static int jdl() {
        String r3 = qam("domain_index", Long.MAX_VALUE);     // Catch: Throwable -> L7
        if (TextUtils.isEmpty(r3) == true) goto L9;
        return Integer.valueOf(r3).intValue();
    L9:
        return 0;
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5sQyxaM6OY9lZiQk=", 205);
        th.getMessage();
        return 0;
    }

    @NonNull
    public static nih nf() {
        return qam.qam();
    }

    static /* synthetic */ void qam(nih r3, String r4) {
        r3.xi(r4);
    }

    public static int wc() {
        String r3 = qam("config_fail_times", Long.MAX_VALUE);     // Catch: Throwable -> L7
        if (TextUtils.isEmpty(r3) == true) goto L9;
        return Integer.valueOf(r3).intValue();
    L9:
        return 0;
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5tgyyb86HbNZUgCWpJV79", Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE);
        th.getMessage();
        return 0;
    }

    public boolean bb() {
        return "com.union_test.internationad".equals(wr.wc());
    }

    @Nullable
    public String cd() {
        return this.qgq;
    }

    public InputStream dvi() {
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5tBOsQMSPRO9woDiuOE76HoERuWjK", 313);
        th.getMessage();
        return null;
    L4:
        if (this.no != 0) goto L6;
        return null;
    L6:
        return com.bytedance.sdk.openadsdk.nf.qam.nf();
    }

    public void jgs() {
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "SesgmhW5SsuJSdx+gB6zLXfnPoEGsmzVr0jd", 630);
        th.getMessage();
        return;
    L3:
        if (this.rmk != null) goto L5;
        return;
    L5:
        if (this.rmk.size() != 0) goto L15;
        this.rmk = null;     // Catch: Throwable -> L8
        return;
    }

    public boolean lej() {
        return com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_global_file", "sdk_activate_init", true);
    }

    public boolean mug() {
        int r3 = this.nih;
        if (r3 < (-1)) goto L8;
        if (r3 > 1) goto L8;
        return false;
    L8:
        return true;
    }

    public boolean nih() {
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "Uv0MhROVasiOeNJciAg=", 301);
        th.getMessage();
        return false;
    L4:
        if (this.no != 0) goto L6;
        return false;
    L6:
        return com.bytedance.sdk.openadsdk.nf.qam.qam();
    }

    public String no() {
        String r3 = this.jdl;
        if (r3 == null) goto L5;
        return r3;
    L5:
        String r4 = qam("mediation_info", Long.MAX_VALUE);
        this.jdl = r4;
        if (r4 != null) goto L9;
        this.jdl = "";
    L9:
        return this.jdl;
    }

    public int oe() {
        return this.nih;
    }

    @NonNull
    public String qgq() {
        if (TextUtils.isEmpty(this.wc) == false) goto L6;
        this.wc = qam(xp.qam());
    L6:
        return this.wc;
    }

    public com.bytedance.sdk.openadsdk.core.cd.lej.lej qi() {
        if (this.qi != null) goto L6;
        this.qi = new com.bytedance.sdk.openadsdk.core.cd.lej.lej(10, 8);
    L6:
        return this.qi;
    }

    public boolean qz() {
        return "5001121".contains(this.sh);
    }

    public boolean rmk() {
        return true;
    }

    @Nullable
    public String sh() {
        if (TextUtils.isEmpty(this.sh) == false) goto L8;
        String r3 = qam("app_id", Long.MAX_VALUE);
        if (TextUtils.isEmpty(r3) == true) goto L8;
        this.sh = r3;
    L8:
        return this.sh;
    }

    public String sks() {
        return this.oe;
    }

    public String vpf() {
        if (TextUtils.isEmpty(this.cd) == false) goto L5;
        String r3 = com.bytedance.sdk.openadsdk.utils.oe.qam();
        this.cd = r3;
        if (TextUtils.isEmpty(r3) == false) goto L9;
        String r4 = String.valueOf(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.utils.oe.qam(r4);
        this.cd = r4;
        return r4;
    L9:
        return this.cd;
    L5:
        return this.cd;
    }

    public int xi() {
        return this.no;
    }

    public boolean xp() {
        return nf.contains(this.sh);
    }

    private nih() {
        this.lej = false;
        this.xi = 0;
        this.nih = -1;
        this.rmk = null;
    }

    private static JSONObject oe(String r5) {
        String r6 = com.bytedance.sdk.openadsdk.bb.sh.qam.nf("sp_global_file", r5, null);
        if (TextUtils.isEmpty(r6) == false) goto L10;
        return null;
    L10:
        return new JSONObject(r6);
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5owKwYMO2S9tIiQ==", 487);
        com.bytedance.sdk.component.utils.vpf.lej("TTAD.GlobalInfo", e.getMessage());
        return null;
    }

    public static void qam(mug r3) {
        qam = r3;
    }

    private void xi(String r8) {
        if (TextUtils.isEmpty(this.qgq) == false) goto L37;
        this.qgq = r8;
        return;
    L37:
        HashMap r3 = new HashMap();     // Catch: Throwable -> L13
        JSONArray r4 = new JSONArray(this.qgq);     // Catch: Throwable -> L13
        int r5 = 0;
        int r6 = 0;
    L7:
        if (r6 >= r4.length()) goto L16;
        JSONObject r7 = r4.optJSONObject(r6);     // Catch: Throwable -> L13
        if (r7 == null) goto L15;
        String r9 = r7.optString("name");     // Catch: Throwable -> L13
        if (TextUtils.isEmpty(r9) == true) goto L15;
        r3.put(r9, r7);     // Catch: Throwable -> L13
    L15:
        r6 = r6 + 1;     // Catch: Throwable -> L13
        goto L7
    L16:
        JSONArray r10 = new JSONArray(r8);     // Catch: Throwable -> L13
    L18:
        if (r5 >= r10.length()) goto L27;
        JSONObject r11 = r10.optJSONObject(r5);     // Catch: Throwable -> L13
        if (r11 == null) goto L26;
        String r12 = r11.optString("name");     // Catch: Throwable -> L13
        String r13 = r11.optString("value");     // Catch: Throwable -> L13
        if (TextUtils.isEmpty(r12) == true) goto L26;
        if (TextUtils.isEmpty(r13) == true) goto L26;
        r3.put(r12, r11);     // Catch: Throwable -> L13
    L26:
        r5 = r5 + 1;     // Catch: Throwable -> L13
        goto L18
    L27:
        Collection r14 = r3.values();     // Catch: Throwable -> L13
        JSONArray r15 = new JSONArray();     // Catch: Throwable -> L13
        Iterator r16 = r14.iterator();     // Catch: Throwable -> L13
    L29:
        if (r16.hasNext() == false) goto L31;
        r15.put((JSONObject) r16.next());     // Catch: Throwable -> L13
        goto L29
    L31:
        this.qgq = r15.toString();     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "Vus/kgaJesKSbtZJjQ==", 386);
        th.getMessage();
    }

    public void lej(int r3) {
        this.no = r3;
        com.bytedance.sdk.openadsdk.nf.qam.qam(r3);
    }

    public void nf(boolean r3) {
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_global_file", "sdk_activate_init", Boolean.valueOf(r3));
    }

    public static void nf(int r3) {
        if (r3 < 0) goto L5;
        qam("config_fail_times", String.valueOf(r3));
        return;
    }

    public boolean qam() {
        return this.mug;
    }

    public void lej(@Nullable final String r3) {
        dvi(r3);
        if (com.bytedance.sdk.openadsdk.utils.il.wc() == false) goto L6;
        cd.nf().post(new AnonymousClass2(this, r3));
        return;
    L6:
        xi(r3);
    }

    public void nf(String r3) {
        this.jdl = r3;
        if (TextUtils.isEmpty(r3) == true) goto L6;
        qam("mediation_info", r3);
        return;
    }

    public void qam(boolean r3) {
        this.mug = r3;
    }

    public void qgq(String r3) {
        this.oe = r3;
    }

    private static void dvi(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        if (r3.length() <= 1000) goto L12;
        mug r4 = qam;
        if (r4 == null) goto L9;
        r4.qam(4000, "Data is very long, the longest is 1000");
    L9:
        com.bytedance.sdk.component.utils.vpf.lej("TTAD.GlobalInfo", "Data is very long, the longest is 1000");
        return;
    }

    private static void nih(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        mug r4 = qam;
        if (r4 == null) goto L7;
        r4.qam(4000, "appid cannot be empty");
    L7:
        com.bytedance.sdk.component.utils.vpf.lej("TTAD.GlobalInfo", "appid cannot be empty");
    }

    public static boolean no(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return false;
    L6:
        if (r3.contains("sp_full_screen_video") == false) goto L8;
    L16:
        return false;
    L8:
        if (r3.contains("sp_reward_video") == true) goto L16;
        if (r3.contains("tt_openad") == true) goto L16;
        if (r3.contains("pag_sp_bad_par") == true) goto L16;
        return true;
    }

    public static void qam(int r3) {
        if (r3 < 0) goto L5;
        qam("domain_index", String.valueOf(r3));
        return;
    }

    public void jdl(int r3) {
        this.xi = r3;
    }

    public void qam(@NonNull String r3) {
        nih(r3);
        this.sh = r3;
        if (TextUtils.isEmpty(r3) == true) goto L6;
        qam("app_id", r3);
        return;
    }

    public void sh(int r3) {
        this.nih = r3;
    }

    public void wc(String r5) {
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "SesgmhW5SsuPWdJZoBizPF7gKIc=", 617);
        return;
    L3:
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        if (this.rmk == null) goto L15;
        this.rmk.remove(r5);     // Catch: Throwable -> L8
        return;
    }

    public static Pair<String, Long> sh(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L13;
        return null;
    L13:
        JSONObject r6 = oe(r5);     // Catch: JSONException -> L10
        if (r6 != null) goto L8;
        return null;
    L8:
        long r3 = r6.getLong("time");     // Catch: JSONException -> L10
        return new Pair(r6.getString("value"), Long.valueOf(r3));
    L10:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5owKwYMO2S9tIiSGhIUk=", 559);
        com.bytedance.sdk.component.utils.vpf.lej("TTAD.GlobalInfo", e.getMessage());
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.lej.no.qam jdl(String r5) {
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5tg+zesKEZt5OmBSuLUk=", 576);
        return null;
    L3:
        if (this.rmk == null) goto L13;
        if (r5 == null) goto L14;
        return this.rmk.get(r5);
    L14:
        return null;
    L13:
        return null;
    }

    public void lej(boolean r3) {
        this.lej = r3;
    }

    private String qam(Context r6) {
        PackageManager r3 = r6.getApplicationContext().getPackageManager();     // Catch: Throwable -> L5 PackageManager.NameNotFoundException -> L7
        return (String) r3.getApplicationLabel(r3.getApplicationInfo(r6.getPackageName(), 128));
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5tBOsZc6DS8NUgx+OKVbr", 277);
        return "";
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5tBOsZc6DS8NUgx+OKVbr", 278);
        return "";
    }

    public static void qam(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L15;
        JSONObject r5 = new JSONObject();     // Catch: JSONException -> L9
        r5.put("value", r4);     // Catch: JSONException -> L9
        r5.put("time", System.currentTimeMillis());     // Catch: JSONException -> L9
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_global_file", r3, r5.toString());     // Catch: JSONException -> L9
        return;
    L9:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "SOs5owKwYMO2S9tIiQ==", 503);
        com.bytedance.sdk.component.utils.vpf.lej("TTAD.GlobalInfo", e.getMessage());
        return;
    }

    public static String qam(String r6, long r7) {
        if (TextUtils.isEmpty(r6) == false) goto L15;
        return null;
    L15:
        JSONObject r8 = oe(r6);     // Catch: JSONException -> L12
        if (r8 != null) goto L8;
        return null;
    L8:
        long r3 = r8.getLong("time");     // Catch: JSONException -> L12
        if ((System.currentTimeMillis() - r3) > r7) goto L14;
        return r8.getString("value");
    L14:
        return null;
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5owKwYMO2S9tIiQ==", 534);
        com.bytedance.sdk.component.utils.vpf.lej("TTAD.GlobalInfo", e.getMessage());
        goto L14
    }

    public void qam(String r4, com.bytedance.sdk.openadsdk.core.lej.no.qam r5) {
    L18:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "SOs5tg+zesKEZt5OmBSuLUk=", 601);
        return;
    L3:
        if (TextUtils.isEmpty(r4) == true) goto L34;
        if (r5 == null) goto L35;
    L20:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "SOs5tg+zesKEZt5OmBSuLUk=", 597);     // Catch: Throwable -> L18
        return;
    L6:
        if (this.rmk != null) goto L23;
        monitor-enter(nih.class);     // Catch: Throwable -> L18 Exception -> L20
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18 Exception -> L20
    L10:
        if (this.rmk != null) goto L14;
        this.rmk = new ConcurrentHashMap();     // Catch: Throwable -> L12
    L14:
        monitor-exit(nih.class);     // Catch: Throwable -> L12
    L23:
        if (this.rmk == null) goto L36;
        this.rmk.put(r4, r5);     // Catch: Throwable -> L18 Exception -> L20
        return;
    L36:
        return;
    L35:
        return;
    }
}
