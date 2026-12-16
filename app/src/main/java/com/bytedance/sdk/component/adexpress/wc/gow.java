package com.bytedance.sdk.component.adexpress.wc;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes2.dex */
public class gow extends LinearLayout {
    private LinearLayout jdl;
    private TextView lej;
    private com.bytedance.sdk.component.utils.sks nf;
    private com.bytedance.sdk.component.adexpress.dynamic.sh.nih no;
    private TextView qam;
    private qam sh;
    private com.bytedance.adsdk.nf.wc wc;

    public interface qam {
    }

    public gow(@NonNull Context r3, View r4, com.bytedance.sdk.component.adexpress.dynamic.sh.nih r5) {
        super(r3);
        this.no = r5;
        qam(r3, r4);
    }

    static /* synthetic */ com.bytedance.adsdk.nf.wc qam(gow r3) {
        return r3.wc;
    }

    public TextView getTopTextView() {
        return this.qam;
    }

    public LinearLayout getWriggleLayout() {
        return this.jdl;
    }

    public View getWriggleProgressIv() {
        return this.wc;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown() == true) goto L5;
        return;
    L5:
        if (this.nf != null) goto L7;
        this.nf = new com.bytedance.sdk.component.utils.sks(getContext().getApplicationContext(), 2);
    L7:
        new AnonymousClass2(this);
        com.bytedance.sdk.component.adexpress.dynamic.sh.nih r3 = this.no;
        if (r3 == null) goto L12;
        r3.lej();
        this.no.jdl();
        this.no.wc();
        this.no.qgq();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.nf.wc r3 = this.wc;     // Catch: Exception -> L7
        if (r3 == null) goto L9;
        r3.jdl();     // Catch: Exception -> L7
        return;
    L9:
        return;
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+zoRN0kk=", "bPwkkgSwbOCVQ9NYrR+pJVr6JJoNimDClw==", "VOAJkBe9as+FTvFPgxyXIVXqIoI=", Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r3) {
    }

    public void setOnShakeViewListener(qam r3) {
        this.sh = r3;
    }

    public void setShakeText(String r3) {
        this.lej.setText(r3);
    }

    private void qam(Context r3, View r4) {
        setClipChildren(false);
        addView(r4);
        this.jdl = (LinearLayout) findViewById(2097610722);
        this.qam = (TextView) findViewById(2097610719);
        this.lej = (TextView) findViewById(2097610718);
        com.bytedance.adsdk.nf.wc r5 = (com.bytedance.adsdk.nf.wc) findViewById(2097610706);
        this.wc = r5;
        r5.setAnimation("lottie_json/twist_multi_angle.json");
        this.wc.setImageAssetsFolder("images/");
        this.wc.qam(true);
    }

    public void qam() {
        postDelayed(new AnonymousClass1(this), 500);
    }
}
