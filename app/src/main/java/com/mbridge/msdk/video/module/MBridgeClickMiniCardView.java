package com.mbridge.msdk.video.module;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.video.signal.factory.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeClickMiniCardView extends MBridgeH5EndCardView {
    private boolean P;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MBridgeClickMiniCardView f57710a;

        a(MBridgeClickMiniCardView r3) {
            this.f57710a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            q0.a(MBridgeBaseView.TAG, "webviewshow");     // Catch: Exception -> L11
            String r3 = "";
            int[] r4 = new int[2];     // Catch: Throwable -> L7
            this.f57710a.f57734p.getLocationOnScreen(r4);     // Catch: Throwable -> L7
            q0.b(MBridgeBaseView.TAG, "coordinate:" + r4[0] + "--" + r4[1]);     // Catch: Throwable -> L7
            JSONObject r5 = new JSONObject();     // Catch: Throwable -> L7
            r5.put("startX", v0.b(c.n().d(), (float) r4[0]));     // Catch: Throwable -> L7
            r5.put("startY", v0.b(c.n().d(), (float) r4[1]));     // Catch: Throwable -> L7
            r3 = r5.toString();     // Catch: Throwable -> L7
        L9:
            f.a().a(this.f57710a.f57734p, "webviewshow", Base64.encodeToString(r3.toString().getBytes(), 2));     // Catch: Exception -> L11
            return;
        L7:
            th = move-exception;
            q0.b(MBridgeBaseView.TAG, th.getMessage(), th);     // Catch: Exception -> L11
        L11:
            e = move-exception;
            e.printStackTrace();
        }
    }

    public MBridgeClickMiniCardView(Context r3) {
        super(r3);
        this.P = false;
    }

    @RequiresApi(api = 11)
    private void setContentLayoutParams(View r5) {
        int r3 = v0.g(this.f57683a);
        int r4 = (int) ((v0.f(this.f57683a) * 0.7f) + 0.5f);
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        r6.width = (int) ((r3 * 0.7f) + 0.5f);
        r6.height = r4;
        r5.setLayoutParams(r6);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    protected RelativeLayout.LayoutParams getContentLayoutParams() {
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, -2);
        r3.addRule(13, -1);
        return r3;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    protected String getURL() {
        CampaignEx r3 = this.f57684b;
        String r4 = null;
        if (r3 == null) goto L14;
        CampaignEx.c r5 = r3.getRewardTemplateMode();
        if (r5 == null) goto L8;
        r4 = r5.h();
    L8:
        if (TextUtils.isEmpty(r4) == true) goto L14;
        if (r4.contains(".zip") == false) goto L14;
        String r6 = H5DownLoadManager.getInstance().getH5ResAddress(r4);
        if (TextUtils.isEmpty(r6) == true) goto L14;
        return r6;
    L14:
        return r4;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    @RequiresApi(api = 11)
    protected void j() {
        super.j();
        if (this.f57687e == false) goto L6;
        setBackgroundResource(findColor("mbridge_reward_minicard_bg"));
        setContentLayoutParams(this.f57731m);
        setClickable(true);
        return;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView, com.mbridge.msdk.video.module.MBridgeBaseView
    @RequiresApi(api = 11)
    public void onSelfConfigurationChanged(Configuration r3) {
        if (this.f57687e == false) goto L5;
        setContentLayoutParams(this.f57731m);
    L5:
        super.onSelfConfigurationChanged(r3);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView, com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void preLoadData(b r3) {
        super.preLoadData(r3);
        setCloseVisible(0);
    }

    public void resizeMiniCard(int r3, int r4) {
        View r5 = ((Activity) this.f57683a).getWindow().findViewById(R.id.content);
        int r6 = r5.getWidth();
        int r7 = r5.getHeight();
        if (r3 <= 0) goto L9;
        if (r4 <= 0) goto L10;
        if (r3 > r6) goto L11;
        if (r4 > r7) goto L12;
        ViewGroup.LayoutParams r8 = this.f57731m.getLayoutParams();
        r8.width = r3;
        r8.height = r4;
        this.f57731m.setLayoutParams(r8);
        return;
    L12:
        return;
    L11:
        return;
    L10:
        return;
    }

    public void setMBridgeClickMiniCardViewClickable(boolean r3) {
        setClickable(r3);
    }

    public void setMBridgeClickMiniCardViewTransparent() {
        setBackgroundColor(0);
    }

    public void setMiniCardLocation(int r3, int r4, int r5, int r6) {
        this.P = true;
        resizeMiniCard(r5, r6);
    }

    public void setRadius(int r3) {
        if (r3 <= 0) goto L5;
        GradientDrawable r4 = new GradientDrawable();
        r4.setCornerRadius(v0.a(getContext(), r3));
        r4.setColor(-1);
        this.f57734p.setBackground(r4);
        this.f57734p.setClipToOutline(true);
        return;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView, com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void webviewshow() {
        WindVaneWebView r3 = this.f57734p;
        if (r3 == null) goto L6;
        r3.post(new a(this));
        e r4 = new e();
        r4.a("type", 3);
        d.b().a("2000133", this.f57684b, r4);
        return;
    }

    public MBridgeClickMiniCardView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.P = false;
    }
}
