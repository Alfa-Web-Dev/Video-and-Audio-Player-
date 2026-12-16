package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0822Cb extends AbstractC1967j1 {
    public static byte[] A0R;
    public static String[] A0S;
    public int A00;
    public long A01;
    public C2649uC A02;
    public Runnable A03;
    public boolean A04;
    public boolean A05;
    public float A06;
    public int A07;
    public int A08;
    public InterfaceC2749vo A09;
    public InterfaceC2751vq A0A;
    public C1518bf A0B;
    public List<C2282oC> A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public final Handler A0H;
    public final C06233t A0I;
    public final boolean A0J;
    public final int A0K;
    public final Context A0L;
    public final C0997Iv A0M;
    public final AbstractC1975j9 A0N;
    public final InterfaceC2752vr A0O;
    public final InterfaceC2753vs A0P;
    public final Set<Integer> A0Q;

    public static String A05(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0R, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_SSL_BAD_RECORD_MAC_ALERT);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0A() {
        A0R = new byte[]{-26, -6, -7, -12, 4, -11, -15, -26, -2, 4, -22, -13, -26, -25, -15, -22, -23, 4, -11, -26, -9, -26, -14, 7, 17, 29, 4, 7, 16, 17, 18, 29, 20, 7, 2, 3, 13, 29, 14, -1, 16, -1, 11, -5, -12, -15, -6, -14, -22, 4, -15, -22, -5, -22, -15, 4, -11, -26, -9, -26, -14};
    }

    static {
        A0S = new String[]{"vVts3290hN8iYOphvTtUHsw8p", "g", "QXZRYfiopoOIgyOb", "uRY3EBcOhcPzIFCW", "1yhQGC5wOot73mjsntHrCCOy6H7", "ngPHprqJPXgJBcmGEhNrmzVf2B4dA5Oh", "DCeBbFrEMIUsiq6", "addqTveDrmk"};
        A0A();
    }

    public C0822Cb(C06233t r4, int r5, int r6, C1518bf r7, Bundle r8, boolean r9) {
        this.A0Q = new HashSet();
        this.A0F = true;
        this.A0D = true;
        this.A0E = true;
        this.A08 = -1;
        this.A06 = 0.0f;
        this.A0H = new Handler(Looper.getMainLooper());
        this.A05 = false;
        this.A00 = 0;
        this.A01 = 5000;
        this.A04 = false;
        this.A0P = new C0825Ce(this);
        this.A0A = new C0824Cd(this);
        this.A0O = new C0823Cc(this);
        this.A0M = r4.getLayoutManager();
        this.A0K = r5;
        this.A07 = r6;
        this.A0B = r7;
        this.A0N = new C0996Iu(r4.getContext());
        this.A0L = r4.getContext();
        this.A0I = r4;
        this.A0J = r9;
        r4.A1o(this);
        A0H(r8);
    }

    private E7 A03(int r3, int r4) {
        return A04(r3, r4, true);
    }

    private E7 A04(int r7, int r8, boolean r9) {
        E7 r5 = null;
    L3:
        if (r7 > r8) goto L30;
        E7 r3 = (E7) this.A0M.A1z(r7);
        if (r3 == null) goto L8;
        if (r3.A1s() == true) goto L38;
        boolean r4 = A0m(r3);
        int i3 = A0S[2].length();
        if (i3 != 16) goto L13;
        A0S[0] = "";
        if (r5 != null) goto L26;
        if (r3.A1t() == false) goto L26;
        if (r4 == false) goto L26;
        if (this.A0Q.contains(Integer.valueOf(r7)) == true) goto L26;
        if (r9 == true) goto L23;
    L24:
        r5 = r3;
        goto L26
    L23:
        if (A0M(r3, this.A0K) == true) goto L24;
    L26:
        if (r3.A1t() == false) goto L29;
        if (r4 == true) goto L29;
        A0G(r7, false);
    L29:
        r7 = r7 + 1;
        goto L3
    L13:
        throw new RuntimeException();
    L38:
        return null;
    L8:
        return null;
    L30:
        return r5;
    }

    private void A06() {
        if (this.A0E == true) goto L5;
        return;
    L5:
        int lastVisibleItem = this.A0M.A39();
        int firstVisibleItem = this.A0M.A3A();
        E7 r3 = A03(lastVisibleItem, firstVisibleItem);
        if (r3 == null) goto L9;
        r3.A1q();
        return;
    }

    private void A07() {
        if (this.A03 == null) goto L6;
        this.A0H.removeCallbacks(this.A03);
        this.A03 = null;
        return;
    }

    private void A08() {
        int r3 = this.A0M.A38();
        if (this.A0J == false) goto L6;
        A0B(r3);
        return;
    L6:
        A0C(r3);
    }

    private void A09() {
        A07();
        if (this.A05 == false) goto L10;
        int r3 = this.A00;
        if (A0S[3].length() != 16) goto L7;
        A0S[0] = "AtU1br2N8k1ZZmtyeIfqsYSd";
        if (r3 <= 1) goto L18;
        this.A03 = new RunnableC2283oD(this);
        this.A0H.postDelayed(this.A03, this.A01);
        if (this.A02 == null) goto L19;
        C2649uC r5 = this.A02;
        long r4 = this.A01;
        if (A0S[0].length() == 21) goto L17;
        A0S[3] = "UAA6j1XDT1stqytK";
        r5.A0C(r4);
        return;
    L17:
        r5.A0C(r4);
        return;
    L19:
        return;
    L18:
        return;
    L7:
        throw new RuntimeException();
    }

    private void A0B(int r5) {
        if (r5 != (-1)) goto L5;
        return;
    L5:
        if (this.A00 <= 0) goto L16;
        int r3 = this.A00 - 1;
        if (A0S[0].length() == 21) goto L14;
        A0S[2] = "Njy78PeapAzvoM0t";
        if (r5 < r3) goto L12;
        A0Y();
        return;
    L12:
        A0c(r5 + 1);
        return;
    L14:
        throw new RuntimeException();
    }

    private void A0C(int r3) {
        if (r3 >= 0) goto L4;
        return;
    L4:
        if (r3 >= (this.A07 - 1)) goto L8;
        A0c(r3 + 1);
        return;
    }

    private void A0D(int r4) {
        E7 r3 = A04(r4 + 1, this.A0M.A3A(), false);
        if (r3 == null) goto L6;
        r3.A1q();
        A0c(((Integer) r3.getTag(-1593835536)).intValue());
        return;
    }

    private void A0E(int r3, int r4) {
    L2:
        if (r3 > r4) goto L4;
        A0b(r3);
        r3 = r3 + 1;
        goto L2
    }

    private final void A0F(int r3, int r4) {
        A0a(r3);
        A0a(r4);
    }

    private void A0G(int r3, boolean r4) {
        if (r4 == false) goto L5;
        this.A0Q.add(Integer.valueOf(r3));
        return;
    L5:
        this.A0Q.remove(Integer.valueOf(r3));
    }

    private void A0H(Bundle r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        this.A06 = r5.getFloat(A05(43, 18, 39), 0.0f);
        this.A0E = r5.getBoolean(A05(0, 23, 39), true);
        this.A0F = r5.getBoolean(A05(23, 20, 64), true);
    }

    public static /* synthetic */ void A0I(C0822Cb r3) {
        r3.A08();
    }

    public static /* synthetic */ void A0J(C0822Cb r3, int r4) {
        r3.A0D(r4);
    }

    public static /* synthetic */ void A0K(C0822Cb r3, int r4, boolean r5) {
        r3.A0G(r4, r5);
    }

    private boolean A0L() {
        if (this.A0K != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean A0M(AbstractC2686un r7, int r8) {
        if (r8 != 2) goto L8;
        int r3 = AbstractC2388px.A04.widthPixels;
        if (A0S[5].charAt(29) != '5') goto L7;
        A0S[0] = "Sny8hSa0LYjBAej7q";
        int allowedAreaMaxX = r3 - 1;
    L10:
        if (r8 != 2) goto L18;
        int furthestX = 1;
    L12:
        float r4 = r7.getX();
        int allowedAreaMinX = r7.getWidth();
        if (((int) (r4 + allowedAreaMinX)) <= allowedAreaMaxX) goto L15;
    L17:
        return false;
    L15:
        if (r7.getX() < furthestX) goto L17;
        return true;
    L18:
        int r5 = AbstractC2388px.A04.widthPixels;
        int allowedAreaMinX2 = r7.getWidth();
        furthestX = (int) (((r5 - allowedAreaMinX2) * 0.7f) / 2.0f);
        goto L12
    L7:
        throw new RuntimeException();
    L8:
        allowedAreaMaxX = (int) (((r7.getWidth() + AbstractC2388px.A04.widthPixels) * 1.3f) / 2.0f);
        goto L10
    }

    private boolean A0N(E7 r3) {
        if (this.A0F == true) goto L5;
    L8:
        return false;
    L5:
        if (r3.A1t() == false) goto L8;
        this.A0F = false;
        return true;
    }

    public static /* synthetic */ boolean A0O(C0822Cb r3) {
        return r3.A0L();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1967j1
    public void A0P(C7N r3, int r4) {
        super.A0P(r3, r4);
        if (r4 != 1) goto L6;
        A0Y();
        return;
    L6:
        if (r4 != 0) goto L13;
        this.A0G = true;
        A06();
        if (this.A05 == false) goto L11;
        A09();
        return;
    L11:
        if (this.A02 == null) goto L15;
        this.A02.A08();
        return;
    L15:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1967j1
    public void A0Q(C7N r3, int r4, int r5) {
        super.A0Q(r3, r4, r5);
        this.A0G = false;
        if (this.A0D == false) goto L5;
        this.A0G = true;
        A06();
        this.A0D = false;
    L5:
        int lastVisibleItem = this.A0M.A39();
        int firstVisibleItem = this.A0M.A3A();
        A0F(lastVisibleItem, firstVisibleItem);
        A0E(lastVisibleItem, firstVisibleItem);
        A0d(lastVisibleItem, firstVisibleItem, r4);
    }

    public final InterfaceC2751vq A0R() {
        return this.A0A;
    }

    public final InterfaceC2752vr A0S() {
        return this.A0O;
    }

    public final InterfaceC2753vs A0T() {
        return this.A0P;
    }

    public final void A0U() {
        this.A08 = -1;
        int r3 = this.A0M.A39();
        int i3 = this.A0M.A3A();
    L3:
        if (r3 > i3) goto L17;
        if (r3 < 0) goto L18;
        E7 r4 = (E7) this.A0M.A1z(r3);
        if (r4 == null) goto L11;
        if (r4.A1s() == false) goto L11;
        this.A08 = r3;
        r4.A1p();
        return;
    L11:
        r3 = r3 + 1;
        goto L3
    L18:
        return;
    }

    public final void A0V() {
        A07();
        if (this.A02 == null) goto L10;
        C2649uC r3 = this.A02;
        if (A0S[0].length() == 21) goto L9;
        String[] r4 = A0S;
        r4[6] = "JMVDYeTpoC0fdlF";
        r4[7] = "BlNVWh9QARl";
        r3.A09();
        return;
    L9:
        throw new RuntimeException();
    }

    public final void A0W() {
        E7 r3 = (E7) this.A0M.A1z(this.A08);
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.A08 < 0) goto L9;
        r3.A1q();
        return;
    }

    public final void A0X() {
        if (this.A05 == false) goto L8;
        A09();
        if (this.A02 == null) goto L9;
        this.A02.A0A();
        return;
    L9:
        return;
    }

    public final void A0Y() {
        this.A05 = false;
        A07();
        if (this.A02 == null) goto L6;
        this.A02.A08();
        return;
    }

    public final /* synthetic */ void A0Z() {
        if (this.A05 == true) goto L5;
        return;
    L5:
        if (this.A0I == null) goto L15;
        int r3 = this.A0M.A38();
        if (r3 != (-1)) goto L10;
        r3 = 0;
    L10:
        int curPos = this.A00;
        if (r3 < (curPos - 1)) goto L14;
        A0Y();
        return;
    L14:
        int curPos2 = r3 + 1;
        A0c(curPos2);
        return;
    }

    public final void A0a(int r6) {
        E7 r4 = (E7) this.A0M.A1z(r6);
        if (r4 != null) goto L5;
        return;
    L5:
        if (A0m(r4) == true) goto L13;
        String[] r3 = A0S;
        String r5 = r3[6];
        String r7 = r3[7];
        if (r5.length() == r7.length()) goto L11;
        A0S[0] = "Vxamqv9qm4zlsVVB8";
        A0j(r4, false);
        return;
    L11:
        throw new RuntimeException();
    }

    public final void A0b(int r4) {
        E7 r3 = (E7) this.A0M.A1z(r4);
        if (r3 != null) goto L6;
        return;
    L6:
        if (A0m(r3) == false) goto L9;
        A0j(r3, true);
    L9:
        if (A0N(r3) == true) goto L11;
        return;
    L11:
        if (this.A0C == null) goto L19;
        C2282oC r5 = this.A0C.get(((Integer) r3.getTag(-1593835536)).intValue());
        InterfaceC2753vs r6 = this.A0P;
        if (r5.A03().A0I().A0A() == false) goto L17;
        float r7 = 0.0f;
    L15:
        r6.setVolume(r7);
        return;
    L17:
        r7 = 1.0f;
        goto L15
    }

    public final void A0c(int r3) {
        this.A0N.A0H(r3);
        this.A0M.A2c(this.A0N);
    }

    public final void A0d(int r5, int r6, int r7) {
        if (A0L() == true) goto L5;
        return;
    L5:
        if (this.A09 == null) goto L22;
        int recomputeFrom = this.A0M.A38();
        if (recomputeFrom == (-1)) goto L17;
    L9:
        this.A09.ALv(recomputeFrom);
        if (this.A05 == true) goto L23;
        C2649uC r3 = this.A02;
        String[] r4 = A0S;
        String r8 = r4[1];
        String r9 = r4[4];
        int recomputeFrom2 = r8.length();
        int firstCompletelyVisible = r9.length();
        if (recomputeFrom2 == firstCompletelyVisible) goto L21;
        String[] r10 = A0S;
        r10[1] = RequestConfiguration.MAX_AD_CONTENT_RATING_G;
        r10[4] = "5LK315oexhQLrUarwjj5oXtvCwP";
        if (r3 == null) goto L24;
        this.A02.A08();
        return;
    L24:
        return;
    L21:
        throw new RuntimeException();
    L23:
        return;
    L17:
        if (r7 >= 0) goto L19;
        recomputeFrom = r5;
        goto L9
    L19:
        recomputeFrom = r6;
        goto L9
    }

    public final void A0e(int r3, long r4) {
        this.A00 = r3;
        this.A01 = r4;
        this.A05 = true;
        A09();
    }

    public final void A0f(Bundle r4) {
        r4.putFloat(A05(43, 18, 39), this.A06);
        r4.putBoolean(A05(0, 23, 39), this.A0E);
        r4.putBoolean(A05(23, 20, 64), this.A0F);
    }

    public void A0g(View r3, boolean r4) {
        if (this.A04 == false) goto L5;
        return;
    L5:
        if (r4 == false) goto L9;
        float r5 = 1.0f;
    L7:
        r3.setAlpha(r5);
        return;
    L9:
        r5 = 0.5f;
        goto L7
    }

    public final void A0h(C2649uC r3) {
        this.A02 = r3;
    }

    public final void A0i(InterfaceC2749vo r3) {
        this.A09 = r3;
    }

    public void A0j(E7 r5, boolean r6) {
        if (A0L() == false) goto L5;
        A0g(r5, r6);
    L5:
        if (r6 == true) goto L14;
        boolean r3 = r5.A1s();
        String[] r4 = A0S;
        String r7 = r4[6];
        String r8 = r4[7];
        if (r7.length() == r8.length()) goto L13;
        A0S[2] = "slnyAJQBNPORwedJ";
        if (r3 == false) goto L15;
        r5.A1p();
        return;
    L15:
        return;
    L13:
        throw new RuntimeException();
    }

    public void A0k(List<C2282oC> r3) {
        this.A0C = r3;
    }

    public final void A0l(boolean r3) {
        this.A04 = r3;
    }

    public boolean A0m(View r3) {
        Rect rect = new Rect();
        r3.getGlobalVisibleRect(rect);
        if ((rect.width() / r3.getWidth()) < 0.15f) goto L6;
        return true;
    L6:
        return false;
    }
}
