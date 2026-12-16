package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import android.util.Pair;
import androidx.media3.extractor.OpusUtil;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class QG {
    public static byte[] A02;
    public static String[] A03;
    public static final QG A04 = null;
    public static final QG A05 = null;

    @MetaExoPlayerCustomization
    public static final AbstractC1301Vi<Integer, Integer> A06 = null;
    public final int A00;
    public final int[] A01;

    public static String A05(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 23);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A02 = new byte[]{101, 105, 58, 60, 57, 57, 38, 59, 61, 44, 45, 12, 39, 42, 38, 45, 32, 39, 46, 58, 116, 66, 110, 98, 121, 108, 109, 49, 5, 20, 25, 31, 51, 17, 0, 17, 18, 25, 28, 25, 4, 25, 21, 3, 43, 29, 17, 8, 51, 24, 17, 30, 30, 21, 28, 51, 31, 5, 30, 4, 77, 28, 45, 37, 43, 41, 45, 58, 8, 7, 13, 27, 6, 0, 13, 71, 4, 12, 13, 0, 8, 71, 8, 10, 29, 0, 6, 7, 71, 33, 45, 36, 32, 54, 40, 60, 45, 32, 38, 54, 57, 37, 60, 46, 49, 62, 52, 34, 63, 57, 52, 126, 61, 53, 52, 57, 49, 126, 53, 40, 36, 34, 49, 126, 17, 5, 20, 25, 31, 15, 0, 28, 5, 23, 15, 3, 4, 17, 4, 21, 60, 51, 57, 47, 50, 52, 57, 115, 48, 56, 57, 52, 60, 115, 56, 37, 41, 47, 60, 115, 24, 19, 30, 18, 25, 20, 19, 26, 14, 103, 104, 98, 116, 105, 111, 98, 40, 107, 99, 98, 111, 103, 40, 99, 126, 114, 116, 103, 40, 75, 71, 94, 89, 69, 78, 71, 72, 72, 67, 74, 89, 69, 73, 83, 72, 82, 66, 95, 83, 66, 85, 73, 70, 75, 120, 84, 82, 85, 85, 72, 82, 73, 67, 120, 84, 72, 82, 73, 67, 120, 66, 73, 70, 69, 75, 66, 67, 13, 30, 12, 30};
    }

    static {
        A03 = new String[]{"Jjjr15BdmU1e1w5XBAxt2PqiJzdOv9H6", "k5EK5bSpx4qNpEuGVXJnW5pYWqYUNfvd", "AuFAuVqlCp0La4ZX5vRqqcxSvweqnfrd", "rgtUQqvj1CQPkdNiIbMq9Uo2BIKwxK6f", "3bXj4pAfTFAaMN", "bLL1Nxt1kQUgiKBEh7uhxeED33aOUrvl", "nlm3QVdrlvA3GNEtxoNDxXWnARVyweou", "WvjZNIDYapQpgxo06ZNUbI8M0TgCs59c"};
        A06();
        A04 = new QG(new int[]{2}, 8);
        A05 = new QG(new int[]{2, 5, 6}, 8);
        A06 = new C1302Vj().A05(5, 6).A05(17, 6).A05(7, 6).A05(18, 6).A05(6, 8).A05(8, 8).A05(14, 8).A07();
    }

    public QG(int[] r3, int r4) {
        if (r3 == null) goto L7;
        this.A01 = Arrays.copyOf(r3, r3.length);
        Arrays.sort(this.A01);
    L5:
        this.A00 = r4;
        return;
    L7:
        this.A01 = new int[0];
        goto L5
    }

    public static int A00(int r4) {
        if (N1.A02 > 28) goto L8;
        if (r4 != 7) goto L17;
        r4 = 8;
        goto L8
    L17:
        if (r4 != 3) goto L19;
    L24:
        r4 = 6;
        goto L8
    L19:
        if (A03[4].length() == 8) goto L26;
        String[] r3 = A03;
        r3[7] = "KiNINnFwTf81PmXbmHW08nBZpQERddvf";
        r3[5] = "Y2CaNqhQ16llXRLdzrOdvyOrTRSc2v87";
        if (r4 == 4) goto L24;
        if (r4 != 5) goto L8;
    L26:
        throw new RuntimeException();
    L8:
        if (N1.A02 > 26) goto L15;
        if (A05(237, 4, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE).equals(N1.A03) == false) goto L15;
        if (r4 != 1) goto L15;
        r4 = 2;
    L15:
        return N1.A01(r4);
    }

    public static int A01(int r3, int r4) {
        if (N1.A02 < 29) goto L7;
        return QF.A00(r3, r4);
    L7:
        return ((Integer) AbstractC1062Ln.A01(A06.getOrDefault(Integer.valueOf(r3), 0))).intValue();
    }

    public static QG A02(Context r3) {
        Intent intent = r3.registerReceiver(null, new IntentFilter(A05(68, 36, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE)));
        return A03(r3, intent);
    }

    public static QG A03(Context r5, Intent r6) {
        if (A07() == false) goto L9;
        if (Settings.Global.getInt(r5.getContentResolver(), A05(206, 31, 48), 0) != 1) goto L9;
        return A05;
    L9:
        if (N1.A02 >= 29) goto L11;
    L16:
        if (r6 == null) goto L20;
        if (r6.getIntExtra(A05(104, 36, 71), 0) == 0) goto L20;
        return new QG(r6.getIntArrayExtra(A05(140, 29, 74)), r6.getIntExtra(A05(169, 37, 17), 8));
    L20:
        return A04;
    L11:
        if (N1.A18(r5) == true) goto L15;
        if (N1.A17(r5) == false) goto L16;
    L15:
        return new QG(QF.A01(), 8);
    }

    public static /* synthetic */ AbstractC1301Vi A04() {
        return A06;
    }

    public static boolean A07() {
        if (N1.A02 < 17) goto L10;
        String r3 = N1.A05;
        if (A05(21, 6, 20).equals(r3) == false) goto L7;
    L8:
        return true;
    L7:
        if (A05(61, 6, 83).equals(N1.A05) == true) goto L8;
    L10:
        return false;
    }

    public final int A08() {
        return this.A00;
    }

    public final Pair<Integer, Integer> A09(C1278Uk r8) {
        int channelConfig = L8.A03((String) AbstractC1062Ln.A01(r8.A0W), r8.A0R);
        if (A06.containsKey(Integer.valueOf(channelConfig)) == true) goto L6;
        return null;
    L6:
        if (channelConfig != 18) goto L14;
        if (A0A(18) == true) goto L14;
        channelConfig = 6;
    L11:
        if (A0A(channelConfig) == true) goto L18;
        return null;
    L18:
        int encoding = r8.A06;
        if (encoding == (-1)) goto L21;
        if (channelConfig == 18) goto L21;
        int channelCount = r8.A06;
        int encoding2 = this.A00;
        if (channelCount <= encoding2) goto L32;
        return null;
    L32:
        int encoding3 = A00(channelCount);
        if (encoding3 != 0) goto L37;
        return null;
    L37:
        return Pair.create(Integer.valueOf(channelConfig), Integer.valueOf(encoding3));
    L21:
        int r4 = r8.A0G;
        if (A03[0].charAt(21) != 'P') goto L24;
        String[] r3 = A03;
        r3[1] = "im8Toc9sdlxeSIkTkbHKRL54ibzm5AKd";
        r3[2] = "E1ySJvazDXa0jNiMn3kQwKbv3M4CcROd";
        if (r4 == (-1)) goto L35;
        int encoding4 = r8.A0G;
    L31:
        channelCount = A01(channelConfig, encoding4);
        goto L32
    L35:
        encoding4 = OpusUtil.SAMPLE_RATE;
        goto L31
    L24:
        throw new RuntimeException();
    L14:
        if (channelConfig != 8) goto L11;
        if (A0A(8) == true) goto L11;
        channelConfig = 7;
        goto L11
    }

    public final boolean A0A(int r3) {
        if (Arrays.binarySearch(this.A01, r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0B(C1278Uk r3) {
        if (A09(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof QG) == true) goto L8;
        return false;
    L8:
        QG r7 = (QG) r6;
        if (Arrays.equals(this.A01, r7.A01) == false) goto L15;
        int r3 = this.A00;
        if (A03[4].length() == 8) goto L17;
        String[] r4 = A03;
        r4[6] = "mNlTbAuwojXnkISqIBnkNSSSmOFdaBFK";
        r4[3] = "6PhpWRJp8Yp2AjRuVgCmopriU4FRmjKX";
        if (r3 != r7.A00) goto L15;
        return true;
    L17:
        throw new RuntimeException();
    L15:
        return false;
    }

    public final int hashCode() {
        return this.A00 + (Arrays.hashCode(this.A01) * 31);
    }

    public final String toString() {
        return A05(27, 34, 103) + this.A00 + A05(0, 21, 94) + Arrays.toString(this.A01) + A05(67, 1, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
    }
}
