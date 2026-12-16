package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2597tL extends LinearLayout {
    public static byte[] A04;
    public static String[] A05;
    public static final int A06 = 0;

    @Nullable
    public Bitmap A00;
    public TextView A01;
    public TextView A02;
    public final C0952Hc A03;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 8);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A04 = new byte[]{107, 119, 119, 115, 112};
        String[] r3 = A05;
        String r4 = r3[5];
        String r5 = r3[0];
        if (r4.length() != r5.length()) goto L5;
        A05[2] = "0iSOIWjBNzRrFyLbOy7sJWW5VG7vj16T";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A05 = new String[]{"rybz38pXB9X39cwsoqFfGwBKt2i8OhQ", "LePR7deMi3PH1SNHBT9O", "3nfXBExj5KU92NItEL7UbwmFptXoAyKk", "NauGHui9tU94UIUuur0IyrfT8CcnHRpj", "jCn5Tns9CSZU", "w3DEeQDG58r6C2cvHP24TJBqgTEEun6", "7xmWA6JS6", "WYHqkeA8qC0kGKRV06CdOWMSOzVOE9Zh"};
        A02();
        A06 = AbstractC2386pv.A06;
    }

    public C2597tL(C0952Hc r3) {
        super(r3);
        this.A03 = r3;
        A01();
    }

    private void A01() {
        setOrientation(1);
        this.A02 = new TextView(getContext());
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, -2);
        this.A02.setTextColor(-16250871);
        this.A02.setTextSize(2, 15.0f);
        this.A02.setEllipsize(TextUtils.TruncateAt.END);
        this.A02.setSingleLine(true);
        this.A02.setVisibility(8);
        this.A02.setGravity(17);
        this.A02.setTypeface(Typeface.DEFAULT_BOLD);
        addView(this.A02, r3);
        this.A01 = new TextView(getContext());
        LinearLayout.LayoutParams subtitleTextViewParams = new LinearLayout.LayoutParams(-2, -2);
        this.A01.setAlpha(0.5f);
        this.A01.setTextColor(-9211021);
        this.A01.setTextSize(2, 12.0f);
        this.A01.setCompoundDrawablePadding(AbstractC2386pv.A0B);
        this.A01.setEllipsize(TextUtils.TruncateAt.END);
        this.A01.setSingleLine(true);
        this.A01.setVisibility(8);
        this.A01.setGravity(17);
        addView(this.A01, subtitleTextViewParams);
        if (C2205mv.A2z(this.A03) == false) goto L10;
        TextView r4 = this.A02;
        String[] r5 = A05;
        String r6 = r5[5];
        String r7 = r5[0];
        if (r6.length() != r7.length()) goto L7;
        A05[4] = "oekAhlM5gA8b";
        r4.setVisibility(4);
        this.A01.setVisibility(4);
        return;
    L7:
        throw new RuntimeException();
    }

    private Bitmap getPadlockBitmap() {
        if (this.A00 != null) goto L6;
        this.A00 = AbstractC2440qo.A01(EnumC2439qn.A0S);
        this.A00 = Bitmap.createScaledBitmap(this.A00, A06, A06, true);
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
        if (A00(0, 5, 11).equals(r4.getScheme()) == false) goto L13;
        BitmapDrawable r5 = new BitmapDrawable(getResources(), getPadlockBitmap());
    L9:
        r3.setCompoundDrawablesRelativeWithIntrinsicBounds(r5, null, null, null);
        String[] r6 = A05;
        if (r6[5].length() != r6[0].length()) goto L12;
        A05[4] = "1ZNDTk2jSNrze57SG6j3";
        this.A01.setVisibility(0);
        return;
    L12:
        throw new RuntimeException();
    L13:
        r5 = null;
        goto L9
    }

    public void setTitle(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        this.A02.setText(null);
        this.A02.setVisibility(4);
        return;
    L6:
        this.A02.setText(r3);
        this.A02.setVisibility(0);
    }
}
