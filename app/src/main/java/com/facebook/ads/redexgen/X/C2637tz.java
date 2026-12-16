package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2637tz {
    public static byte[] A0D;
    public static String[] A0E;
    public static final C2634tw A0F = null;
    public final long A00;
    public final Handler A01;
    public final ImageView A02;
    public final ImageView A03;
    public final LinearLayout A04;
    public final AbstractC1043Ks A05;
    public final C1758fZ A06;
    public final C1820ga A07;
    public final C0952Hc A08;
    public final C2234nO A09;
    public final InterfaceC2461r9 A0A;
    public final Runnable A0B;
    public final String A0C;

    public C2637tz(C0952Hc r12, AbstractC1043Ks r13, InterfaceC2461r9 r14, C2234nO r15) {
        C1g.A09(r12, A04(0, 7, Sdk.SDKError.Reason.TPAT_ERROR_VALUE));
        C1g.A09(r13, A04(7, 10, 111));
        C1g.A09(r14, A04(91, 8, 66));
        long r7 = 0;
        this(r12, r13, r14, r15, r7, 16, null);
    }

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0D, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 80);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A0D = new byte[]{44, 56, 55, 61, 46, 65, 61, 35, 32, 51, 32, 1, 52, 45, 35, 43, 36, 8, 6, 21, -30, 5, -28, 9, 16, 10, 4, 6, 20, -10, 19, 13, -55, -49, -49, -49, -54, 9, 7, 22, -27, 14, 11, 7, 16, 22, -10, 17, 13, 7, 16, -54, -48, -48, -48, -53, 45, 43, 58, 15, 52, 57, 58, 39, 52, 41, 43, -18, -12, -12, -12, -17, -68, -70, -55, -91, -74, -68, -70, -103, -70, -55, -74, -66, -63, -56, 125, -125, -125, -125, 126, -2, -5, 5, 6, -9, 0, -9, 4};
        String[] r3 = A0E;
        String r4 = r3[2];
        String r5 = r3[6];
        if (r4.length() != r5.length()) goto L5;
        String[] r6 = A0E;
        r6[7] = "K7rq3ZqVwi51vIgSRq4yu0Er";
        r6[5] = "uBKDrs2e18M4jWmvww3MNJui";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A0E = new String[]{"w0encVdYtdlBuFlKTlHrfY7S0n4CAx8C", "RPvB1E5DRSMpZE0XwjUJChA7md", CmcdData.OBJECT_TYPE_MANIFEST, "0sdiocFjTGqGOE6eOjz3o9Wki0pUi8AG", "t59k1azDDG0CEGUW7T70unsK474cSBoL", "GDmY36m9tWAlRY7MBLkOah4A", "t", "WOpZArfWPc2Ge2JtC4HX3vgB"};
        A05();
        A0F = new C2634tw(null);
    }

    public C2637tz(C0952Hc r6, AbstractC1043Ks r7, InterfaceC2461r9 r8, C2234nO r9, long r10) {
        C1g.A09(r6, A04(0, 7, Sdk.SDKError.Reason.TPAT_ERROR_VALUE));
        C1g.A09(r7, A04(7, 10, 111));
        C1g.A09(r8, A04(91, 8, 66));
        this.A08 = r6;
        this.A05 = r7;
        this.A0A = r8;
        this.A09 = r9;
        this.A00 = r10;
        this.A01 = new Handler(Looper.getMainLooper());
        C1820ga r3 = AbstractC1821gb.A00(this.A08.A02());
        C1g.A08(r3, A04(56, 16, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE));
        this.A07 = r3;
        String r4 = this.A05.A37();
        C1g.A08(r4, A04(37, 19, 82));
        this.A0C = r4;
        C1758fZ r5 = this.A05.A35();
        C1g.A08(r5, A04(72, 19, 5));
        this.A06 = r5;
        ImageView r11 = new ImageView(this.A08);
        r11.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        r11.setImageBitmap(AbstractC2440qo.A01(EnumC2439qn.A0C));
        AbstractC2428qc.A0H(1104, r11);
        this.A02 = r11;
        ImageView r12 = new ImageView(this.A08);
        r12.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        r12.setImageBitmap(AbstractC2440qo.A01(EnumC2439qn.A0D));
        AbstractC2428qc.A0H(1105, r12);
        this.A03 = r12;
        this.A0B = new RunnableC2636ty(this);
        LinearLayout r13 = new LinearLayout(this.A08);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-2, -2);
        r14.addRule(12);
        r14.addRule(11);
        r14.setMargins(0, 0, AbstractC2386pv.A0n, 0);
        r13.setLayoutParams(r14);
        r13.setPadding(AbstractC2386pv.A0y, AbstractC2386pv.A0y, 0, 0);
        r13.addView(this.A02);
        r13.addView(this.A03);
        AbstractC2428qc.A0H(1103, r13);
        r13.setOnClickListener(new ViewOnClickListenerC2635tx(this, r13));
        this.A04 = r13;
        A07(8);
    }

    public /* synthetic */ C2637tz(C0952Hc r8, AbstractC1043Ks r9, InterfaceC2461r9 r10, C2234nO r11, long r12, int r14, AbstractC05801h r15) {
        long r5 = r12;
        if ((r14 & 16) == 0) goto L5;
        r5 = 1500;
    L5:
        this(r8, r9, r10, r11, r5);
    }

    public static final /* synthetic */ long A00(C2637tz r3) {
        return r3.A00;
    }

    public static final /* synthetic */ ImageView A01(C2637tz r3) {
        return r3.A03;
    }

    public static final /* synthetic */ C0952Hc A02(C2637tz r3) {
        return r3.A08;
    }

    public static final /* synthetic */ Runnable A03(C2637tz r3) {
        return r3.A0B;
    }

    private final void A06() {
        C2234nO r3 = this.A09;
        if (r3 == null) goto L5;
        r3.A04(EnumC2233nN.A0A, null);
    L5:
        boolean r4 = true;
        if (this.A07.A0O(this.A08.A02(), true) == false) goto L9;
        this.A0A.ABW(this.A0C, this.A06);
        return;
    L9:
        String r5 = this.A06.A00();
        C1g.A08(r5, A04(17, 20, 81));
        if (r5.length() <= 0) goto L13;
    L11:
        if (r4 == false) goto L14;
        C2349pK.A0P(new C2349pK(), this.A08, AbstractC2354pP.A00(this.A06.A00()), this.A0C);
        return;
    L14:
        return;
    L13:
        r4 = false;
        goto L11
    }

    private final void A07(int r4) {
        if (r4 != 0) goto L6;
        this.A03.setVisibility(0);
        this.A02.setVisibility(8);
        return;
    L6:
        this.A03.setVisibility(8);
        this.A02.setVisibility(0);
    }

    public static final /* synthetic */ void A08(C2637tz r3) {
        r3.A06();
    }

    public static final /* synthetic */ void A09(C2637tz r3, int r4) {
        r3.A07(r4);
    }

    public final LinearLayout A0A() {
        return this.A04;
    }

    public final void A0B() {
        this.A01.removeCallbacks(this.A0B);
    }

    public final void A0C() {
        this.A01.removeCallbacks(this.A0B);
        if (this.A03.getVisibility() != 0) goto L6;
        A07(8);
        return;
    }
}
