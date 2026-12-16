package com.bytedance.sdk.openadsdk.core.dvi;

import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class nf {
    private static com.bytedance.sdk.openadsdk.core.dvi.qam qam;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.dvi.nf$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class qam {
        private static final nf qam = null;

        static {
            qam = new nf(null);
        }

        static /* synthetic */ nf qam() {
            return qam;
        }
    }

    /* synthetic */ nf(AnonymousClass1 r3) {
        this();
    }

    public String jdl() {
        com.bytedance.sdk.openadsdk.core.dvi.qam r3 = qam;
        if (r3 != null) goto L5;
        return "";
    L5:
        return r3.jdl();
    }

    public boolean lej() {
        com.bytedance.sdk.openadsdk.core.dvi.qam r3 = qam;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.nf();
    }

    public void nf(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L10;
        com.bytedance.sdk.openadsdk.core.dvi.qam r4 = qam;
        if (r4 == null) goto L9;
        r4.nf(r3);
        return;
    L9:
        return;
    }

    public int no() {
        com.bytedance.sdk.openadsdk.core.dvi.qam r3 = qam;
        if (r3 != null) goto L5;
        return 1;
    L5:
        return r3.no();
    }

    public void qam(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L10;
        com.bytedance.sdk.openadsdk.core.dvi.qam r4 = qam;
        if (r4 == null) goto L9;
        r4.qam(r3);
        return;
    L9:
        return;
    }

    public String sh() {
        com.bytedance.sdk.openadsdk.core.dvi.qam r3 = qam;
        if (r3 == null) goto L7;
        String r4 = r3.sh();
        if (r4 == null) goto L9;
        return r4;
    L9:
        return "";
    L7:
        return "";
    }

    public long wc() {
        com.bytedance.sdk.openadsdk.core.dvi.qam r3 = qam;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.wc();
    }

    private nf() {
        qam = new com.bytedance.sdk.openadsdk.core.dvi.qam();
    }

    public static nf nf() {
        return qam.qam();
    }

    public void qam(Map<String, Object> r3) {
        com.bytedance.sdk.openadsdk.core.dvi.qam r4 = qam;
        if (r4 == null) goto L6;
        r4.qam(r3);
        return;
    }

    public void qam() {
        com.bytedance.sdk.openadsdk.core.dvi.qam r3 = qam;
        if (r3 == null) goto L6;
        r3.lej();
        return;
    }

    public void qam(@NonNull String r3, Map<String, Object> r4) {
        com.bytedance.sdk.openadsdk.core.dvi.qam r5 = qam;
        if (r5 == null) goto L6;
        r5.qam(r3, r4);
        return;
    }

    public Map<String, String> qam(String r3, byte[] r4) {
        com.bytedance.sdk.openadsdk.core.dvi.qam r5 = qam;
        if (r5 == null) goto L7;
        return r5.qam(r3, r4);
    L7:
        return new HashMap();
    }

    public void qam(MotionEvent r3) {
        com.bytedance.sdk.openadsdk.core.dvi.qam r4 = qam;
        if (r4 == null) goto L6;
        r4.qam(r3);
        return;
    }
}
