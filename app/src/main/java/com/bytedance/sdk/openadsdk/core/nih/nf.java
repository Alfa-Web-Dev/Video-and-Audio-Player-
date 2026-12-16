package com.bytedance.sdk.openadsdk.core.nih;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.settings.dvi;
import com.bytedance.sdk.openadsdk.core.xi.nih;
import com.bytedance.sdk.openadsdk.sks.jdl;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    public static final Long qam = null;
    private AtomicBoolean nf;

    private static final class qam {
        static final nf qam = null;

        static {
            qam = new nf(null);
        }
    }

    static {
        qam = 0L;
    }

    /* synthetic */ nf(AnonymousClass1 r3) {
        this();
    }

    public static nf qam() {
        return qam.qam;
    }

    private void rmk() {
        if (qam().jdl() == false) goto L6;
        return;
    L6:
        if (this.nf.getAndSet(true) == false) goto L8;
        return;
    L8:
        ApmHelper.initAPM();
        jdl.nf();
        nih.nf();
        com.bytedance.sdk.openadsdk.core.cd.lej.qam.qam().nf();
    }

    public void cd() {
        qam().nf();
    }

    public boolean dvi() {
        if (com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_compliance_file", "user_compliance_status", -1) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean jdl() {
        if (sh() == false) goto L5;
        return true;
    L5:
        if (wc() == true) goto L7;
        return true;
    L7:
        if (xi() == false) goto L14;
        return false;
    L14:
        return true;
    }

    public int lej() {
        return com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_compliance_file", "app_reg", -1);
    }

    public long mug() {
        return com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_compliance_file", "allow_req_time", qam.longValue());
    }

    public void nf() {
        String r3 = dvi.nf().hg();
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        if (TextUtils.equals("true", r3) == false) goto L9;
        qam(1);
        return;
    L9:
        if (TextUtils.equals("false", r3) == false) goto L13;
        qam(0);
        return;
    }

    public boolean nih() {
        if (com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_compliance_file", "user_compliance_status", -1) != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean no() {
        if (com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_compliance_file", "app_reg", -1) != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean oe() {
        if (com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_compliance_file", "user_compliance_status", -1) != 3) goto L6;
        return true;
    L6:
        return false;
    }

    public int qgq() {
        return com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_compliance_file", "user_compliance_status", -1);
    }

    public void qi() {
        rmk();
    }

    public boolean sh() {
        long r3 = mug();
        if (oe() == true) goto L5;
        return false;
    L5:
        if (r3 != 0) goto L7;
        return false;
    L7:
        if (System.currentTimeMillis() >= r3) goto L13;
        return true;
    L13:
        return false;
    }

    public boolean wc() {
        if (com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_compliance_file", "app_reg", -1) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean xi() {
        int r3 = com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_compliance_file", "user_compliance_status", -1);
        if (r3 != 1) goto L5;
    L9:
        return true;
    L5:
        if (r3 == 2) goto L9;
        return false;
    }

    private nf() {
        this.nf = new AtomicBoolean(false);
    }

    public void qam(int r3) {
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_compliance_file", "app_reg", Integer.valueOf(r3));
    }

    public void qam(long r3) {
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_compliance_file", "allow_req_time", Long.valueOf(r3));
    }

    public void qam(String r3) {
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_compliance_file", "user_compliance_status_reason", r3);
    }

    public void qam(final sh r3, final boolean r4) {
        lej r5 = new lej();
        r5.qam(new AnonymousClass1(this, r3, r4));
        r5.qam();
    }

    public void nf(int r3) {
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("sp_compliance_file", "user_compliance_status", Integer.valueOf(r3));
    }
}
