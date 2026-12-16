package com.bytedance.sdk.component.qam;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class xi {
    final Set<String> dvi;
    Context jdl;
    String lej;
    boolean mug;
    qam nf;
    String nih;
    boolean no;
    final Set<String> oe;
    WebView qam;
    dvi qgq;
    no sh;
    boolean wc;
    oe xi;

    xi(WebView r3) {
        this.lej = "IESJSBridge";
        this.nih = "host";
        this.dvi = new LinkedHashSet();
        this.oe = new LinkedHashSet();
        this.qam = r3;
    }

    public xi nf(boolean r3) {
        this.no = r3;
        return this;
    }

    public xi qam(qam r3) {
        this.nf = r3;
        return this;
    }

    private void nf() {
        if (this.qam != null) goto L9;
        if (this.mug == true) goto L9;
        if (this.nf != null) goto L9;
    L16:
        throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
    L9:
        if (TextUtils.isEmpty(this.lej) == false) goto L13;
        if (this.qam != null) goto L16;
    L13:
        if (this.sh == null) goto L16;
    }

    public xi qam(String r3) {
        this.lej = r3;
        return this;
    }

    public xi qam(nih r3) {
        this.sh = no.qam(r3);
        return this;
    }

    public xi qam(boolean r3) {
        this.wc = r3;
        return this;
    }

    public qi qam() {
        nf();
        return new qi(this);
    }

    xi() {
        this.lej = "IESJSBridge";
        this.nih = "host";
        this.dvi = new LinkedHashSet();
        this.oe = new LinkedHashSet();
    }
}
