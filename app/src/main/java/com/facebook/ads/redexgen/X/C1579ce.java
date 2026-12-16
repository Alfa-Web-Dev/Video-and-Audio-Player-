package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ce, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1579ce extends AnimatorListenerAdapter {
    public static String[] A01;
    public final /* synthetic */ C0775Ag A00;

    static {
        A01 = new String[]{"3J5cDVad4mW9vkElMc3OsUS7r8EZlE39", "h6bRkPy553bCAy1amrHUM8RqxgIOW2o8", "fpksqhdo9EiL3TJLaFmG7oCu1r9K", "lJjW0qitu5NILdXsS3BRz5RQsDn5loSa", "jrjPtqo2TtT08iP8QxuH9QitSJIqaNJp", "hUMcZshotDkSaD7wdQ9kJfmyHpwJvjMA", "tSCKCWomP5vbOsQQ1Yiozev7D3nD5ATQ", "aWL5kyBMd9kZhCXXBXyyL0Q3N4I1ZWNc"};
    }

    public C1579ce(C0775Ag r3) {
        this.A00 = r3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r5) {
        if (C0775Ag.A06(this.A00) == false) goto L9;
        View r3 = C0775Ag.A00(this.A00);
        String[] r4 = A01;
        String r6 = r4[7];
        String r7 = r4[3];
        if (r6.charAt(14) != r7.charAt(14)) goto L7;
        String[] r8 = A01;
        r8[1] = "5h3ewWtRejeXOmvUGpWApkn5USeyTQr7";
        r8[6] = "VmmYRwr0EoTUCeedPY4atWiJqM07FMep";
        AbstractC2428qc.A0I(r3);
        goto L9
    L7:
        throw new RuntimeException();
    L9:
        C0775Ag.A00(this.A00).setAlpha(0.0f);
        C0775Ag.A03(this.A00, EnumC1602d1.A05);
        if (C0775Ag.A01(this.A00) == null) goto L13;
        C0775Ag.A01(this.A00).setListener(null);
        C0775Ag.A02(this.A00, null);
        return;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        C0775Ag.A03(this.A00, EnumC1602d1.A03);
        if (C0775Ag.A01(this.A00) == null) goto L6;
        C0775Ag.A01(this.A00).setListener(null);
        C0775Ag.A02(this.A00, null);
        return;
    }
}
