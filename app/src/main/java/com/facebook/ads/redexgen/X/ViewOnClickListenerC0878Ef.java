package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ef, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ViewOnClickListenerC0878Ef extends AbstractC2653uG implements View.OnClickListener {
    public static byte[] A0F;
    public static String[] A0G;
    public static final int A0H = 0;
    public int A00;
    public int A01;
    public Bitmap A02;
    public Paint A03;
    public Rect A04;
    public C0952Hc A05;
    public C2373pi A06;
    public C0882Ej A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public final C2645u8 A0D;
    public final Map<String, String> A0E;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A0F, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] ^ r6;
        if (A0G[2].length() != 4) goto L8;
        A0G[3] = "DG";
        r7[r8] = (byte) (r3 ^ 83);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A04() {
        A0F = new byte[]{64, 78, -84, -39, 78, 86, 121, 33, 95, 80, 85, 95, 87, 99, 79, 83, 73, 78, 95, 89, 28, 24, 87, 23, 31, 9, 9, 31, 20, 29, 31, 8, 58, 32, 12, 37, 97, 12, 55, 54, 32, 58, 52, 61, 90, 92, 74, 93, 76, 67, 70, 76, 68, -68, -55};
    }

    static {
        A0G = new String[]{"idQnrwKrPQs0c3zYYHT6WTvW1aXoRMqQ", "Gekt1WHQiHnIJqxdwB9j8FzDtIJy1cfJ", "sF2V", "CdtBVDHmuEaNC9R8", "jtmNaJ8NDkAfiILRFeCM3WK", "aXO2Ks7stxeTyHMnCxwSATKtkmhK3bmt", "xmLEl9t0StR", ""};
        A04();
        A0H = AbstractC2386pv.A0D;
    }

    public ViewOnClickListenerC0878Ef(C0952Hc r12, AbstractC1043Ks r13, C1746fN r14, InterfaceC2226nG r15, InterfaceC2461r9 r16, C1518bf r17, C2419qT r18, InterfaceC2398q8 r19) {
        this(r12, r13.A1X(), r14, r13.A32().A0K().A07(), r15, r16, r17, r18, r13.A33(), r19);
        this.A0D.A0A(r13);
    }

    public ViewOnClickListenerC0878Ef(C0952Hc r11, String r12, C1746fN r13, InterfaceC2226nG r14, InterfaceC2461r9 r15, C1518bf r16, C2419qT r17, C1752fT r18) {
        this(r11, r12, r13, false, r14, r15, r16, r17, r18);
    }

    public ViewOnClickListenerC0878Ef(C0952Hc r11, String r12, C1746fN r13, boolean r14, InterfaceC2226nG r15, InterfaceC2461r9 r16, C1518bf r17, C2419qT r18, C1752fT r19) {
        super(r11, r13);
        this.A0E = new HashMap();
        this.A0C = false;
        this.A05 = r11;
        this.A0B = r14;
        this.A0D = new C2645u8(r11, r12, r17, r18, r15, r19, r16);
        setOnClickListener(this);
        AbstractC2428qc.A0H(1001, this);
    }

    public ViewOnClickListenerC0878Ef(C0952Hc r12, String r13, C1746fN r14, boolean r15, InterfaceC2226nG r16, InterfaceC2461r9 r17, C1518bf r18, C2419qT r19, C1752fT r20, InterfaceC2398q8 r21) {
        super(r12, r14);
        this.A0E = new HashMap();
        this.A0C = false;
        this.A05 = r12;
        this.A0B = r15;
        this.A0D = new C2645u8(r12, r13, r18, r19, r16, r20, r17, r21);
        setOnClickListener(this);
        AbstractC2428qc.A0H(1001, this);
    }

    public static Bitmap A00(Drawable r5) {
        if ((r5 instanceof BitmapDrawable) == true) goto L5;
        Bitmap r4 = Bitmap.createBitmap(r5.getIntrinsicWidth(), r5.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas r3 = new Canvas(r4);
        r5.setBounds(0, 0, r3.getWidth(), r3.getHeight());
        r5.draw(r3);
        return r4;
    L5:
        return ((BitmapDrawable) r5).getBitmap();
    }

    private void A02() {
        if (this.A0B == true) goto L5;
        return;
    L5:
        if (this.A0A != null) goto L7;
        return;
    L7:
        if (this.A0A.contains(A01(20, 12, 41)) == false) goto L11;
        EnumC2439qn r3 = EnumC2439qn.A0q;
    L9:
        this.A02 = A00(AbstractC2440qo.A03(this.A05, r3));
        this.A03 = new Paint();
        setPadding(A0H, 0, A0H, 0);
        return;
    L11:
        r3 = EnumC2439qn.A1E;
        goto L9
    }

    private void A03() {
        if (this.A06 == null) goto L6;
        this.A06.A06();
    L6:
        if (this.A07 == null) goto L9;
        this.A07.A04();
        return;
    }

    public static boolean A05(AbstractC1043Ks r5) {
        if (r5.A2x() > 0) goto L5;
    L8:
        return false;
    L5:
        if (r5.A2v() < 0) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2653uG
    public final void A0D() {
        if (TextUtils.isEmpty(this.A09) == false) goto L6;
        super.A0D();
        return;
    L6:
        String buttonText = getText().toString();
        if (TextUtils.isEmpty(buttonText) == false) goto L9;
        return;
    L9:
        String text = A01(53, 2, 45);
        int r3 = buttonText.indexOf(text);
        if (r3 <= 0) goto L12;
        String text2 = buttonText.substring(0, r3);
        buttonText = text2.trim();
    L12:
        String text3 = A01(5, 3, 89);
        String[] words = buttonText.split(text3);
        int i3 = 0;
    L14:
        if (i3 >= words.length) goto L16;
        StringBuilder r4 = new StringBuilder();
        String text4 = words[i3];
        String text5 = text4.substring(0, 1).toUpperCase(Locale.getDefault());
        StringBuilder r5 = r4.append(text5);
        String text6 = words[i3];
        String text7 = text6.substring(1).toLowerCase(Locale.getDefault());
        String text8 = r5.append(text7).toString();
        words[i3] = text8;
        i3 = i3 + 1;
        goto L14
    L16:
        StringBuilder r6 = new StringBuilder();
        String text9 = A01(0, 1, 51);
        StringBuilder r7 = r6.append(AbstractC2646u9.A01(text9, words));
        String text10 = A01(1, 4, 61);
        StringBuilder r8 = r7.append(text10);
        String text11 = this.A09;
        String text12 = r8.append(text11).toString();
        super.setText(text12);
    }

    public final EnumC1700ec A0E(String r6) {
        if (TextUtils.isEmpty(this.A08) == true) goto L7;
        if (TextUtils.isEmpty(this.A0A) == true) goto L7;
        A03();
        this.A0E.put(A01(8, 12, 111), r6);
        Map<String, String> r4 = this.A0E;
        String r3 = String.valueOf(this.A0C);
        r4.put(A01(32, 12, 0), r3);
        return this.A0D.A06(this.A08, this.A0A, this.A0E);
    L7:
        return EnumC1700ec.A08;
    }

    public final void A0F() {
        if (this.A0E.isEmpty() == true) goto L5;
        this.A0E.clear();
    L5:
        this.A0D.A08();
    }

    public final void A0G(C1748fP r3) {
        if (TextUtils.isEmpty(r3.A04()) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3.A05()) == true) goto L9;
        this.A09 = null;
        setText(r3.A05());
        return;
    }

    public final void A0H(InterfaceC2644u7 r3) {
        this.A0D.A0C(r3);
    }

    public final boolean A0I(AbstractC1043Ks r10, AbstractC2454r2 r11) {
        if (this.A06 == null) goto L5;
    L13:
        return false;
    L5:
        if (A05(r10) == false) goto L13;
        if (r10.A36().A02() != null) goto L9;
    L10:
        return false;
    L9:
        if (r10.A36().A01() == null) goto L10;
        this.A07 = new C0882Ej(r10.A2v(), r10.A2x(), r10.A2w(), r10.A36().A02(), r10.A36().A01(), r11, this);
        this.A06 = new C2373pi(r10.A2x(), this.A07);
        this.A06.A07();
        return true;
    }

    public String getClickUrl() {
        return this.A0A;
    }

    public C2645u8 getCtaActionHelper() {
        return this.A0D;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r5) {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        A0E(A01(44, 9, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        A03();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas r6) {
        if (this.A02 == null) goto L5;
        this.A04 = new Rect(0, 0, this.A02.getWidth(), this.A02.getHeight());
        this.A01 = this.A02.getWidth();
        this.A00 = 12;
        int shift = (this.A01 + this.A00) / 2;
        r6.save();
        r6.translate(shift, 0.0f);
    L5:
        super.onDraw(r6);
        if (this.A02 == null) goto L12;
        CharSequence text = getText();
        if (text == null) goto L10;
        float r3 = getPaint().measureText(text.toString()) + 10.0f;
        float textWidth = getWidth();
        int r4 = (int) ((((textWidth / 2.0f) - (r3 / 2.0f)) - this.A01) - this.A00);
        int left = (getHeight() / 2) - (this.A01 / 2);
        r6.drawBitmap(this.A02, this.A04, new Rect(r4, left, this.A01 + r4, this.A01 + left), this.A03);
    L10:
        r6.restore();
        return;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View r3, int r4) {
        super.onVisibilityChanged(r3, r4);
        if (r4 == 0) goto L6;
        A03();
        return;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean r3) {
        super.onWindowFocusChanged(r3);
        if (r3 == true) goto L6;
        A03();
        return;
    }

    public void setClickUrl(String r3) {
        this.A0A = r3;
    }

    public void setClickUrl(String r3, Map<String, String> extraData) {
        this.A0A = r3;
        this.A0E.putAll(extraData);
    }

    public void setCta(C1748fP r3, String r4, Map<String, String> extraData) {
        setCta(r3, r4, extraData, null);
    }

    public void setCta(C1748fP r3, String r4, Map<String, String> extraData, InterfaceC2398q8 r5, InterfaceC2644u7 r6) {
        setCta(r3, r4, extraData, r6);
        this.A0D.A0B(r5);
    }

    public void setCta(C1748fP r6, String r7, Map<String, String> r8, InterfaceC2644u7 r9) {
        this.A08 = r7;
        this.A0A = r6.A06();
        this.A0E.putAll(r8);
        this.A0D.A0D(r9);
        String ctaMetadata = r6.A05();
        if (TextUtils.isEmpty(ctaMetadata) == true) goto L6;
        String buttonText = this.A0A;
        if (TextUtils.isEmpty(buttonText) == true) goto L6;
        String r4 = r6.A04();
        if (TextUtils.isEmpty(r4) == false) goto L17;
        String buttonText2 = null;
    L11:
        this.A09 = buttonText2;
        if (TextUtils.isEmpty(r4) == true) goto L16;
        StringBuilder r3 = new StringBuilder().append(ctaMetadata);
        String buttonText3 = A01(1, 4, 61);
        String buttonText4 = r3.append(buttonText3).append(r4).toString();
        setText(buttonText4);
    L14:
        A02();
        return;
    L16:
        setText(ctaMetadata);
        goto L14
    L17:
        buttonText2 = r4;
    L6:
        setVisibility(8);
    }

    public void setIsInAppBrowser(boolean r3) {
        this.A0D.A0E(r3);
    }

    public void setV2Design(boolean r3) {
        this.A0C = r3;
    }
}
