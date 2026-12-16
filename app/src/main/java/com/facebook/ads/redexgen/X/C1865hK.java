package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1865hK {
    public static byte[] A00;
    public static String[] A01;

    public /* synthetic */ C1865hK(AbstractC05801h r3) {
        this();
    }

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) - 56);
        String[] r9 = A01;
        if (r9[2].charAt(26) == r9[1].charAt(26)) goto L9;
        A01[4] = "FdbAaPLsWVXYjO1j90H3A2WaCQ7WrIen";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A05() {
        A00 = new byte[]{-55, -43, -44, -38, -53, -44, -38, -59, -53, -44, -55, -43, -54, -49, -44, -51};
    }

    static {
        A01 = new String[]{"rf6ngwKh6Z65cM5w2LO1dP8kbWabbmbt", "RCOuNPLdAU1uOvUxfzb8m1arC1B3VaYg", "uVAJujTPk18dS2MgWbbVFWsUDBivspM4", "3J9h1AP2mvxiikBnEMk", "UvtzSP75LkkhxyMrdmibMHe3gBAsOLna", "lWVDlLnUv1rJvKVC2cP3cEG3QwZFPzgL", "0YH65Zd4wQwql9vApJjESbBhLQ1uzNM9", "pxMoskK4qOXBm8RsX3"};
        A05();
    }

    public C1865hK() {
    }

    private final String A01(Uri r4) {
        return r4.getQueryParameter(A00(0, 16, 46));
    }

    private final String A02(Uri r3) {
        return MimeTypeMap.getFileExtensionFromUrl(r3.toString());
    }

    public static final /* synthetic */ String A03(C1865hK r3, Uri r4) {
        return r3.A01(r4);
    }

    public static final /* synthetic */ String A04(C1865hK r3, Uri r4) {
        return r3.A02(r4);
    }
}
