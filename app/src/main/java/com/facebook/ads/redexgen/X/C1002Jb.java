package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.ads.AdSettings;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1002Jb implements InterfaceC2153m5 {
    public static byte[] A03;
    public static String[] A04;
    public final Bundle A00;
    public final String A01;
    public final String A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 3);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        byte[] r3 = {112, 125, 125, 122, -115, 115, -122, 126, 122, 119, 113, 119, -126, -115, -126, 115, -127, -126, -115, 123, 125, 114, 115, -115, 121, 115, -121, 88, 101, 101, 98, 117, 95, 105, 117, 107, 100, 95, 106, 111, 113, 126, 126, 123, -114, 124, 120, -121, 116, 115, -114, 112, -124, 115, 120, 116, 125, 114, 116, -114, 122, 116, -120, -101, -104, -85, -104, -74, -89, -87, -90, -102, -100, -86, -86, -96, -91, -98, -74, -90, -89, -85, -96, -90, -91, -86, -74, -102, -90, -84, -91, -85, -87, -80, -74, -94, -100, -80, 74, 71, 90, 71, 101, 86, 88, 85, 73, 75, 89, 89, 79, 84, 77, 101, 85, 86, 90, 79, 85, 84, 89, 101, 81, 75, 95, -126, 127, -110, 127, -99, -114, -112, -115, -127, -125, -111, -111, -121, -116, -123, -99, -115, -114, -110, -121, -115, -116, -111, -99, -111, -110, 127, -110, -125, -99, -119, -125, -105, -47, -46, -48, -35, -65, -62, -35, -46, -61, -47, -46, -35, -46, -41, -50, -61, -35, -55, -61, -41, -95, -94, -96, -83, -101, -109, -110, -105, -113, -94, -105, -99, -100, -83, -95, -109, -96, -92, -105, -111, -109, -83, -103, -109, -89};
        if (A04[7].length() != 6) goto L5;
        A04[4] = "0dqJ";
        A03 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A04 = new String[]{"4N8cmsj9EpnkUl6", "5tC9qbfxhkURykO", "7Ii9dZjOw8fqZt8JqFJn6POj1Sxnt", "zMWlB1xQ8DN59FuCS2f9BQ4ro9lkAFBp", "yrh", "h0PeY1Uyun6wVHVATHObfU3jtt7wCFOH", "mv5BCa1PFGvzWeML14qDpWXs1XRIKMch", "rICUpP"};
        A01();
    }

    public C1002Jb(String r3, String r4, Bundle r5) {
        this.A01 = r3;
        this.A02 = r4;
        this.A00 = r5;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final String A7j() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final String A7y() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final C2111lO A8N(C2097lA r8) {
        String[] r6 = this.A00.getStringArray(A00(98, 27, 3));
        Integer r4 = Integer.valueOf(this.A00.getInt(A00(63, 35, 84), -1));
        if (r4.intValue() != (-1)) goto L5;
        r4 = null;
    L5:
        Integer country = Integer.valueOf(this.A00.getInt(A00(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 33, 59), -1));
        if (country.intValue() != (-1)) goto L9;
        country = null;
    L9:
        return new C2111lO(r6, r4, country);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final String A99() {
        return this.A00.getString(A00(178, 25, 75));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final String A9t() {
        String r6 = this.A00.getString(A00(158, 20, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));
        String adTestTypeStr = AdSettings.TestAdType.DEFAULT.getAdTypeString();
        if (adTestTypeStr.equals(r6) == false) goto L5;
        return null;
    L5:
        AdSettings.TestAdType[] r4 = AdSettings.TestAdType.values();
        int r3 = r4.length;
        int r5 = 0;
    L6:
        if (r5 >= r3) goto L16;
        AdSettings.TestAdType r7 = r4[r5];
        String adTestTypeStr2 = r7.getAdTypeString();
        if (adTestTypeStr2.equals(r6) == true) goto L9;
        r5 = r5 + 1;
        goto L6
    L9:
        String r8 = r7.getAdTypeString();
        String adTestTypeStr3 = A04[4];
        if (adTestTypeStr3.length() == 20) goto L15;
        A04[2] = "FKrwRA6JBECpV1xBEOFunH5DhTS9V";
        return r8;
    L15:
        throw new RuntimeException();
    L16:
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final boolean ABI() {
        return this.A00.getBoolean(A00(40, 23, 44));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final boolean ABO() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final Boolean ABS() {
        Set<String> r3 = this.A00.keySet();
        String r4 = A00(27, 13, 19);
        if (r3.contains(r4) == true) goto L5;
        return null;
    L5:
        return Boolean.valueOf(this.A00.getBoolean(r4));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2153m5
    public final boolean isTestMode(Context r5) {
        if (this.A00.getBoolean(A00(0, 27, 43)) == false) goto L5;
    L6:
        return true;
    L5:
        if (AdSettings.isTestMode(r5) == true) goto L6;
        return false;
    }
}
