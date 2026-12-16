package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ri, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class DialogC2496ri extends Dialog {
    public static byte[] A07;
    public static final int A08 = 0;
    public static final int A09 = 0;
    public static final int A0A = 0;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public static final int A0D = 0;
    public static final int A0E = 0;
    public static final int A0F = 0;
    public static final int A0G = 0;
    public static final int A0H = 0;
    public static final int A0I = 0;
    public static final int A0J = 0;
    public long A00;
    public String A01;
    public boolean A02;
    public final Handler A03;
    public final C1762fd A04;
    public final C0952Hc A05;
    public final C2234nO A06;

    public static String A05(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A07, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 75);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A07 = new byte[]{52, 24, 7, 30, 18, 19, 9, 37, 58, 35, 47, 57, 106, 58, 56, 37, 39, 37, 106, 41, 37, 46, 47, 106, 62, 37, 106, 41, 38, 35, 58, 40, 37, 43, 56, 46, 62, 18, 13, 4, 115, 99, 126, 102, 98, 116, 99, 78, 117, 116, 98, 101, 99, 126, 104, 116, 117, 83, 92, 89, 64, 82, 95, 81, 66, 84, 100, 105, 115, 109, 105, 115, 115, 95, 115, 111, 117, 114, 99, 101, 64, 77, 87, 73, 77, 87, 87, 69, 72, 123, 80, 77, 73, 65, 123, 87, 77, 74, 71, 65, 123, 87, 76, 75, 83, 74, 123, 73, 87, 57, 59, 38, 36, 38, 105, 42, 38, 45, 44, 49, 44, 40, 32, 26, 54, 44, 43, 38, 32, 26, 54, 45, 42, 50, 43, 26, 40, 54, 109, 107, 125, 106};
    }

    static {
        A06();
        A0G = AbstractC2386pv.A0C;
        A0H = AbstractC2386pv.A0C;
        A0A = AbstractC2386pv.A06;
        A0B = AbstractC2386pv.A0A;
        A0I = AbstractC2386pv.A06;
        A0J = AbstractC2386pv.A0K;
        A09 = AbstractC2386pv.A06;
        A08 = AbstractC2386pv.A0L;
        A0C = AbstractC2386pv.A0X;
        A0D = AbstractC2386pv.A0A;
        A0F = AbstractC2386pv.A0X;
        A0E = AbstractC2386pv.A06;
    }

    public DialogC2496ri(Activity r4, C0952Hc r5, C1762fd r6, C2234nO r7) {
        super(r4);
        this.A03 = new Handler(Looper.getMainLooper());
        this.A00 = 0;
        this.A01 = A05(138, 4, 83);
        this.A02 = false;
        this.A05 = r5;
        this.A04 = r6;
        this.A06 = r7;
    }

    public static int A00(Button r4) {
        TextPaint r5 = r4.getPaint();
        return ((int) Math.ceil(Math.max(r5.measureText(A05(36, 4, 54)), r5.measureText(A05(0, 6, 60))))) + (A0D * 2);
    }

    private View A01() {
        Context r3 = getContext();
        LinearLayout r4 = new LinearLayout(r3);
        r4.setOrientation(1);
        r4.setPadding(A0H, A0H, A0H, A0H);
        GradientDrawable r7 = new GradientDrawable();
        r7.setColor(-854793);
        r7.setCornerRadii(new float[]{A0G, A0G, A0G, A0G, 0.0f, 0.0f, 0.0f, 0.0f});
        r4.setBackground(r7);
        if (A0B() == false) goto L6;
        r4.addView(A02(r3), A04(0));
    L6:
        if (TextUtils.isEmpty(this.A04.A04) == true) goto L9;
        TextView r5 = new TextView(r3);
        r5.setText(this.A04.A04);
        r5.setTextSize(2, 16.0f);
        r5.setTypeface(Typeface.DEFAULT_BOLD);
        r5.setTextColor(-16448251);
        r4.addView(r5, A04(A0I));
    L9:
        if (TextUtils.isEmpty(this.A04.A03) == true) goto L11;
        TextView r6 = new TextView(r3);
        r6.setText(this.A04.A03);
        r6.setTextSize(2, 14.0f);
        r6.setTextColor(-10131605);
        r4.addView(r6, A04(A0J));
    L11:
        r4.addView(A03(r3), A04(A0I));
        return r4;
    }

    private View A02(Context r7) {
        LinearLayout r4 = new LinearLayout(r7);
        r4.setOrientation(0);
        r4.setGravity(16);
        C2662uP r3 = new C2662uP(this.A05);
        r3.setFullCircleCorners(true);
        r3.setBackground(new ColorDrawable(0));
        r4.addView(r3, new LinearLayout.LayoutParams(A08, A08));
        if (TextUtils.isEmpty(this.A04.A00) == true) goto L6;
        new AsyncTaskC0886En(r3, this.A05).A05(A08, A08).A07(this.A04.A00);
    L6:
        if (TextUtils.isEmpty(this.A04.A01) == true) goto L8;
        TextView r5 = new TextView(r7);
        r5.setText(this.A04.A01);
        r5.setTextSize(2, 18.0f);
        r5.setTypeface(Typeface.DEFAULT_BOLD);
        r5.setTextColor(-16448251);
        LinearLayout.LayoutParams nameParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        nameParams.leftMargin = A09;
        r4.addView(r5, nameParams);
    L8:
        return r4;
    }

    private View A03(Context r9) {
        LinearLayout r5 = new LinearLayout(r9);
        r5.setOrientation(0);
        r5.setGravity(16);
        r5.setPadding(A0B, A0B, A0B, A0B);
        GradientDrawable r3 = new GradientDrawable();
        r3.setColor(-1);
        r3.setCornerRadius(A0A);
        r5.setBackground(r3);
        TextView r4 = new TextView(r9);
        r4.setText(this.A04.A02);
        r4.setTextSize(2, 14.0f);
        r4.setTypeface(Typeface.DEFAULT_BOLD);
        r4.setTextColor(-16448251);
        r5.addView(r4, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final Button r6 = new Button(r9);
        r6.setAllCaps(false);
        r6.setTextSize(2, 14.0f);
        r6.setTypeface(Typeface.DEFAULT_BOLD);
        r6.setMinHeight(0);
        r6.setMinimumHeight(0);
        r6.setPadding(A0D, A0F, A0D, A0F);
        A09(r6);
        r6.setContentDescription(A05(6, 30, 1));
        r6.setMinWidth(A00(r6));
        r6.setOnClickListener(new ViewOnClickListenerC2494rg(this, r6));
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(-2, -2);
        buttonParams.leftMargin = A0E;
        r5.addView(r6, buttonParams);
        return r5;
    }

    public static LinearLayout.LayoutParams A04(int r3) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.topMargin = r3;
        return params;
    }

    private void A07(final Button r6) {
        ClipboardManager r4 = (ClipboardManager) getContext().getSystemService(A05(57, 9, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));
        if (r4 == null) goto L5;
        String r3 = this.A04.A02;
        r4.setPrimaryClip(ClipData.newPlainText(A05(109, 10, 2), r3));
    L5:
        HashMap r5 = new HashMap();
        String r7 = String.valueOf(SystemClock.elapsedRealtime() - this.A00);
        r5.put(A05(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 19, 14), r7);
        this.A06.A04(EnumC2233nN.A0r, r5);
        A08(r6);
        this.A03.postDelayed(new RunnableC2495rh(r6), 1500);
    }

    public static void A08(Button r3) {
        r3.setText(A05(0, 6, 60));
        r3.setTextColor(-16448251);
        GradientDrawable r4 = new GradientDrawable();
        r4.setColor(-1775893);
        r4.setCornerRadius(A0C);
        r3.setBackground(r4);
    }

    public static void A09(Button r3) {
        r3.setText(A05(36, 4, 54));
        r3.setTextColor(-1);
        GradientDrawable r4 = new GradientDrawable();
        r4.setColor(-11903495);
        r4.setCornerRadius(A0C);
        r3.setBackground(r4);
    }

    public static /* synthetic */ void A0A(Button r3) {
        A09(r3);
    }

    private boolean A0B() {
        if (TextUtils.isEmpty(this.A04.A01) == true) goto L5;
    L6:
        return true;
    L5:
        if (TextUtils.isEmpty(this.A04.A00) == false) goto L6;
        return false;
    }

    public final void A0C() {
        this.A01 = A05(40, 17, 90);
        dismiss();
    }

    public final /* synthetic */ void A0D(Button r3, View r4) {
        A07(r3);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.A00 != 0) goto L5;
    L7:
        this.A03.removeCallbacksAndMessages(null);
        super.dismiss();
        return;
    L5:
        if (this.A02 == true) goto L7;
        this.A02 = true;
        HashMap r4 = new HashMap();
        String r3 = String.valueOf(SystemClock.elapsedRealtime() - this.A00);
        r4.put(A05(80, 29, 111), r3);
        r4.put(A05(66, 14, 75), this.A01);
        this.A06.A04(EnumC2233nN.A0s, r4);
        goto L7
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle r4) {
        super.onCreate(r4);
        requestWindowFeature(1);
        setContentView(A01());
        setCanceledOnTouchOutside(true);
        Window r3 = getWindow();
        if (r3 == null) goto L6;
        r3.setBackgroundDrawable(new ColorDrawable(0));
        r3.setLayout(-1, -2);
        r3.setGravity(80);
        WindowManager.LayoutParams attrs = r3.getAttributes();
        attrs.dimAmount = 0.4f;
        r3.setAttributes(attrs);
        r3.addFlags(2);
        return;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (this.A00 != 0) goto L5;
        this.A00 = SystemClock.elapsedRealtime();
        this.A06.A04(EnumC2233nN.A0t, null);
    L5:
        super.show();
    }
}
