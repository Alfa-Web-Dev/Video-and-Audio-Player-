package com.bytedance.adsdk.ugeno.nih.lej;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.nih.sh.lej;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qam extends lej {
    private int oud;

    public qam(Context r3) {
        super(r3);
        this.oud = ViewCompat.MEASURED_STATE_MASK;
    }

    private String rmk(String r3) {
        String r4 = cd(r3);
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return "";
    L7:
        return "local://".concat(String.valueOf(r4));
    }

    public abstract String cd(String r3);

    @Override // com.bytedance.adsdk.ugeno.nih.sh.lej
    protected String lej() {
        return "drawable";
    }

    @Override // com.bytedance.adsdk.ugeno.nih.sh.lej, com.bytedance.adsdk.ugeno.nf.lej
    public void nf() {
        this.qam = rmk(this.qam);
        super.nf();
        ((com.bytedance.adsdk.ugeno.nih.sh.qam) this.jdl).setColorFilter(this.oud);
        ((com.bytedance.adsdk.ugeno.nih.sh.qam) this.jdl).setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    @Override // com.bytedance.adsdk.ugeno.nih.sh.lej, com.bytedance.adsdk.ugeno.nf.lej
    public void qam(String r3, String r4) {
        super.qam(r3, r4);
        r3.getClass();
        if (r3.equals("textColor") == true) goto L5;
        return;
    L5:
        this.oud = com.bytedance.adsdk.ugeno.qgq.qam.qam(r4);
    }
}
