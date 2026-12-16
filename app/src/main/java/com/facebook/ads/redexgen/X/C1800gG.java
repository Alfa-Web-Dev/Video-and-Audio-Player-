package com.facebook.ads.redexgen.X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Message;
import androidx.media3.muxer.WebmConstants;
import com.facebook.ads.internal.util.common.FbValidationUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1800gG {
    public static byte[] A00;
    public static String[] A01;
    public static final String A02 = null;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 18);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A00 = new byte[]{102, -125, -125, -125, 115, 115, 115, 115, 115, 115, 115, 115, 115, -91, -91, -91, -91, -91, -91, -91, -91, -75, -75, -75, -104, -70, -31, -26, -36, -31, -26, -33, -104, -20, -25, -104, -21, -35, -22, -18, -31, -37, -35, -104, -21, -19, -37, -37, -35, -21, -21, -104, -75, -104, -104, 118, -119, -126, 120, -128, 121, -109, 121, -116, -120, -122, 117, -121, -109, 127, 121, -115, 116, 117, 115, -128, 116, 102, 115, 119, 106, 100, 102, -128, 102, 121, 117, 115, 98, 116, -105, -104, -106, -93, -105, -119, -106, -102, -115, -121, -119, -93, -105, -120, -113, -93, -102, -119, -106, -105, -115, -109, -110, 122, -122, -124, 69, 125, 120, 122, 124, 121, -122, -122, -126, 69, 120, 123, -118, 69, -128, -123, -117, 124, -119, -123, 120, -125, 69, -128, -121, 122, 69, 88, -116, 123, -128, 124, -123, 122, 124, 101, 124, -117, -114, -122, -119, -126, 105, 124, -124, -122, -117, 124, 106, 124, -119, -115, -128, 122, 124, -56, -44, -46, -109, -53, -58, -56, -54, -57, -44, -44, -48, -109, -48, -58, -39, -58, -45, -58};
    }

    static {
        A01 = new String[]{"zsdAZh7iePrJV9xbPQOozgkwwcFaPnsd", "spwQNxGZecpZYnzhTOenf8qSCYVERjHa", "vRaPAS5ITjByKupsQp", "YH9oby8h5cjOXQgJZVFXdnGffnMmkFV", "Q3tNAMONEcy8t0lFeY94KcrOxIBYnGFQ", "0wdxeE89ToAVBIwU0wnnWcKH8K5SgcRK", "Enk3e4aOdQUnECCa6gTtS9QadDpJPD1Y", "9wYGdkn9LL853VhpD7bhQhTyw1nqw"};
        A03();
        A02 = C1800gG.class.getSimpleName();
    }

    public C1800gG() {
    }

    public static int A00(Context r3, String r4) {
        if (A02(WebmConstants.MkvEbmlElement.PREV_SIZE, 19, 83).equals(r4) == true) goto L5;
        return 1;
    L5:
        PackageManager r5 = r3.getPackageManager();
        if (r5 != null) goto L15;
        return 1;
    L15:
        if (FbValidationUtils.isFbSigningCertificateValid(FbValidationUtils.getSigningCertificate(r5.getPackageInfo(r4, 64))) == false) goto L17;
        return 0;
    L17:
        return 1;
    L13:
        return 2;
    }

    public static C1798gE A01(C0951Hb r7, boolean r8, ServiceConnection r9) {
        boolean r3 = true;
        int r4 = 1;
        r3 = true;
        int r5 = 0;
        if (r7.A05().AB6() == false) goto L9;
        if (r8 == true) goto L12;
        boolean r6 = C2205mv.A1d(r7);
        String[] r10 = A01;
        if (r10[4].charAt(9) != r10[1].charAt(9)) goto L8;
        String[] r11 = A01;
        r11[0] = "5OK6o4O4MTv3VkFwkxYGLGF9NR06v1v9";
        r11[6] = "jjIgSfcMXOeUI3MeAziVTFLVCBhUnO3r";
        if (r6 == false) goto L9;
    L8:
        throw new RuntimeException();
    L12:
        boolean r12 = true;
    L13:
        if (r12 == false) goto L21;
        int r13 = 0;
    L16:
        if (r13 == 0) goto L22;
        if (r13 != 2) goto L20;
        r4 = 3;
    L20:
        return new C1798gE(r4, false);
    L22:
        Intent r14 = new Intent();
        if (r8 == false) goto L25;
    L28:
        Intent r15 = r14.setComponent(new ComponentName(AbstractC2208my.A07(r3), A02(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, 58, 5)));
        int r16 = 1;
        boolean r17 = AbstractC2208my.A0O(r7);
        if (r17 == false) goto L31;
        r16 = 1 | 64;
    L31:
        boolean r18 = r7.bindService(r15, r9, r16);
        if (r7.A05().AB6() == false) goto L34;
        String r19 = A02(13, 42, 102) + r18 + A02(0, 13, 52);
    L34:
        if (r18 == true) goto L36;
        r5 = 2;
    L36:
        return new C1798gE(r5, r17);
    L25:
        if (r7.A05().AB6() == true) goto L27;
    L38:
        r3 = false;
        goto L28
    L27:
        if (C2205mv.A1d(r7) == false) goto L38;
    L21:
        r13 = A00(r7, AbstractC2208my.A07(r8));
    L9:
        r12 = false;
        goto L13
    }

    public static void A04(C0951Hb r5, Message r6) {
        Bundle r4 = r6.getData().getBundle(A02(55, 17, 34));
        if (r4 == null) goto L6;
        AbstractC2155m7.A06(r5, r4.getString(A02(90, 23, 50)), r4.getString(A02(72, 18, 15)));
        return;
    }
}
