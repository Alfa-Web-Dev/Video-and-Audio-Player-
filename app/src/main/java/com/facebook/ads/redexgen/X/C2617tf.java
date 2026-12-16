package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2617tf extends Drawable {
    public static byte[] A0G;
    public static String[] A0H;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public String A04;
    public String A05;
    public String A06;
    public WeakReference<C1518bf> A07;
    public boolean A08;
    public final Paint A09;
    public final Paint A0A;
    public final Paint A0B;
    public final Path A0C;
    public final Handler A0D;
    public final TextPaint A0E;
    public final Runnable A0F;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0G, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 62);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A0G = new byte[]{65, 73, 21, 42, 38, 52, 121, 99, 24, 87, 94, 24, 81, 93, 49, 18, 28, 25, 24, 25, 93, 117, 109, 113, 113, 109, 114, 55, 21, 6, 16, 84, 86, 113, 118, 107, 118, 126, 115, 118, 101, 118, 113, 120, 49, 49, 49, 60, 11, 4, 79, 68, 127, 122, 127, 126, 102, 127, 108, 83, 95, 77, 91, 88, 83, 86, 83, 78, 67, 26, 121, 82, 95, 89, 81, 95, 72, 26, 84, 85, 78, 26, 73, 95, 78, 32, 104, 48, 125, 51, 96, 33, 39, 47};
    }

    static {
        A0H = new String[]{"Mp", "s1okci9AACeOEsTaqEhejkWwVhqIiyNU", "empHZDdin7c86b5ED3ajK85vhcLRVQYd", "QRrQz6m9v7aBhecCWxUXgpf0lUmjJya0", "Hctlswo9ad12sYru2lKVThOw6NzJy2jW", "0MQcFv6TsH62DS4QTRzsSvzajYizZeJ9", "0Y", "3fR7fZsYHtoPr7aoRN1kO3di1PlcoJD4"};
        A04();
    }

    public C2617tf() {
        this.A09 = new Paint();
        this.A0A = new Paint();
        this.A0C = new Path();
        this.A0E = new TextPaint();
        this.A0B = new Paint();
        this.A0D = new Handler();
        this.A0F = new C0887Eo(this);
        this.A09.setColor(Color.argb(127, 36, 36, 36));
        this.A09.setStyle(Paint.Style.FILL_AND_STROKE);
        this.A0A.setAntiAlias(true);
        this.A0A.setColor(Color.argb(191, 0, 255, 0));
        this.A0A.setStrokeWidth(20.0f);
        this.A0A.setStyle(Paint.Style.STROKE);
        this.A0E.setAntiAlias(true);
        this.A0E.setColor(-1);
        this.A0E.setStyle(Paint.Style.FILL_AND_STROKE);
        this.A0E.setTextSize(30.0f);
        this.A0B.setColor(Color.argb(Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, 0, 0, 0));
        this.A0B.setStyle(Paint.Style.FILL_AND_STROKE);
        A07();
    }

    public static /* synthetic */ Handler A00(C2617tf r3) {
        return r3.A0D;
    }

    public static /* synthetic */ Runnable A01(C2617tf r3) {
        return r3.A0F;
    }

    private void A03() {
        StringBuilder r4 = new StringBuilder();
        int r5 = this.A00;
        String r3 = A02(0, 1, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        if (r5 <= 0) goto L5;
        r4.append(A02(27, 5, 74));
        r4.append(this.A01 + 1);
        r4.append(A02(8, 4, 6));
        r4.append(this.A00);
    L19:
        r4.append(A02(1, 7, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE));
        if (this.A07 != null) goto L22;
    L23:
        r4.append(A02(58, 27, 4));
    L24:
        this.A05 = r4.toString();
        float r7 = -2.1474836E9f;
        String[] r6 = this.A05.split(r3);
        int r8 = r6.length;
        int r9 = 0;
    L25:
        if (r9 >= r8) goto L32;
        String r10 = r6[r9];
        r7 = Math.max(r7, this.A0E.measureText(r10, 0, r10.length()));
        r9 = r9 + 1;
        goto L25
    L32:
        this.A02 = (int) (0.5f + r7);
        invalidateSelf();
        return;
    L22:
        if (this.A07.get() == null) goto L23;
        r4.append(this.A07.get().A0R());
        goto L24
    L5:
        if (TextUtils.isEmpty(this.A06) == true) goto L8;
        r4.append(this.A06);
        r4.append(r3);
    L8:
        if (TextUtils.isEmpty(this.A04) == true) goto L10;
        r4.append(this.A04);
        r4.append(r3);
    L10:
        r4.append(A02(47, 4, 81));
        r4.append(A02(21, 6, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE));
        r4.append(A02(12, 9, 67));
        if (this.A03 <= 0) goto L28;
        long r11 = Math.max(0, System.currentTimeMillis() - this.A03);
        int r12 = (int) (r11 / 3600000);
        long r13 = r11 % 3600000;
        int minutes = (int) (r13 / 60000);
        int r14 = (int) ((r13 % 60000) / 1000);
        if (r12 <= 0) goto L15;
        r4.append(r12);
        r4.append(A02(85, 2, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE));
    L15:
        if (r12 > 0) goto L17;
        if (minutes > 0) goto L17;
    L18:
        r4.append(r14);
        r4.append(A02(89, 5, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE));
    L17:
        r4.append(minutes);
        r4.append(A02(87, 2, 99));
        goto L18
    L28:
        String[] r15 = A0H;
        String r16 = r15[3];
        String r17 = r15[1];
        if (r16.charAt(18) == r17.charAt(18)) goto L35;
        String[] r18 = A0H;
        r18[4] = "KaVl90AUCQiyYrscuVoIg37eW2R2JvQo";
        r18[2] = "0pxfQADbA4sIF5gDourAGVlubWCldmoZ";
        r4.append(A02(51, 7, 47));
        goto L19
    L35:
        throw new RuntimeException();
    }

    public static /* synthetic */ void A05(C2617tf r3) {
        r3.A03();
    }

    public static /* synthetic */ boolean A06(C2617tf r3) {
        return r3.A08;
    }

    public final void A07() {
        this.A00 = 0;
        this.A01 = -1;
        this.A05 = A02(32, 15, 33);
        this.A02 = 100;
        this.A06 = null;
        this.A03 = -1;
        this.A07 = null;
        A0D(false);
    }

    public final void A08(int r3, int r4) {
        this.A00 = r3;
        this.A01 = r4;
        A03();
    }

    public final void A09(long r3) {
        this.A03 = r3;
        A03();
    }

    public final void A0A(C1518bf r3) {
        this.A07 = new WeakReference(r3);
        A03();
    }

    public final void A0B(String r3) {
        this.A04 = r3;
        A03();
    }

    public final void A0C(String r3) {
        this.A06 = r3;
        A03();
    }

    public final void A0D(boolean r3) {
        this.A08 = r3;
        if (this.A08 == false) goto L7;
        this.A0D.post(this.A0F);
    L5:
        invalidateSelf();
        return;
    L7:
        this.A0D.removeCallbacks(this.A0F);
        goto L5
    }

    public final boolean A0E() {
        return this.A08;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r19) {
        if (this.A08 == true) goto L5;
        return;
    L5:
        int r3 = r19.getWidth();
        int r4 = r19.getHeight();
        r19.drawRect(0.0f, 0.0f, r3, r4, this.A09);
        StaticLayout textLayout = new StaticLayout(this.A05, this.A0E, this.A02, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        float r8 = r3 / 2.0f;
        float r7 = r4 / 2.0f;
        float r6 = textLayout.getWidth() / 2.0f;
        float r5 = textLayout.getHeight() / 2.0f;
        float canvasMiddleY = r8 - r6;
        float textMiddleX = r7 - r5;
        float textMiddleY = r8 + r6;
        r19.drawRect(canvasMiddleY - 40.0f, textMiddleX - 40.0f, textMiddleY + 40.0f, (r7 + r5) + 40.0f, this.A0B);
        r19.save();
        r19.translate(r8 - r6, r7 - r5);
        textLayout.draw(r19);
        r19.restore();
        this.A0C.reset();
        this.A0C.moveTo(0.0f, 0.0f);
        this.A0C.lineTo(r3, 0.0f);
        this.A0C.lineTo(r3, r4);
        this.A0C.lineTo(0.0f, r4);
        this.A0C.lineTo(0.0f, 0.0f);
        r19.drawPath(this.A0C, this.A0A);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r3) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter r3) {
    }
}
