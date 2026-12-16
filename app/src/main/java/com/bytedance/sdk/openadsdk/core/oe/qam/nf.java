package com.bytedance.sdk.openadsdk.core.oe.qam;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.nih;
import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.utils.il;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    private static volatile nf qam;

    public interface qam {
        void qam(int r3, String r4, String r5);

        void qam(JSONObject r3, String r4);
    }

    public nf() {
    }

    private void nf(String r3, String r4, String r5, String r6, String r7) {
        com.bytedance.sdk.openadsdk.core.oe.qam.qam r8 = new com.bytedance.sdk.openadsdk.core.oe.qam.qam();
        r8.lej(r3).jdl(r5).sh(r6).nf(r4).qam(r7).qam(Long.valueOf(System.currentTimeMillis()));
        lej.qam().qam(r8);
        nf();
    }

    static /* synthetic */ void qam(nf r3) {
        r3.nf();
    }

    static /* synthetic */ void qam(nf r3, String r4, String r5, String r6, String r7, String r8) {
        r3.qam(r4, r5, r6, r7, r8);
    }

    public static nf qam() {
        if (qam != null) goto L16;
        monitor-enter(nf.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new nf();     // Catch: Throwable -> L9
    L11:
        monitor-exit(nf.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }

    public void qam(com.bytedance.sdk.openadsdk.core.oe.qgq.qam r11, String r12) {
        if (r11 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r11.qam()) == false) goto L7;
        return;
    L7:
        final String r5 = r12 + "_" + r11.qam();
        final String r6 = r11.lej();
        final String r7 = r11.nf();
        final String r8 = r11.sh();
        String r13 = r11.jdl();
        if (TextUtils.isEmpty(r13) == true) goto L10;
    L12:
        final String r9 = r13;
        final String r4 = "saveUGenTemplate";
        il.qam(new AnonymousClass1(this, r4, r5, r6, r7, r8, r9), 10);
        return;
    L10:
        if (r12.equals("ad") == false) goto L14;
        r13 = nih.nf().sh();
        goto L12
    L14:
        if (r12.equals("adv3") == false) goto L12;
        r13 = nih.nf().sh() + "_v3";
        goto L12
    }

    private void nf() {
        int r3 = xp.sh().jdl();
        if (r3 > 0) goto L5;
        r3 = 100;
    L5:
        List<com.bytedance.sdk.openadsdk.core.oe.qam.qam> r4 = lej.qam().nf();
        if (r4 != null) goto L8;
    L30:
        if (r4 == null) goto L44;
        r4.size();
        return;
    L44:
        return;
    L8:
        if (r4.isEmpty() == true) goto L30;
        if (r3 >= r4.size()) goto L30;
        int r5 = (int) (r4.size() - (r3 * 0.75f));
        if (r5 > 0) goto L15;
        return;
    L15:
        TreeMap r6 = new TreeMap();
        Iterator<com.bytedance.sdk.openadsdk.core.oe.qam.qam> r7 = r4.iterator();
    L17:
        if (r7.hasNext() == false) goto L19;
        com.bytedance.sdk.openadsdk.core.oe.qam.qam r8 = r7.next();
        r6.put(r8.sh(), r8);
        goto L17
    L19:
        HashSet r9 = new HashSet();
        Iterator r10 = r6.entrySet().iterator();
        int r11 = 0;
    L21:
        if (r10.hasNext() == false) goto L28;
        Map.Entry r12 = (Map.Entry) r10.next();
        if (r12 == null) goto L21;
        if (r11 >= r5) goto L21;
        r11 = r11 + 1;
        com.bytedance.sdk.openadsdk.core.oe.qam.qam r13 = (com.bytedance.sdk.openadsdk.core.oe.qam.qam) r12.getValue();
        if (r13 == null) goto L21;
        r9.add(r13.qam());
        goto L21
    L28:
        qam(r9);
    }

    private void qam(String r8, String r9, String r10, String r11, String r12) {
        if (qam(r8, r10) == null) goto L12;
        if (TextUtils.isEmpty(r11) == false) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r10) == true) goto L18;
        nf(r9, r10, r12, r11, r8);
        return;
    L18:
        return;
    L12:
        if (TextUtils.isEmpty(r11) == false) goto L15;
        qam(r9, r8, r10, r12, null);
        return;
    L15:
        nf(r9, r10, r12, r11, r8);
    }

    public void qam(String r9, String r10, String r11, String r12, String r13, final qam r14) {
        if (TextUtils.isEmpty(r11) == false) goto L5;
    L21:
        if (r14 == null) goto L27;
        r14.qam(1, "id  or md5 is empty", "net");
        return;
    L27:
        return;
    L5:
        if (TextUtils.isEmpty(r12) == true) goto L21;
        String r4 = r9 + "_" + r11;
        com.bytedance.sdk.openadsdk.core.oe.qam.qam r15 = qam(r4, r12);
        if (r15 != null) goto L10;
    L19:
        qam(r10, r4, r12, r13, new AnonymousClass2(this, r14));
        return;
    L10:
        if (TextUtils.isEmpty(r15.jdl()) == true) goto L19;
        qam(r15);
        if (r14 == null) goto L26;
        r14.qam(new JSONObject(r15.jdl()), "local");     // Catch: JSONException -> L16
        return;
    L16:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJqxoNC0g==", "bskomze5ZNeMS8NYoRCuKVzrPw==", "Wu08gAqubPOFR8dRjQWlAVXoIg==", Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE);
        r14.qam(2, "parse json exception data is " + r15.jdl(), "local");
        return;
    }

    private void qam(final String r10, final String r11, final String r12, final String r13, final qam r14) {
        if (TextUtils.isEmpty(r10) == true) goto L11;
        if (TextUtils.isEmpty(r11) == true) goto L11;
        if (TextUtils.isEmpty(r12) == true) goto L11;
        com.bytedance.sdk.component.qgq.nf.nf r3 = com.bytedance.sdk.openadsdk.vpf.nf.nf().lej().lej();
        r3.lej(r10);
        r3.qam(7);
        r3.nf("load_ug_t");
        r3.nf(new AnonymousClass3(this, r14, r11, r12, r10, r13));
        return;
    L11:
        if (r14 == null) goto L14;
        r14.qam(1, "template url or id  or md5 is empty", "net");
        return;
    }

    public Set<com.bytedance.sdk.openadsdk.core.oe.qam.qam> qam(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return null;
    L7:
        return lej.qam().qam(r3);
    }

    public String qam(String r3, String r4, String r5) {
        com.bytedance.sdk.openadsdk.core.oe.qam.qam r6 = qam(r3 + "_" + r4, r5);
        if (r6 != null) goto L6;
        return null;
    L6:
        qam(r6);
        return r6.jdl();
    }

    private com.bytedance.sdk.openadsdk.core.oe.qam.qam qam(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return null;
    L5:
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return null;
    L8:
        return lej.qam().qam(r3, r4);
    }

    private void qam(final com.bytedance.sdk.openadsdk.core.oe.qam.qam r3) {
        r3.qam(Long.valueOf(System.currentTimeMillis()));
        final String r4 = "updateTmplTime";
        il.qam(new AnonymousClass4(this, r4, r3), 10);
    }

    public void qam(Set<String> r5) {
        lej.qam().qam(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJqxoNC0g==", "bskomze5ZNeMS8NYoRCuKVzrPw==", "X+shkBe5R8i2S9tUiCWlJUviLIEGmnvIjWPT", 297);
        th.getMessage();
    }
}
