package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.widget.ImageView;
import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2565sp implements Animator.AnimatorListener {
    public static String[] A01;
    public final /* synthetic */ C2568ss A00;

    static {
        A01 = new String[]{"r6", "bVJPQaulgKDHimm", "RpxD8acy23ZrWMoMoEki1eEj", "WgeOexNGWA3", "5qTbKwc0jtUHxQqH3lYGxYOC", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, ExifInterface.LONGITUDE_WEST, "dP8RYXXOG0JTpSUXjUj"};
    }

    public C2565sp(C2568ss r3) {
        this.A00 = r3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r3) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        C2568ss.A0N(this.A00, false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator r3) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator r6) {
        if (C2568ss.A01(this.A00) != EnumC2574sy.A04) goto L6;
        C2568ss.A00(this.A00).setPadding(AbstractC2386pv.A0U, AbstractC2386pv.A00, AbstractC2386pv.A0U, AbstractC2386pv.A00);
        C2568ss.A00(this.A00).setVisibility(0);
        return;
    L6:
        ImageView r4 = C2568ss.A00(this.A00);
        int r3 = AbstractC2386pv.A0K;
        String[] r5 = A01;
        String r7 = r5[4];
        String r8 = r5[0];
        if (r7.length() == r8.length()) goto L10;
        String[] r9 = A01;
        r9[7] = "cojYyWZBQfnBocKade4";
        r9[1] = "Bd90P08BZQAuzco";
        r4.setPadding(r3, AbstractC2386pv.A00, AbstractC2386pv.A0K, AbstractC2386pv.A00);
        return;
    L10:
        throw new RuntimeException();
    }
}
