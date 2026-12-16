package com.bytedance.sdk.openadsdk.core.dvi;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.cd;
import com.bytedance.sdk.openadsdk.core.nih;
import com.bytedance.sdk.openadsdk.core.oe;
import com.bytedance.sdk.openadsdk.core.settings.dvi;
import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.sks.jdl;
import com.bytedance.sdk.openadsdk.utils.wr;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
class qam {
    private volatile boolean lej;
    private volatile boolean nf;
    private PglSSManager qam;
    private volatile boolean sh;

    public qam() {
        this.lej = true;
        this.sh = false;
        qam();
    }

    private Class nih() {
        Class<PglSSManager> r3 = PglSSManager.class;
        String r4 = PglSSManager.REPORT_SCENE_ADSHOW;     // Catch: Throwable -> L8
        this.lej = true;     // Catch: Throwable -> L6
        return r3;
    L6:
        Throwable th = th;
    L10:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiW", "dt0ekQiVZNeM", "Uv0Amge5ZeKYQ8RJ", 366);
        this.lej = false;
        return r3;
    L8:
        th = move-exception;
        th = th;
        r3 = null;
        goto L10
    }

    static /* synthetic */ PglSSManager qam(qam r3) {
        return r3.qam;
    }

    private boolean qgq() {
        if (this.nf == true) goto L8;
        if (this.lej == false) goto L8;
        qam();
    L8:
        return this.nf;
    }

    private void xi() {
        if (this.qam != null) goto L6;
        this.qam = PglSSManager.getInstance();
        return;
    }

    public String jdl() {
        if (qgq() == true) goto L5;
        return "";
    L5:
        xi();
        PglSSManager r3 = this.qam;
        if (r3 != null) goto L8;
        return "";
    L8:
        return r3.getSofChara();
    }

    public void lej() {
        if (qgq() == false) goto L10;
        xi();
        if (this.qam == null) goto L9;
        cd.nf().post(new AnonymousClass3(this));
        return;
    L9:
        return;
    }

    public boolean nf() {
        return this.nf;
    }

    public int no() {
        if (this.lej == true) goto L5;
        return 5;
    L5:
        return PglSSManager.getInitStatus();
    }

    public String sh() {
        String r3 = com.bytedance.sdk.openadsdk.core.lej.qam().nf("sec_token", "");
        if (qgq() == false) goto L12;
        xi();
        PglSSManager r4 = this.qam;
        if (r4 == null) goto L12;
        String r5 = r4.getToken();
        if (TextUtils.isEmpty(r5) == false) goto L9;
    L11:
        return r5;
    L9:
        if (TextUtils.equals(r3, r5) == true) goto L11;
        com.bytedance.sdk.openadsdk.core.lej.qam().qam("sec_token", r5);
    L12:
        return r3;
    }

    public long wc() {
        if (qgq() == true) goto L5;
        return 0;
    L5:
        xi();
        PglSSManager r3 = this.qam;
        if (r3 != null) goto L8;
        return 0;
    L8:
        return r3.getECForBidding();
    }

    public void nf(String r3) {
        if (qgq() == false) goto L10;
        xi();
        PglSSManager r4 = this.qam;
        if (r4 == null) goto L9;
        r4.setDeviceId(r3);
        return;
    L9:
        return;
    }

    public synchronized void qam() {
        monitor-enter(this);
    L54:
        th = move-exception;
        throw th;
    L4:
        if (com.bytedance.sdk.openadsdk.core.nih.nf.qam().jdl() == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.nf == false) goto L64;
    L56:
        monitor-exit(this);
        return;
    L64:
        Context r3 = xp.qam();     // Catch: Throwable -> L12
        String r4 = nih.nf().sh();     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r4) == false) goto L15;
        r4 = nih.qam("app_id", Long.MAX_VALUE);     // Catch: Throwable -> L12
    L15:
        if (TextUtils.isEmpty(r4) == false) goto L18;
        monitor-exit(this);
        return;
    L18:
        String r5 = oe.qam(r3);     // Catch: Throwable -> L12
        String r6 = com.bytedance.sdk.openadsdk.jgs.qam.nf.qam.qam().nf();     // Catch: Throwable -> L12
        PglSSConfig r7 = PglSSConfig.builder().setAppId(r4).setOVRegionType(2).setAdsdkVersion(BuildConfig.VERSION_NAME).build();     // Catch: Throwable -> L12
        String r8 = com.bytedance.sdk.openadsdk.bb.sh.qam.nf("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");     // Catch: Throwable -> L12
        HashMap r9 = new HashMap();     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r8) == true) goto L21;
        r9.put(PglSSConfig.CUSTOMINFO_KEY_IPV6, r8);     // Catch: Throwable -> L12
    L21:
        Set<String> r10 = dvi.nf().zr();     // Catch: Throwable -> L12
        if (r10 != null) goto L24;
    L26:
        String r11 = wr.qz();     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r11) == true) goto L30;
        r9.put(PglSSConfig.CUSTOMINFO_KEY_TRANSFER_HOST, r11);     // Catch: Throwable -> L12
    L30:
        if (com.bytedance.sdk.openadsdk.utils.nf.nf() == false) goto L37;
        Set<String> r12 = dvi.nf().oud();     // Catch: Throwable -> L12
        if (r12 != null) goto L34;
    L36:
        r9.put(PglSSConfig.CUSTOMINFO_KEY_ADS_URL_BACKUP, new HashSet());     // Catch: Throwable -> L12
    L38:
        r9.put(PglSSConfig.CUSTOMINFO_KEY_TARGET_IDC, dvi.nf().alu());     // Catch: Throwable -> L12
        String r13 = jdl.qam(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, "");     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r13) == true) goto L41;
        r9.put(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, r13);     // Catch: Throwable -> L12
    L41:
        r7.setCustomInfo(r9);     // Catch: Throwable -> L12
        r7.setCallBack(new AnonymousClass1(this));     // Catch: Throwable -> L12
        PglSSManager.init(r3, r7, null, null, r5, r6);     // Catch: Throwable -> L12
        xi();     // Catch: Throwable -> L12
        this.nf = true;     // Catch: Throwable -> L12
    L60:
    L48:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiW", "dt0ekQiVZNeM", "UuAkgQ==", 146);     // Catch: Throwable -> L54
        vpf.lej("mssdk", th.getMessage());     // Catch: Throwable -> L54
        goto L56
    L45:
        if (this.lej == false) goto L50;
        lej(PglSSManager.getLoadError());     // Catch: Throwable -> L48
    L50:
        monitor-exit(this);
        return;
    L34:
        if (r12.isEmpty() == true) goto L36;
        r9.put(PglSSConfig.CUSTOMINFO_KEY_ADS_URL_BACKUP, r12);     // Catch: Throwable -> L12
        goto L38
    L37:
        r9.put(PglSSConfig.CUSTOMINFO_KEY_ADS_URL_BACKUP, new HashSet());     // Catch: Throwable -> L12
        goto L38
    L24:
        if (r10.isEmpty() == true) goto L26;
        r9.put(PglSSConfig.CUSTOMINFO_KEY_ALLOWED_FIELDS, r10);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiW", "dt0ekQiVZNeM", "UuAkgQ==", 136);     // Catch: Throwable -> L54
        nih();     // Catch: Throwable -> L54
        this.nf = false;     // Catch: Throwable -> L54
        goto L60
    }

    private void lej(final String r3) {
        if (this.sh == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L10;
        com.bytedance.sdk.openadsdk.rmk.nf r4 = new AnonymousClass4(this, r3);
        xp.jdl().qam(r4, false);
        this.sh = true;
        return;
    }

    public void qam(String r3) {
        if (qgq() == false) goto L10;
        xi();
        PglSSManager r4 = this.qam;
        if (r4 == null) goto L9;
        r4.setGaid(r3);
        return;
    L9:
        return;
    }

    public void qam(final Map<String, Object> r3) {
        if (qgq() == false) goto L10;
        xi();
        if (this.qam == null) goto L9;
        cd.nf().post(new AnonymousClass2(this, r3));
        return;
    L9:
        return;
    }

    public void qam(String r3, Map<String, Object> r4) {
        if (qgq() == false) goto L10;
        xi();
        PglSSManager r5 = this.qam;
        if (r5 == null) goto L9;
        r5.reportNow(r3, r4);
        return;
    L9:
        return;
    }

    public void qam(MotionEvent r3) {
        if (nf() == false) goto L10;
        xi();
        PglSSManager r4 = this.qam;
        if (r4 == null) goto L9;
        r4.checkEventVirtual(r3);
        return;
    L9:
        return;
    }

    public Map<String, String> qam(String r3, byte[] r4) {
        if (qgq() == false) goto L8;
        Map<String, String> r5 = this.qam.getFeatureHash(r3, r4);
        if (r5 == null) goto L8;
        return r5;
    L8:
        return new HashMap();
    }
}
