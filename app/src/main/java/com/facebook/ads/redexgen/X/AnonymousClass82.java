package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.82, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class AnonymousClass82 extends AbstractC1085Ml<EnumC1653dr> {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A01;
        if (r9[1].length() != r9[3].length()) goto L6;
        A01[5] = "VLAsB6FpgF6HHUeMgZV0uCFNDiYuOANh";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 46);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{19, 26, 17, 17};
    }

    static {
        A01 = new String[]{"nfOmdPRKy6dJXhDeozy3bec4eprLIoSQ", "SpNSu", "KnwtHm0RppTzgOMyhwsp1PpmZykcOlps", "rm2Q4", "VxhbZsLUCIIY3eK9iwu", "VDpaDUxovSHskE3K7Rzj9CiAPD6OjiUH", "VHZOT7bXdVoDaPP", "SrW2lLCi4fFkH4TY8LZz6iOiSZQwKo1F"};
        A01();
    }

    public AnonymousClass82(String r3) {
        super(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1085Ml
    public final /* bridge */ /* synthetic */ C1648dl A04(EnumC1653dr r3) {
        return A05(r3);
    }

    public final C1648dl A05(EnumC1653dr r5) {
        if (r5 == null) goto L4;
        String r3 = r5.A03();
    L7:
        return new C1648dl(this, r3);
    L4:
        if (A01[0].charAt(24) == 'c') goto L10;
        A01[2] = "FtIMifYPiEAUkOQozBm9Vw11LGuuRK56";
        r3 = A00(0, 4, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE);
        goto L7
    L10:
        throw new RuntimeException();
    }
}
