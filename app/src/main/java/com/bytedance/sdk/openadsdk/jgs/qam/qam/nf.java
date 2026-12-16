package com.bytedance.sdk.openadsdk.jgs.qam.qam;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.fa;
import com.bytedance.sdk.openadsdk.core.model.as;
import com.bytedance.sdk.openadsdk.core.model.hvj;
import com.bytedance.sdk.openadsdk.core.model.mug;
import com.bytedance.sdk.openadsdk.core.model.wc;
import com.bytedance.sdk.openadsdk.core.qi;
import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.il;
import com.bytedance.sdk.openadsdk.utils.jdl;
import com.bytedance.sdk.openadsdk.utils.sks;
import com.bytedance.sdk.openadsdk.utils.wr;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nf implements lej {
    private final WeakReference<Context> lej;
    protected int nf;
    protected String qam;

    public nf(Context r3, String r4) {
        this.lej = new WeakReference(r3);
        this.qam = r4;
        "====tag===".concat(String.valueOf(r4));
        if (xp.qam() != null) goto L6;
        xp.nf(r3);
        return;
    }

    static /* synthetic */ void qam(nf r3, as r4) {
        r3.sh(r4);
    }

    private void sh(as r11) {
        if (nf(r11) == false) goto L7;
        r11.wc(true);
        jdl.qam(r11);
        return;
    L7:
        if (qam(r11, false) == false) goto L11;
        jdl.qam(r11);
        return;
    L11:
        if (lej(r11) == false) goto L15;
        r11.wc(true);
        jdl.qam(r11);
        return;
    L15:
        if (r11.ft() == null) goto L17;
        return;
    L17:
        if (r11.cf() == null) goto L21;
        fa.qam(qam(), r11, wr.qam(this.qam), null, null, this.qam, true, r11.cf());
        r11.wc(true);
        jdl.qam(r11);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.jgs.qam.qam.lej
    public boolean lej(as r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        wc r3 = r4.ft();
        if (r3 != null) goto L9;
        return false;
    L9:
        return qam(qam(), r4, r3.qam(), r3.lej());
    }

    public boolean nf(as r12) {
        mug r6 = r12.iji();
        if (r6 != null) goto L5;
        return false;
    L5:
        HashMap r4 = new HashMap();
        qam(r12, r4);
        String r3 = r6.qam();
        if (qam.qam(qam(), r3, r12, wr.nf(r12), r4, true) == false) goto L9;
        return true;
    L9:
        if (fa.qam(qam(), r12, wr.qam(this.qam), null, null, this.qam, true, r6.nf()) == false) goto L12;
        com.bytedance.sdk.openadsdk.sh.lej.qam(r12, this.qam, "open_fallback_url", r4, null);
        return true;
    L12:
        return false;
    }

    public static boolean qam(Context r10, String r11, String r12, String r13, as r14, int r15) {
        if (TextUtils.isEmpty(r13) == false) goto L5;
    L7:
        JSONObject r4 = new JSONObject();
        r4.put("from_web", r15);     // Catch: Throwable -> L10
    L13:
        if (TextUtils.isEmpty(r11) == true) goto L19;
        Intent r16 = new Intent("android.intent.action.VIEW", Uri.parse(r11));     // Catch: Throwable -> L16
        r16.setFlags(268435456);     // Catch: Throwable -> L16
        r10.startActivity(r16);     // Catch: Throwable -> L16
        qam(r14, r13, r4);     // Catch: Throwable -> L16
        jdl.qam(r14);     // Catch: Throwable -> L16
        return true;
    L16:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "fN4JmhSyRciBTtJPohS3", "XOE5miSzZsCMT+dRjQiCMWvvLp4Cu2zpgUfSfIIVlTpX", 95);
    L19:
        if (r10 == null) goto L40;
        if (r12 == null) goto L40;
        if (TextUtils.isEmpty(r12) == true) goto L40;
        Intent r17 = new Intent("android.intent.action.VIEW");     // Catch: Throwable -> L34
        Uri r18 = Uri.parse("market://details?id=".concat(r12));     // Catch: Throwable -> L34
        r17.setData(r18);     // Catch: Throwable -> L34
        Iterator<ResolveInfo> r19 = r10.getPackageManager().queryIntentActivities(r17, 65536).iterator();     // Catch: Throwable -> L34
    L26:
        if (r19.hasNext() == false) goto L38;
        if (r19.next().activityInfo.packageName.equals("com.android.vending") == false) goto L26;
        if (r10.getPackageManager().getLaunchIntentForPackage("com.android.vending") == null) goto L26;
        Intent r110 = new Intent("android.intent.action.VIEW");     // Catch: Throwable -> L34
        r110.setData(r18);     // Catch: Throwable -> L34
        r110.setPackage("com.android.vending");     // Catch: Throwable -> L34
        if ((r10 instanceof Activity) == true) goto L36;
        r110.setFlags(268435456);     // Catch: Throwable -> L34
    L36:
        r10.startActivity(r110);     // Catch: Throwable -> L34
        qam(r14, r13, r4);     // Catch: Throwable -> L34
        jdl.qam(r14);     // Catch: Throwable -> L34
        return true;
    L38:
        return false;
    L34:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "fN4JmhSyRciBTtJPohS3", "XOE5miSzZsCMT+dRjQiCMWvvLp4Cu2zpgUfSfIIVlTpX", 130);
        ApmHelper.reportCustomError("gotoGooglePlayByPackageNameAndUrl error", "gotoGooglePlay", th);
    L40:
        return false;
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "fN4JmhSyRciBTtJPohS3", "XOE5miSzZsCMT+dRjQiCMWvvLp4Cu2zpgUfSfIIVlTpX", 80);
        goto L13
    L5:
        if (r13.contains("_landingpage") == false) goto L7;
        r13 = r13.replace("_landingpage", "");
        goto L7
    }

    public static boolean nf(as r11, Context r12, boolean r13) {
        if (r11 == null) goto L42;
        if (r12 == null) goto L42;
        hvj r3 = r11.sd();     // Catch: Throwable -> L19
        if (r3 == null) goto L42;
        if (TextUtils.isEmpty(r3.nih()) == true) goto L42;
        if (r3.xi() == false) goto L22;
        if (qam(r11, r12, r13) == false) goto L22;
        JSONObject r14 = new JSONObject();     // Catch: Throwable -> L15
        r14.put("from_web", r13 ? 1 : 0);     // Catch: Throwable -> L15
        com.bytedance.sdk.openadsdk.sh.lej.nf(r11, r11.jdl(), "gp_mini_card_success", r14);     // Catch: Throwable -> L15
    L18:
        return true;
    L15:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "fN4JmhSyRciBTtJPohS3", "VP4omyGlRsKN", 374);     // Catch: Throwable -> L19
    L22:
        if (r3.no() == true) goto L26;
        if (r3.qgq() == true) goto L26;
    L39:
        Map<String, Object> r9 = qam(r11, r13, r3);     // Catch: Throwable -> L19
        final boolean r15 = qam.qam(r12, r3.nih(), r11, wr.nf(r11), r9, true);     // Catch: Throwable -> L19
        final String r16 = "task_oem_store";
        il.lej(new AnonymousClass5(r16, r15));     // Catch: Throwable -> L19
        return r15;
    L26:
        if (r11.bb() != 1) goto L29;
        String r5 = r3.qam();     // Catch: Throwable -> L19
    L35:
        if (TextUtils.isEmpty(r5) == true) goto L39;
        IPBroadcastReceiver r6 = IPBroadcastReceiver.qam(r12, r11);     // Catch: Throwable -> L19
        if (r6 == null) goto L39;
        r6.qam(r5, r11);     // Catch: Throwable -> L19
        goto L39
    L29:
        if (r11.ft() != null) goto L31;
    L33:
        r5 = null;
        goto L35
    L31:
        if (TextUtils.isEmpty(r11.ft().lej()) == true) goto L33;
        r5 = r11.ft().lej();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "fN4JmhSyRciBTtJPohS3", "VP4omyGlRsKN", 413);
        vpf.lej("GPDownLoader", th.getMessage());
    L42:
        return false;
    }

    private static void qam(as r6, String r7, final JSONObject r8) {
        com.bytedance.sdk.openadsdk.sh.lej.qam(System.currentTimeMillis(), r6, r7, "store_open", new AnonymousClass1(r8));
    }

    @Override // com.bytedance.sdk.openadsdk.jgs.qam.qam.lej
    public void qam(int r3) {
        this.nf = r3;
    }

    public boolean qam(Context r7, as r8, String r9, String r10) {
        return qam(r7, r9, r10, this.qam, r8, 0);
    }

    protected Context qam() {
        WeakReference<Context> r3 = this.lej;
        if (r3 == null) goto L10;
        if (r3.get() == null) goto L10;
        return this.lej.get();
    L10:
        return xp.qam();
    }

    @Override // com.bytedance.sdk.openadsdk.jgs.qam.qam.lej
    public void qam(final as r3) {
        if (qam() == null) goto L8;
        if (r3 == null) goto L9;
        il.xi().execute(new AnonymousClass2(this, r3));
        return;
    L9:
        return;
    }

    private void qam(as r4, Map<String, Object> r5) {
        boolean r3 = true;
        if (r4 != null) goto L5;
    L7:
        if (r4 != null) goto L9;
        return;
    L9:
        if (r4.kaf() == 0) goto L11;
        return;
    L11:
        if (this.nf >= 11) goto L14;
        r3 = false;
    L14:
        r5.put("dpl_probability_jump", Boolean.valueOf(r3));
        return;
    L5:
        if (r4.kaf() != 0) goto L7;
        r5.put("auto_click", Boolean.valueOf(!r4.vpf()));
        goto L7
    }

    private boolean qam(as r3, boolean r4) {
        return nf(r3, qam(), r4);
    }

    private static void qam(final JSONObject r6, as r7, String r8, final int r9) {
        com.bytedance.sdk.openadsdk.sh.lej.qam(System.currentTimeMillis(), r7, r8, "gp_mini_card_status", new AnonymousClass3(r6, r9));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "fN4JmhSyRciBTtJPohS3", "Tv4plBe5SMmEedJTiDS2LVX6", 266);
        th.getMessage();
    }

    public static boolean qam(as r12, Context r13, boolean r14) {
        if (r12 != null) goto L5;
    L46:
        return false;
    L5:
        if (r12.sd() == null) goto L46;
        if (r12.sd().xi() == false) goto L46;
        if (TextUtils.isEmpty(r12.sd().nih()) == true) goto L46;
        if (r13 == null) goto L46;
        hvj r3 = r12.sd();     // Catch: Throwable -> L16
        String r8 = wr.qam(r12);     // Catch: Throwable -> L16
        final JSONObject r11 = r3.dvi();     // Catch: Throwable -> L16
        r11.put("from_web", r14 ? 1 : 0);     // Catch: Throwable -> L16
        r11.put("is_w2a", r12.bb());     // Catch: Throwable -> L16
        com.bytedance.sdk.openadsdk.sh.lej.qam(System.currentTimeMillis(), r12, r8, "gp_mini_card_status", new AnonymousClass4(r11));     // Catch: Throwable -> L16
        Intent r15 = qam(r13, r3);     // Catch: Throwable -> L16
        if (r15 != null) goto L19;
        qam(r11, r12, r8, -2);     // Catch: Throwable -> L16
        return false;
    L19:
        if ((r13 instanceof Activity) == true) goto L21;
        Activity r16 = qi.qam().jdl().nf();     // Catch: Throwable -> L16
        if (r16 != null) goto L26;
    L29:
        if ((r13 instanceof Activity) == true) goto L32;
        qam(r11, r12, r8, -5);     // Catch: Throwable -> L16
        return false;
    L32:
        PackageManager r17 = r13.getPackageManager();     // Catch: Throwable -> L16
        if (r17 != null) goto L35;
    L43:
        qam(r11, r12, r8, -4);     // Catch: Throwable -> L16
        return false;
    L35:
        if (r15.resolveActivity(r17) == null) goto L43;
        ((Activity) r13).startActivityForResult(r15, 0);     // Catch: Throwable -> L39
        qam(r11, r12, r8, 1);     // Catch: Throwable -> L39
        return true;
    L39:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "fN4JmhSyRciBTtJPohS3", "WO8juhO5Z+WZbedwhR+pC1r8KQ==", 329);     // Catch: Throwable -> L16
        qam(r11, r12, r8, -3);     // Catch: Throwable -> L16
        return false;
    L26:
        if (sks.qam(r16) == false) goto L29;
        r13 = r16;
        goto L29
    L21:
        if (sks.qam((Activity) r13) == true) goto L29;
        r13 = null;
    L16:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "fN4JmhSyRciBTtJPohS3", "WO8juhO5Z+WZbedwhR+pC1r8KQ==", 333);
        th.getMessage();
        goto L46
    }

    private static Intent qam(Context r4, hvj r5) {
        Intent r3 = new Intent("android.intent.action.VIEW");     // Catch: Throwable -> L17
        String r6 = r5.sh();     // Catch: Throwable -> L17
        if (TextUtils.isEmpty(r6) == true) goto L5;
        r3.setPackage(r6);     // Catch: Throwable -> L17
    L6:
        r3.setData(Uri.parse(r5.nih()));     // Catch: Throwable -> L17
        boolean r7 = true;
        if (r5.nf() == 1) goto L10;
        r7 = false;
    L10:
        r3.putExtra("overlay", r7);     // Catch: Throwable -> L17
        if (TextUtils.isEmpty(r5.lej()) == false) goto L14;
        r3.putExtra("callerId", r4.getPackageName());     // Catch: Throwable -> L17
    L15:
        r5.qam(r3);     // Catch: Throwable -> L17
        return r3;
    L14:
        r3.putExtra("callerId", r5.lej());     // Catch: Throwable -> L17
        goto L15
    L5:
        r3.setPackage("com.android.vending");     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "fN4JmhSyRciBTtJPohS3", "XOs5sjOVZ9OFRMM=", 357);
        th.getMessage();
        return null;
    }

    @NonNull
    private static Map<String, Object> qam(as r3, boolean r4, hvj r5) {
        HashMap r6 = new HashMap();
        JSONObject r7 = new JSONObject();     // Catch: Throwable -> L5
        r7.put("oem_vendor_type", r5.wc());     // Catch: Throwable -> L5
        r7.put("from_web", r4 ? 1 : 0);     // Catch: Throwable -> L5
        r7.put("is_w2a", r3.bb());     // Catch: Throwable -> L5
        r6.put("pag_json_data", r7.toString());     // Catch: Throwable -> L5
        return r6;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "fN4JmhSyRciBTtJPohS3", "XOs5sBuoRMaQ", 428);
        return r6;
    }

    public static boolean qam(String r6) {
        if (r6 != null) goto L5;
    L33:
        return false;
    L5:
        if (r6.isEmpty() == true) goto L33;
        Uri r7 = Uri.parse(r6);     // Catch: Throwable -> L12
        String r3 = r7.getScheme();     // Catch: Throwable -> L12
        String r4 = r7.getHost();     // Catch: Throwable -> L12
        if ("market".equals(r3) == false) goto L15;
        if ("details".equals(r4) == false) goto L15;
        return true;
    L15:
        if ("http".equals(r3) == true) goto L19;
        if ("https".equals(r3) == true) goto L19;
    L24:
        if ("market".equals(r3) == false) goto L33;
        if ("webstoreredirect".equals(r4) == false) goto L33;
        String r8 = r7.getQueryParameter("uri");     // Catch: Throwable -> L12
        if (r8 == null) goto L33;
        return qam(r8);
    L19:
        if ("play.google.com".equals(r4) == false) goto L21;
    L31:
        return true;
    L21:
        if ("market.android.com".equals(r4) == false) goto L24;
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5O2EqCHa8pXw==", "fN4JmhSyRciBTtJPohS3", "Uv0Kmgy7ZcKwRtZEowONKUnlKIE2rmU=", 469);
        th.getMessage();
        goto L33
    }

    public static boolean qam(as r3, String r4) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.sd() == null) goto L11;
        String r5 = r3.sd().jdl();
        if (TextUtils.isEmpty(r5) == false) goto L8;
        return false;
    L8:
        return Pattern.compile(r5).matcher(r4).matches();
    L11:
        return false;
    }
}
