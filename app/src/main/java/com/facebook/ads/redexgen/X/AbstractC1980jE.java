package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.view.View;
import androidx.media3.muxer.WebmConstants;
import androidx.mediarouter.media.MediaRouter;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1980jE {
    public static byte[] A0I;
    public static String[] A0J;
    public static final List<Object> A0K = null;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public AbstractC1980jE A06;
    public AbstractC1980jE A07;
    public C7N A08;
    public WeakReference<C7N> A09;
    public List<Object> A0A;
    public List<Object> A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public C1970j4 A0F;
    public boolean A0G;
    public final View A0H;

    public static String A0D(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0I, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 42);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0F() {
        A0I = new byte[]{120, 49, 60, 101, 89, 16, 30, 23, 22, 11, 28, 29, 107, 34, 37, 61, 42, 39, 34, 47, 9, 71, 70, 9, 89, 72, 91, 76, 71, 93, 20, 90, 91, 64, 20, 70, 81, 87, 77, 87, 88, 85, 86, 88, 81, 28, 123, 43, 52, 40, 50, 47, 50, 52, 53, 102, 114, 32, 55, 63, 61, 36, 55, 54, 18, 65, 81, 64, 83, 66, 18, 25, 77, 84, 73, 125, 92, 77, 88, 90, 81, 92, 93, 58, 111, 116, 120, 117, 111, 116, 126, 100, 49, 42, 32, 33, 34, 45, 42, 33, 32, 100, 37, 32, 37, 52, 48, 33, 54, 100, 52, 43, 55, 45, 48, 45, 43, 42, 41, 124, 121, 109, 104, 125, 108, 81, 22, 26, 85, 86, 94, 106, 85, 73, 7, 76, 64, 16, 44, 16, 15, 19, 90, 96, 95, 83, 65, 69, 122, 118, 100, 91, 124, 127, 119, 118, 97, 104, 118, 76, 89, 89, 76, 78, 69, 72, 73, 126, 78, 95, 76, 93, 112, 95, 103, 108, 101, 106, 99, 97, 87, 103, 118, 101, 116, 89, 48, 42, 11, 60, 58, 32, 58, 53, 56, 59, 53, 60, 121, 61, 60, 58, 43, 60, 52, 60, 55, 45, 60, 61, 121, 59, 60, 53, 54, 46, 121, 105, 99, 121, 44, 55, 52, 56, 45, 58, 49, 60, 61, 121, 41, 56, 48, 43, 121, 54, 63, 121, 42, 60, 45, 16, 42, 11, 60, 58, 32, 56, 59, 53, 60, 113, 112, 121, 58, 56, 53, 53, 42, 121, 63, 54, 43, 121, 31, 2, 19, 27, 32, 31, 19, 1, 86, 27, 23, 15, 86, 24, 25, 2, 86, 20, 19, 86, 24, 3, 26, 26, 19};
        String[] r3 = A0J;
        String r4 = r3[5];
        String r5 = r3[1];
        if (r4.charAt(21) != r5.charAt(21)) goto L5;
        String[] r6 = A0J;
        r6[5] = "ATZarWDBMn8zDwozKxOA19Yjdj8cqMYP";
        r6[1] = "9Y2h7opSRjFz5DGljetO79QOLWaAi3pM";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A0J = new String[]{"RjjM", "koSvj4DxhDjUOCe4EMKks9dnOG3CuiGu", "aGHSBrQSfGZtxcbyILmCKrnGyIhpjEzu", "3xCBACovNHKuv2JvT7we0utPzpikn", "cVLYlYPRz01pIgpGABaAmbt5GOW22sRw", "rNQ6SroUNOr34Wm88sisB9VlrwVLSnji", "gjKr", "5vAD1AgEgb1ZXBUPAvYh"};
        A0F();
        A0K = Collections.EMPTY_LIST;
    }

    public AbstractC1980jE(View r4) {
        this.A03 = -1;
        this.A01 = -1;
        this.A05 = -1;
        this.A00 = -1;
        this.A04 = -1;
        this.A06 = null;
        this.A07 = null;
        this.A0A = null;
        this.A0B = null;
        this.A0D = 0;
        this.A0F = null;
        this.A0G = false;
        this.A0E = 0;
        this.A02 = -1;
        if (r4 == null) goto L7;
        this.A0H = r4;
        return;
    L7:
        throw new IllegalArgumentException(A0D(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_ANOTHER_SELECTED, 24, 92));
    }

    public static /* synthetic */ int A0B(AbstractC1980jE r3) {
        return r3.A0C;
    }

    public static /* synthetic */ C1970j4 A0C(AbstractC1980jE r3, C1970j4 r4) {
        r3.A0F = r4;
        return r4;
    }

    private void A0E() {
        if (this.A0A != null) goto L6;
        this.A0A = new ArrayList();
        this.A0B = Collections.unmodifiableList(this.A0A);
        return;
    }

    public static /* synthetic */ void A0G(AbstractC1980jE r3, C7N r4) {
        r3.A0I(r4);
    }

    public static /* synthetic */ void A0H(AbstractC1980jE r3, C7N r4) {
        r3.A0J(r4);
    }

    private void A0I(C7N r3) {
        this.A0E = AbstractC1882hb.A00(this.A0H);
        r3.A26(this, 4);
    }

    private void A0J(C7N r3) {
        r3.A26(this, this.A0E);
        this.A0E = 0;
    }

    private boolean A0K() {
        if ((this.A0C & 16) == 0) goto L5;
    L8:
        return false;
    L5:
        if (AbstractC1882hb.A0G(this.A0H) == false) goto L8;
        return true;
    }

    private boolean A0L() {
        if ((this.A0C & 16) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean A0M() {
        if ((this.A0C & 512) == 0) goto L5;
    L6:
        return true;
    L5:
        if (A0m() == true) goto L6;
        return false;
    }

    public static /* synthetic */ boolean A0N(AbstractC1980jE r3) {
        return r3.A0G;
    }

    public static /* synthetic */ boolean A0O(AbstractC1980jE r3) {
        return r3.A0L();
    }

    public static /* synthetic */ boolean A0P(AbstractC1980jE r3) {
        return r3.A0K();
    }

    public static /* synthetic */ boolean A0Q(AbstractC1980jE r3, boolean r4) {
        r3.A0G = r4;
        return r4;
    }

    public final int A0R() {
        if (this.A08 != null) goto L7;
        return -1;
    L7:
        return this.A08.A1E(this);
    }

    public final int A0S() {
        return this.A00;
    }

    public final int A0T() {
        if (this.A04 != (-1)) goto L7;
        return this.A03;
    L7:
        return this.A04;
    }

    public final int A0U() {
        return this.A01;
    }

    public final long A0V() {
        return this.A05;
    }

    public final List<Object> A0W() {
        if ((this.A0C & 1024) != 0) goto L17;
        if (this.A0A == null) goto L11;
        int r3 = this.A0A.size();
        if (A0J[2].charAt(8) == 'd') goto L15;
        String[] r4 = A0J;
        r4[5] = "2DcmVbWbN7IXAuYZB7QLz9ixHDr4nD2H";
        r4[1] = "B34awafHihlIJm5KsMjOG9HfWfhHTq0p";
        if (r3 == 0) goto L11;
        return this.A0B;
    L15:
        throw new RuntimeException();
    L11:
        return A0K;
    L17:
        return A0K;
    }

    public final void A0X() {
        this.A01 = -1;
        this.A04 = -1;
    }

    public final void A0Y() {
        if (this.A0A == null) goto L5;
        this.A0A.clear();
    L5:
        this.A0C &= -1025;
    }

    public final void A0Z() {
        this.A0C &= -33;
    }

    public final void A0a() {
        this.A0C &= -257;
    }

    public final void A0b() {
        this.A0C = 0;
        this.A03 = -1;
        this.A01 = -1;
        this.A05 = -1;
        this.A04 = -1;
        this.A0D = 0;
        this.A06 = null;
        this.A07 = null;
        A0Y();
        this.A0E = 0;
        this.A02 = -1;
        C7N.A0t(this);
    }

    public final void A0c() {
        if (this.A01 != (-1)) goto L6;
        this.A01 = this.A03;
        return;
    }

    public final void A0d() {
        this.A0F.A0d(this);
    }

    public final void A0e(int r3) {
        this.A0C |= r3;
    }

    public final void A0f(int r3, int r4) {
        this.A0C = (this.A0C & (~r4)) | (r3 & r4);
    }

    public final void A0g(int r3, int r4, boolean r5) {
        A0e(8);
        A0h(r4, r5);
        this.A03 = r3;
    }

    public final void A0h(int r3, boolean r4) {
        if (this.A01 != (-1)) goto L6;
        this.A01 = this.A03;
    L6:
        if (this.A04 != (-1)) goto L8;
        this.A04 = this.A03;
    L8:
        if (r4 == false) goto L10;
        this.A04 += r3;
    L10:
        this.A03 += r3;
        if (this.A0H.getLayoutParams() == null) goto L14;
        ((C1963ix) this.A0H.getLayoutParams()).A01 = true;
        return;
    }

    public final void A0i(C1970j4 r3, boolean r4) {
        this.A0F = r3;
        this.A0G = r4;
    }

    public final void A0j(Object r3) {
        if (r3 != null) goto L7;
        A0e(1024);
        return;
    L7:
        if ((1024 & this.A0C) != 0) goto L9;
        A0E();
        this.A0A.add(r3);
        return;
    }

    public final void A0k(boolean r5) {
        int r3 = this.A0D;
        if (r5 == false) goto L9;
        int r4 = r3 - 1;
    L5:
        this.A0D = r4;
        if (A0J[4].charAt(7) != 'R') goto L8;
        A0J[7] = "l8mjsSEKM";
        if (this.A0D >= 0) goto L14;
        this.A0D = 0;
        Log.e(A0D(143, 4, 28), A0D(WebmConstants.MkvEbmlElement.PIXEL_HEIGHT, 78, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) + this);
        return;
    L14:
        if (r5 == false) goto L16;
    L22:
        if (r5 == true) goto L24;
        return;
    L24:
        if (this.A0D != 0) goto L28;
        this.A0C &= -17;
        return;
    L28:
        return;
    L16:
        if (this.A0D != 1) goto L22;
        int r6 = this.A0C | 16;
        String[] r7 = A0J;
        if (r7[5].charAt(21) != r7[1].charAt(21)) goto L20;
        A0J[2] = "drml3nLoX5pQWQBc32bzozsnTExNEnJK";
        this.A0C = r6;
        return;
    L20:
        throw new RuntimeException();
    L8:
        throw new RuntimeException();
    L9:
        r4 = r3 + 1;
        goto L5
    }

    public final boolean A0l() {
        if ((this.A0C & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean A0m() {
        if ((this.A0C & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0n() {
        if ((this.A0C & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0o() {
        if (this.A0F == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0p() {
        if ((this.A0C & 256) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0q() {
        if ((this.A0C & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0r() {
        if ((this.A0C & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0s() {
        if ((this.A0C & 128) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0t() {
        if ((this.A0C & 32) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0u() {
        if ((this.A0C & 16) == 0) goto L5;
    L8:
        return false;
    L5:
        if (AbstractC1882hb.A0G(this.A0H) == true) goto L8;
        return true;
    }

    public final boolean A0v(int r3) {
        if ((this.A0C & r3) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder(A0D(147, 11, 57) + Integer.toHexString(hashCode()) + A0D(46, 10, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) + this.A03 + A0D(0, 4, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE) + this.A05 + A0D(Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, 9, 16) + this.A01 + A0D(135, 8, 74) + this.A04);
        if (A0o() == false) goto L14;
        StringBuilder r4 = r3.append(A0D(64, 7, 24));
        if (this.A0G == false) goto L10;
        String[] r5 = A0J;
        if (r5[0].length() != r5[6].length()) goto L9;
        A0J[4] = "j0Vj1oVRIqCq1XZaWhj1lvw8KAw9tpFK";
        String r6 = A0D(TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 13, 46);
    L12:
        r4.append(r6);
        goto L14
    L9:
        throw new RuntimeException();
    L10:
        r6 = A0D(158, 15, 7);
    L14:
        if (A0m() == false) goto L17;
        r3.append(A0D(12, 8, 97));
    L17:
        if (A0l() == true) goto L20;
        r3.append(A0D(83, 8, 48));
    L20:
        if (A0r() == false) goto L27;
        if (A0J[4].charAt(7) != 'R') goto L24;
        A0J[3] = "foGMuj5MEatDallcaM1f2EXlxkDRS";
        r3.append(A0D(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 7, 35));
        goto L27
    L24:
        throw new RuntimeException();
    L27:
        if (A0n() == false) goto L30;
        r3.append(A0D(56, 8, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL));
    L30:
        if (A0s() == false) goto L33;
        r3.append(A0D(4, 8, 83));
    L33:
        if (A0p() == false) goto L36;
        r3.append(A0D(71, 12, 19));
    L36:
        if (A0u() == true) goto L39;
        StringBuilder sb = new StringBuilder().append(A0D(30, 16, 30)).append(this.A0D).append(A0D(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 1, 82));
        r3.append(sb.toString());
    L39:
        if (A0M() == false) goto L41;
        r3.append(A0D(91, 27, 110));
    L41:
        View r7 = this.A0H;
        String[] r8 = A0J;
        if (r8[0].length() == r8[6].length()) goto L48;
        A0J[3] = "v49slmZH3G5n79cGGvxOHO9vt1V64";
        if (r7.getParent() != null) goto L46;
    L45:
        r3.append(A0D(20, 10, 3));
    L46:
        r3.append(A0D(288, 1, 68));
        return r3.toString();
    L48:
        String[] r9 = A0J;
        r9[5] = "W0NVeHZD2y4aXmdfyR2eL940vqkefCMI";
        r9[1] = "YJ6uhs8dg1u1qe09RVpCk9ETEVw4FjVT";
        if (r7.getParent() != null) goto L46;
        goto L46
    }
}
