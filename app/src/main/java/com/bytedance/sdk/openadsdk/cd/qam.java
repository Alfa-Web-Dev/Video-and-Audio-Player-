package com.bytedance.sdk.openadsdk.cd;

import android.content.Context;
import android.graphics.Color;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.media3.muxer.WebmConstants;
import com.bytedance.sdk.openadsdk.core.jdl.qgq;
import com.bytedance.sdk.openadsdk.utils.xp;

/* JADX INFO: loaded from: classes3.dex */
public class qam extends com.bytedance.sdk.openadsdk.core.jdl.lej {
    private qgq nf;
    private Context qam;

    public qam(@NonNull Context r3) {
        super(r3);
        this.qam = r3;
        qam();
    }

    private void qam() {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setId(xp.aww);
        setBackgroundColor(-1);
        setClickable(true);
        setFocusable(true);
        this.nf = new qgq(this.qam);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, -2);
        r3.gravity = 17;
        this.nf.setLayoutParams(r3);
        this.nf.setTextColor(Color.argb(WebmConstants.MkvEbmlElement.BLOCK_MORE, 0, 0, 0));
        this.nf.setTextSize(16.0f);
        this.nf.setMaxLines(3);
        this.nf.setEllipsize(TextUtils.TruncateAt.END);
        addView(this.nf);
    }

    public void setPrivacyText(String r5) {
    L8:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArts", "cs8PtwyofciNZtZEgwS0", "SOs5pRG1f8aDU+NYlAU=", 66);
        e.getMessage();
        this.nf.setText("You agree to the Terms of Use and Privacy Policy.");
        return;
    L3:
        if (this.nf != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L15;
        Spanned r6 = Html.fromHtml(r5, 63);     // Catch: Exception -> L8
        this.nf.setText(r6);     // Catch: Exception -> L8
        return;
    }
}
