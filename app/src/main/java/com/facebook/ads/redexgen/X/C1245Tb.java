package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1245Tb implements InterfaceC1018Jt {
    public static String[] A0H;
    public static final InterfaceC1017Js<C1245Tb> A0I = null;
    public static final C1245Tb A0J = null;
    public static final String A0K = null;
    public static final String A0L = null;
    public static final String A0M = null;
    public static final String A0N = null;
    public static final String A0O = null;
    public static final String A0P = null;
    public static final String A0Q = null;
    public static final String A0R = null;
    public static final String A0S = null;
    public static final String A0T = null;
    public static final String A0U = null;
    public static final String A0V = null;
    public static final String A0W = null;
    public static final String A0X = null;
    public static final String A0Y = null;
    public static final String A0Z = null;
    public static final String A0a = null;
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final float A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final Bitmap A0C;
    public final Layout.Alignment A0D;
    public final Layout.Alignment A0E;
    public final CharSequence A0F;
    public final boolean A0G;

    public static /* synthetic */ C1245Tb A01(Bundle r3) {
        return A00(r3);
    }

    static {
        A0H = new String[]{CmcdData.OBJECT_TYPE_MANIFEST, "PsdtqhGxnJvSIucJo7DP2XF6m11pBbjs", "L", "hkoTC196WnjQeUpmHZOCfmFWdGcuHLfI", "X0kDAQszcbpjzKC3wgFNGcVpiVpcXBq0", "a2264KiS6iYUggqBrTLTn4MXgp3IPOF6", "0TJDKDj1msB", "HNYcYBCOm4"};
        A0J = new C1052Ld().A0G("").A0H();
        A0U = N1.A0h(0);
        A0V = N1.A0h(1);
        A0P = N1.A0h(2);
        A0K = N1.A0h(3);
        A0M = N1.A0h(4);
        A0O = N1.A0h(5);
        A0N = N1.A0h(6);
        A0Q = N1.A0h(7);
        A0R = N1.A0h(8);
        A0X = N1.A0h(9);
        A0W = N1.A0h(10);
        A0T = N1.A0h(11);
        A0L = N1.A0h(12);
        A0Z = N1.A0h(13);
        A0a = N1.A0h(14);
        A0Y = N1.A0h(15);
        A0S = N1.A0h(16);
        A0I = new C1246Tc();
    }

    public C1245Tb(CharSequence r3, Layout.Alignment r4, Layout.Alignment r5, Bitmap r6, float r7, int r8, int r9, float r10, int r11, int r12, float r13, float r14, float r15, boolean r16, int r17, int r18, float r19) {
        if (r3 != null) goto L13;
        AbstractC1062Ln.A01(r6);
    L6:
        if ((r3 instanceof Spanned) == false) goto L10;
        this.A0F = SpannedString.valueOf(r3);
    L8:
        this.A0E = r4;
        this.A0D = r5;
        this.A0C = r6;
        this.A01 = r7;
        this.A07 = r8;
        this.A06 = r9;
        this.A02 = r10;
        this.A08 = r11;
        this.A04 = r14;
        this.A00 = r15;
        this.A0G = r16;
        this.A0B = r17;
        this.A09 = r12;
        this.A05 = r13;
        this.A0A = r18;
        this.A03 = r19;
        return;
    L10:
        if (r3 == null) goto L12;
        this.A0F = r3.toString();
        goto L8
    L12:
        this.A0F = null;
        goto L8
    L13:
        if (r6 != null) goto L16;
        boolean r20 = true;
    L15:
        AbstractC1062Ln.A07(r20);
        goto L6
    L16:
        r20 = false;
        goto L15
    }

    public /* synthetic */ C1245Tb(CharSequence r3, Layout.Alignment r4, Layout.Alignment r5, Bitmap r6, float r7, int r8, int r9, float r10, int r11, int r12, float r13, float r14, float r15, boolean r16, int r17, int r18, float r19, C1050Lb r110) {
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    public static final C1245Tb A00(Bundle r5) {
        C1052Ld r3 = new C1052Ld();
        CharSequence r4 = r5.getCharSequence(A0U);
        if (r4 == null) goto L5;
        r3.A0G(r4);
    L5:
        String r6 = A0V;
        if (A0H[5].charAt(7) != 'S') goto L8;
        A0H[4] = "eCqcTZIltbezTeVPYANWghWmg4tkxUGn";
        Layout.Alignment r7 = (Layout.Alignment) r5.getSerializable(r6);
        if (r7 == null) goto L12;
        r3.A0F(r7);
    L12:
        Layout.Alignment r8 = (Layout.Alignment) r5.getSerializable(A0P);
        if (r8 == null) goto L15;
        r3.A0E(r8);
    L15:
        Parcelable r9 = r5.getParcelable(A0K);
        String[] r10 = A0H;
        String r11 = r10[2];
        String r12 = r10[0];
        if (r11.length() == r12.length()) goto L30;
        Bitmap bitmap = (Bitmap) r9;
        if (bitmap == null) goto L21;
    L19:
        r3.A0D(bitmap);
    L21:
        if (r5.containsKey(A0M) == false) goto L26;
        if (r5.containsKey(A0O) == false) goto L26;
        r3.A07(r5.getFloat(A0M), r5.getInt(A0O));
    L26:
        if (r5.containsKey(A0N) == false) goto L35;
        String r13 = A0N;
        String[] r14 = A0H;
        String r15 = r14[3];
        String r16 = r14[1];
        if (r15.charAt(22) != r16.charAt(22)) goto L8;
        String[] r17 = A0H;
        r17[3] = "zFTKXjcz9Y8qxZ0nmsQggOFyZ30mnqbs";
        r17[1] = "SCAoMY8ZKnpe4JEoHmMhoxFk6D54nbA3";
        r3.A09(r5.getInt(r13));
    L35:
        if (r5.containsKey(A0Q) == false) goto L38;
        r3.A04(r5.getFloat(A0Q));
    L38:
        if (r5.containsKey(A0R) == false) goto L43;
        String r18 = A0R;
        if (A0H[5].charAt(7) == 'S') goto L54;
        String[] r19 = A0H;
        r19[7] = "Aboohqu0pY";
        r19[6] = "BqXAEddDaux";
        r3.A0A(r5.getInt(r18));
        goto L43
    L54:
        String[] r20 = A0H;
        r20[2] = "7";
        r20[0] = CampaignEx.JSON_KEY_AD_Q;
        r3.A0A(r5.getInt(r18));
    L43:
        if (r5.containsKey(A0W) == false) goto L48;
        if (r5.containsKey(A0X) == false) goto L48;
        r3.A08(r5.getFloat(A0W), r5.getInt(A0X));
    L48:
        if (r5.containsKey(A0T) == false) goto L50;
        r3.A06(r5.getFloat(A0T));
    L50:
        String r21 = A0L;
        if (A0H[5].charAt(7) != 'S') goto L53;
        A0H[5] = "QwJd0BmS3bAz846Q0PWcpzIoYSSu4ncS";
        if (r5.containsKey(r21) == false) goto L59;
        r3.A03(r5.getFloat(A0L));
    L59:
        if (r5.containsKey(A0Z) == false) goto L62;
        r3.A0C(r5.getInt(A0Z));
    L62:
        if (r5.getBoolean(A0a, false) == true) goto L65;
        r3.A02();
    L65:
        if (r5.containsKey(A0Y) == false) goto L68;
        r3.A0B(r5.getInt(A0Y));
    L68:
        if (r5.containsKey(A0S) == false) goto L71;
        r3.A05(r5.getFloat(A0S));
    L71:
        return r3.A0H();
    L53:
        throw new RuntimeException();
    L30:
        String[] r22 = A0H;
        r22[2] = "C";
        r22[0] = "a";
        bitmap = (Bitmap) r9;
        if (bitmap == null) goto L21;
    L8:
        throw new RuntimeException();
    }

    public final C1052Ld A02() {
        return new C1052Ld(this, null);
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L5;
        return true;
    L5:
        String[] r3 = A0H;
        String r4 = r3[7];
        String r5 = r3[6];
        if (r4.length() == r5.length()) goto L64;
        String[] r7 = A0H;
        r7[7] = "KjM5L4cex8";
        r7[6] = "14SNgwBaCMY";
        if (r6 != null) goto L10;
    L11:
        return false;
    L10:
        if (getClass() != r6.getClass()) goto L11;
        C1245Tb r8 = (C1245Tb) r6;
        if (TextUtils.equals(this.A0F, r8.A0F) == true) goto L15;
    L55:
        return false;
    L15:
        if (this.A0E != r8.A0E) goto L55;
        if (this.A0D != r8.A0D) goto L55;
        if (this.A0C != null) goto L49;
        if (r8.A0C != null) goto L55;
    L22:
        float r9 = this.A01;
        String[] r10 = A0H;
        String r11 = r10[7];
        String r12 = r10[6];
        if (r11.length() == r12.length()) goto L54;
        String[] r13 = A0H;
        r13[7] = "Qe1GNlCupD";
        r13[6] = "iU4laVEh1GR";
        if (r9 != r8.A01) goto L55;
        if (this.A07 != r8.A07) goto L55;
        if (this.A06 != r8.A06) goto L55;
        if (this.A02 != r8.A02) goto L55;
        if (this.A08 != r8.A08) goto L55;
        if (this.A04 != r8.A04) goto L55;
        if (this.A00 != r8.A00) goto L55;
        if (this.A0G != r8.A0G) goto L55;
        if (this.A0B != r8.A0B) goto L55;
        if (this.A09 != r8.A09) goto L55;
        float r14 = this.A05;
        float r15 = r8.A05;
        if (A0H[4].charAt(9) != 'b') goto L47;
        String[] r16 = A0H;
        r16[3] = "BsAL9xSYd5Evy30hUWNvFdFFKh92WRMq";
        r16[1] = "KMRu2F3T1SDWeEugC3SNDoFFs1bhnWUi";
        if (r14 != r15) goto L55;
        if (this.A0A != r8.A0A) goto L55;
        if (this.A03 != r8.A03) goto L55;
        return true;
    L47:
        throw new RuntimeException();
    L54:
        throw new RuntimeException();
    L49:
        if (r8.A0C == null) goto L55;
        if (this.A0C.sameAs(r8.A0C) == false) goto L55;
    L64:
        throw new RuntimeException();
    }

    public final int hashCode() {
        return A5.A00(new Object[]{this.A0F, this.A0E, this.A0D, this.A0C, Float.valueOf(this.A01), Integer.valueOf(this.A07), Integer.valueOf(this.A06), Float.valueOf(this.A02), Integer.valueOf(this.A08), Float.valueOf(this.A04), Float.valueOf(this.A00), Boolean.valueOf(this.A0G), Integer.valueOf(this.A0B), Integer.valueOf(this.A09), Float.valueOf(this.A05), Integer.valueOf(this.A0A), Float.valueOf(this.A03)});
    }
}
