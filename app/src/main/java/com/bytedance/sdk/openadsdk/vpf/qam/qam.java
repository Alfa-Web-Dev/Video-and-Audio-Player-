package com.bytedance.sdk.openadsdk.vpf.qam;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.wc.dvi;
import com.bytedance.sdk.component.wc.nih;
import com.bytedance.sdk.openadsdk.core.model.as;
import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.nih.sh;
import com.bytedance.sdk.openadsdk.utils.yfq;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class qam {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.vpf.qam.qam$qam, reason: collision with other inner class name */
    public interface InterfaceC0144qam {
        void qam(int r3, String r4, Throwable r5);

        void qam(String r3, nf r4);
    }

    public qam() {
    }

    public void qam(com.bytedance.sdk.openadsdk.vpf.qam r3, final InterfaceC0144qam r4, int r5, int r6, ImageView.ScaleType r7, String r8, final int r9, as r10) {
        nih r11 = sh.qam(r3.qam).qam(r3.nf).qam(r5).nf(r6).jdl(yfq.wc(xp.qam())).sh(yfq.sh(xp.qam())).nf(r8).qam(r7).qam(!TextUtils.isEmpty(r8));
        if (r9 > 0) goto L5;
    L7:
        r11.lej(1);
    L8:
        r11.qam(new com.bytedance.sdk.openadsdk.nih.nf(r10, r3.qam, new AnonymousClass2(this, r4)));
        return;
    L5:
        if (Build.VERSION.SDK_INT < 26) goto L7;
        r11.lej(2).qam(new AnonymousClass1(this, r9));
        goto L8
    }

    protected void qam(dvi r5, InterfaceC0144qam r6) {
        if (r6 == null) goto L20;
        Object r3 = r5.nf();
        int r4 = qam(r5);
        if ((r3 instanceof Drawable) == false) goto L8;
        r6.qam(r5.qam(), new nf((Drawable) r3, r4));
        return;
    L8:
        if ((r3 instanceof byte[]) == false) goto L11;
        r6.qam(r5.qam(), new nf((byte[]) r3, r4));
        return;
    L11:
        Bitmap r7 = null;
        if ((r3 instanceof Bitmap) == true) goto L14;
        r6.qam(0, "not bitmap or gif result!", null);
        return;
    L14:
        if ((r5.lej() instanceof Bitmap) == false) goto L16;
        r7 = (Bitmap) r5.lej();
    L16:
        r6.qam(r5.qam(), new nf((Bitmap) r3, r7, r4));
        return;
    }

    private int qam(dvi r3) {
        Map<String, String> r4 = r3.sh();
        if (r4 == null) goto L10;
        Object r5 = r4.get(CampaignEx.JSON_KEY_IMAGE_SIZE);
        if (r5 != null) goto L7;
        return 0;
    L7:
        if ((r5 instanceof Integer) == true) goto L9;
        return 0;
    L9:
        return ((Integer) r5).intValue();
    L10:
        return 0;
    }

    protected void qam(int r3, String r4, Throwable r5, InterfaceC0144qam r6) {
        if (r6 == null) goto L5;
        r6.qam(r3, r4, r5);
        return;
    }
}
