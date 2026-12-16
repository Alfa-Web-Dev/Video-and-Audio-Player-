package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2598tM extends LinearLayout {
    public static byte[] A04;
    public static String[] A05;
    public static final int A06 = 0;

    @Nullable
    public Drawable A00;
    public TextView A01;
    public TextView A02;
    public final C0952Hc A03;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        byte[] r3 = {7, 27, 27, 31, 28};
        if (A05[4].length() != 0) goto L5;
        A05[1] = "lhzBP3Bo4mEfv1CoOUdrfuIGeogVZlJ";
        A04 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A05 = new String[]{"c3XyMVVK2ZPeOt0e4CLBNBDbK", "DsCUYZfHfFO6YC0ZUz1", "eLhkJXERmPgt", "", "", "5cC1cV814bBflaO82eB2FX5nm", "", "kS5kSd3yRJfI"};
        A02();
        A06 = AbstractC2386pv.A0Q;
    }

    public C2598tM(C0952Hc r3) {
        super(r3);
        this.A03 = r3;
        A01();
    }

    private void A01() {
        setOrientation(1);
        this.A02 = new TextView(getContext());
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, -2);
        this.A02.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.A02.setTextSize(2, 20.0f);
        this.A02.setEllipsize(TextUtils.TruncateAt.END);
        this.A02.setSingleLine(true);
        this.A02.setVisibility(8);
        this.A02.setGravity(17);
        addView(this.A02, r3);
        this.A01 = new TextView(getContext());
        LinearLayout.LayoutParams subtitleTextViewParams = new LinearLayout.LayoutParams(-2, -2);
        this.A01.setAlpha(0.5f);
        this.A01.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.A01.setTextSize(2, 15.0f);
        this.A01.setCompoundDrawablePadding(A06);
        this.A01.setEllipsize(TextUtils.TruncateAt.END);
        this.A01.setSingleLine(true);
        this.A01.setVisibility(8);
        this.A01.setGravity(17);
        addView(this.A01, subtitleTextViewParams);
        if (C2205mv.A2z(this.A03) == false) goto L6;
        this.A02.setVisibility(4);
        this.A01.setVisibility(4);
        return;
    }

    private Drawable getPadlockDrawable() {
        if (this.A00 != null) goto L6;
        this.A00 = AbstractC2440qo.A03(this.A03, EnumC2439qn.A0R);
    L6:
        return this.A00;
    }

    public void setSubtitle(@Nullable String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L6;
        this.A01.setText(null);
        this.A01.setVisibility(4);
        return;
    L6:
        Uri r4 = AbstractC2354pP.A00(r7);
        this.A01.setText(r4.getHost());
        TextView r3 = this.A01;
        if (A00(0, 5, 24).equals(r4.getScheme()) == false) goto L10;
        Drawable r5 = getPadlockDrawable();
    L9:
        r3.setCompoundDrawablesRelativeWithIntrinsicBounds(r5, null, null, null);
        this.A01.setVisibility(0);
        return;
    L10:
        r5 = null;
        goto L9
    }

    public void setTitle(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        this.A02.setText(null);
        String[] r3 = A05;
        String r5 = r3[6];
        String r6 = r3[3];
        if (r5.length() != r6.length()) goto L7;
        A05[4] = "";
        this.A02.setVisibility(4);
        return;
    L7:
        throw new RuntimeException();
    L8:
        this.A02.setText(r4);
        this.A02.setVisibility(0);
    }
}
