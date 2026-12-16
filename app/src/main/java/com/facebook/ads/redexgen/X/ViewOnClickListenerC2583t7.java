package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.t7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2583t7 implements View.OnClickListener {
    public static String[] A01;
    public final /* synthetic */ F2 A00;

    static {
        A01 = new String[]{"Vv5FfAmJbj1DWBwz1cnmO8YdvjH2dXTg", "Vk", "Og140H81ZKkTdd89dTXnvM5WMiUkVqOU", CmcdData.STREAM_TYPE_LIVE, "ZV8yFvN", "ZLvjXfbhtayfPu5dTUoCC8YBVzcskEH4", "1CU", "7PUp1YoqJXCOaTwE08JWfyRfSPJfIV7z"};
    }

    public ViewOnClickListenerC2583t7(F2 r3) {
        this.A00 = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r4) {
        if (AbstractC2313oi.A02(this) == false) goto L17;
        return;
    L17:
        F2.A04(this.A00).A0F().AAa();     // Catch: Throwable -> L10
        if (F2.A05(this.A00) == null) goto L19;
        F2.A05(this.A00).AEP();     // Catch: Throwable -> L10
        return;
    L19:
        return;
    L10:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        if (A01[2].charAt(4) != '0') goto L14;
        A01[3] = "xjJ2L6BmMYLJnRX";
        return;
    L14:
        throw new RuntimeException();
    }
}
