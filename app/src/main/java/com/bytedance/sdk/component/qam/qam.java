package com.bytedance.sdk.component.qam;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.facebook.internal.NativeProtocol;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qam {
    protected String jdl;
    protected no lej;
    protected dvi nf;
    wc no;
    protected Context qam;
    private final Map<String, wc> qgq;
    protected Handler sh;
    protected volatile boolean wc;

    protected qam() {
        this.sh = new Handler(Looper.getMainLooper());
        this.wc = false;
        this.qgq = new HashMap();
    }

    static /* synthetic */ cd qam(qam r3, JSONObject r4) {
        return r3.qam(r4);
    }

    protected void invokeMethod(final String r3) {
        if (this.wc == false) goto L5;
        return;
    L5:
        this.sh.post(new AnonymousClass1(this, r3));
    }

    final void lej(xi r3) {
        this.qam = qam(r3);
        this.lej = r3.sh;
        this.nf = r3.qgq;
        this.no = new wc(r3, this);
        this.jdl = r3.nih;
        nf(r3);
    }

    protected void nf() {
        this.no.qam();
        Iterator<wc> r3 = this.qgq.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().qam();
        goto L4
    L6:
        this.sh.removeCallbacksAndMessages(null);
        this.wc = true;
    }

    protected abstract void nf(xi r3);

    protected abstract Context qam(xi r3);

    protected abstract String qam();

    protected abstract void qam(String r3);

    protected void qam(String r3, cd r4) {
        qam(r3);
    }

    protected final void qam(cd r6) {
        if (this.wc == true) goto L36;
        String r3 = qam();
        if (r3 == null) goto L37;
        wc r4 = nf(r6.no);
        if (r4 != null) goto L15;
        r6.toString();
        if (this.nf == null) goto L13;
        qam();
    L13:
        nf(bb.qam(new rmk(-4, "Namespace " + r6.no + " unknown.")), r6);
        return;
    L15:
        jdl r5 = new jdl();
        r5.nf = r3;
        r5.qam = this.qam;
        r5.lej = r4;
        wc.qam r7 = r4.qam(r6, r5);     // Catch: Exception -> L21
        if (r7 != null) goto L26;
        r6.toString();     // Catch: Exception -> L21
        if (this.nf == null) goto L23;
        qam();     // Catch: Exception -> L21
    L23:
        nf(bb.qam(new rmk(-2, "Function " + r6.sh + " is not registered.")), r6);     // Catch: Exception -> L21
        return;
    L26:
        if (r7.qam == false) goto L29;
        nf(r7.nf, r6);     // Catch: Exception -> L21
    L29:
        if (this.nf == null) goto L35;
        qam();     // Catch: Exception -> L21
        return;
    L35:
        return;
    L21:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "euw+gRG9atOiWN5ZixQ=", "U+8jkQ+5SsaMRg==", 145);
        r6.toString();
        nf(bb.qam(e), r6);
        return;
    L37:
        return;
    }

    final void nf(String r5, cd r6) {
        if (this.wc == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r6.wc) == false) goto L9;
        return;
    L9:
        if (r5.startsWith("{") == true) goto L11;
    L12:
        qgq.qam(new IllegalArgumentException("Illegal callback data: ".concat(r5)));
    L19:
        JSONObject r3 = new JSONObject(r5);     // Catch: Exception -> L15
    L17:
        qam(mug.qam().qam("__msg_type", "callback").qam("__callback_id", r6.wc).qam("__params", r3).nf(), r6);
        return;
    L15:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "euw+gRG9atOiWN5ZixQ=", "XecjnBC0SsaMRg==", 193);
        r3 = new JSONObject();
        goto L17
    L11:
        if (r5.endsWith("}") == true) goto L19;
        goto L12
    }

    private wc nf(String r3) {
        if (TextUtils.equals(r3, this.jdl) == true) goto L10;
        if (TextUtils.isEmpty(r3) == true) goto L10;
        return this.qgq.get(r3);
    L10:
        return this.no;
    }

    private cd qam(JSONObject r11) {
        if (this.wc == false) goto L5;
        return null;
    L5:
        String r4 = r11.optString("__callback_id");
        String r6 = r11.optString("func");
        if (qam() != null) goto L29;
        return null;
    L29:
        String r5 = r11.getString("__msg_type");     // Catch: JSONException -> L26
        String r7 = "";
        Object r8 = r11.opt(NativeProtocol.WEB_DIALOG_PARAMS);     // Catch: Throwable -> L14
        if (r8 != null) goto L12;
    L19:
        String r3 = r7;
    L24:
        String r9 = r11.getString("JSSDK");     // Catch: JSONException -> L26
        String r10 = r11.optString("namespace");     // Catch: JSONException -> L26
        String r12 = r11.optString("__iframe_url");     // Catch: JSONException -> L26
        return cd.qam().qam(r9).nf(r5).lej(r6).sh(r3).jdl(r4).wc(r10).no(r12).qam();
    L12:
        if ((r8 instanceof JSONObject) == false) goto L17;
        r3 = String.valueOf((JSONObject) r8);     // Catch: Throwable -> L14
        goto L24
    L17:
        if ((r8 instanceof String) == false) goto L20;
        r7 = (String) r8;     // Catch: Throwable -> L14
        goto L19
    L20:
        r7 = String.valueOf(r8);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "euw+gRG9atOiWN5ZixQ=", "WPwolBe5SsaMRg==", 265);     // Catch: JSONException -> L26
        r3 = r11.optString(NativeProtocol.WEB_DIALOG_PARAMS);     // Catch: JSONException -> L26
    L26:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "euw+gRG9atOiWN5ZixQ=", "WPwolBe5SsaMRg==", 280);
        return cd.qam(r4, -1);
    }
}
