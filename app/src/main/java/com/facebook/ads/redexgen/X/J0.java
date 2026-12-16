package com.facebook.ads.redexgen.X;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.muxer.WebmConstants;
import com.google.android.gms.cast.MediaError;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class J0 {
    public static byte[] A0B;
    public static String[] A0C;
    public int A00;
    public ActivityOptions A01;
    public Bundle A02;
    public SparseArray<Bundle> A03;
    public ArrayList<Bundle> A04;
    public ArrayList<Bundle> A05;
    public ArrayList<Bundle> A06;
    public boolean A07;
    public boolean A08;
    public final Intent A09;
    public final IT A0A;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0B, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 13);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A0B = new byte[]{-82, -48, -48, -46, -35, -31, -102, -71, -50, -37, -44, -30, -50, -44, -46, -116, -79, -71, -92, -81, -84, -89, 99, -71, -92, -81, -72, -88, 99, -87, -78, -75, 99, -73, -85, -88, 99, -92, -90, -73, -84, -71, -84, -73, -68, -117, -88, -84, -86, -85, -73, -107, -88, -74, -84, -67, -88, -123, -88, -85, -92, -71, -84, -78, -75, 99, -92, -75, -86, -72, -80, -88, -79, -73, -52, -15, -7, -28, -17, -20, -25, -93, -7, -28, -17, -8, -24, -93, -23, -14, -11, -93, -9, -21, -24, -93, -20, -15, -20, -9, -20, -28, -17, -53, -24, -20, -22, -21, -9, -45, -5, -93, -28, -11, -22, -8, -16, -24, -15, -9, -69, -32, -24, -45, -34, -37, -42, -110, -24, -45, -34, -25, -41, -110, -40, -31, -28, -110, -26, -38, -41, -110, -37, -32, -37, -26, -37, -45, -34, -55, -37, -42, -26, -38, -62, -22, -110, -45, -28, -39, -25, -33, -41, -32, -26, -22, -9, -19, -5, -8, -14, -19, -73, -14, -9, -3, -18, -9, -3, -73, -22, -20, -3, -14, -8, -9, -73, -33, -46, -50, -32, -61, -48, -58, -44, -47, -53, -58, -112, -43, -41, -46, -46, -47, -44, -42, -112, -59, -41, -43, -42, -47, -49, -42, -61, -60, -43, -112, -57, -38, -42, -44, -61, -112, -89, -70, -74, -76, -93, -63, -89, -80, -93, -92, -82, -89, -63, -85, -80, -75, -74, -93, -80, -74, -63, -93, -78, -78, -75, -34, -21, -31, -17, -20, -26, -31, -85, -16, -14, -19, -19, -20, -17, -15, -85, -32, -14, -16, -15, -20, -22, -15, -34, -33, -16, -85, -30, -11, -15, -17, -34, -85, -54, -62, -53, -46, -36, -58, -47, -62, -54, -48, -113, -100, -110, -96, -99, -105, -110, 92, -95, -93, -98, -98, -99, -96, -94, 92, -111, -93, -95, -94, -99, -101, -94, -113, -112, -95, 92, -109, -90, -94, -96, -113, 92, -127, 115, -127, -127, 119, 125, 124, 113, 126, 116, -126, 127, 121, 116, 62, -125, -123, -128, -128, 127, -126, -124, 62, 115, -123, -125, -124, 127, 125, -124, 113, 114, -125, 62, 117, -120, -124, -126, 113, 62, 99, 85, 99, 99, 89, 95, 94, 111, 89, 84, -80, -67, -77, -63, -66, -72, -77, 125, -62, -60, -65, -65, -66, -63, -61, 125, -78, -60, -62, -61, -66, -68, -61, -80, -79, -62, 125, -76, -57, -61, -63, -80, 125, -93, -104, -93, -101, -108, -82, -91, -104, -94, -104, -111, -104, -101, -104, -93, -88, 120, -123, 123, -119, -122, -128, 123, 69, -118, -116, -121, -121, -122, -119, -117, 69, 122, -116, -118, -117, -122, -124, -117, 120, 121, -118, 69, 124, -113, -117, -119, 120, 69, 107, 102, 102, 99, 89, 88, 105, 118, 96, 107, 92, 100, 106, -105, -92, -102, -88, -91, -97, -102, -82, 100, -104, -88, -91, -83, -87, -101, -88, 100, -103, -85, -87, -86, -91, -93, -86, -105, -104, -87, 100, -101, -82, -86, -88, -105, 100, 119, 121, -118, 127, -116, 127, -118, -113, -107, 126, 123, 127, 125, 126, -118, -107, -120, 123, -119, 127, -112, 123, -107, 120, 123, 126, 119, -116, 127, -123, -120, -56, -43, -53, -39, -42, -48, -53, -33, -107, -55, -39, -42, -34, -38, -52, -39, -107, -54, -36, -38, -37, -42, -44, -37, -56, -55, -38, -107, -52, -33, -37, -39, -56, -107, -86, -74, -77, -74, -71, -58, -70, -86, -81, -84, -76, -84, -58, -73, -88, -71, -88, -76, -70, 125, -118, -128, -114, -117, -123, -128, -108, 74, 126, -114, -117, -109, -113, -127, -114, 74, 127, -111, -113, -112, -117, -119, -112, 125, 126, -113, 74, -127, -108, -112, -114, 125, 74, 95, 113, 111, 112, 107, 105, 123, 95, 107, 106, 112, 97, 106, 112, 123, 93, 95, 112, 101, 107, 106, 111, -55, -42, -52, -38, -41, -47, -52, -32, -106, -54, -38, -41, -33, -37, -51, -38, -106, -53, -35, -37, -36, -41, -43, -36, -55, -54, -37, -106, -51, -32, -36, -38, -55, -106, -79, -74, -79, -68, -79, -87, -76, -57, -87, -85, -68, -79, -66, -79, -68, -63, -57, -80, -83, -79, -81, -80, -68, -57, -72, -64, -62, -49, -59, -45, -48, -54, -59, -39, -113, -61, -45, -48, -40, -44, -58, -45, -113, -60, -42, -44, -43, -48, -50, -43, -62, -61, -44, -113, -58, -39, -43, -45, -62, -113, -86, -81, -86, -75, -86, -94, -83, -64, -94, -92, -75, -86, -73, -86, -75, -70, -64, -72, -86, -91, -75, -87, -64, -79, -71, 124, -119, 127, -115, -118, -124, 127, -109, 73, 125, -115, -118, -110, -114, -128, -115, 73, 126, -112, -114, -113, -118, -120, -113, 124, 125, -114, 73, -128, -109, -113, -115, 124, 73, 110, 99, 92, 109, 96, 122, 110, 111, 92, 111, 96, -25, -13, -15, -78, -27, -14, -24, -10, -13, -19, -24, -78, -26, -10, -13, -5, -9, -23, -10, -78, -20, -23, -27, -24, -23, -10, -9};
    }

    static {
        A0C = new String[]{"2a6ba3guspzsznVdC0TP9CS9bHV5fKvw", "", "8rViwyKkHBncHMUMY", "Gda7KLLrRRE9ceKgYJTvia8WloJ51HdT", "M0NWTVM9q1v6qfv3DKjcP78ykP8c5Vb7", "ffYoLWnXX17PhXG7plBp1GbOkrFG6ZLx", "vL03KCqOs4Luzfj0Bj6MDX3ZjFTul0VJ", "YZoOs5jnNCYPvkQ6bUKk5VJVrU4MT11"};
        A05();
    }

    public J0() {
        this.A09 = new Intent(A01(WebmConstants.MkvEbmlElement.BLOCK_ADDITIONAL, 26, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE));
        this.A0A = new IT();
        this.A00 = 0;
        this.A07 = true;
    }

    public J0(JQ r4) {
        this.A09 = new Intent(A01(WebmConstants.MkvEbmlElement.BLOCK_ADDITIONAL, 26, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE));
        this.A0A = new IT();
        this.A00 = 0;
        this.A07 = true;
        if (r4 == null) goto L6;
        A00(r4);
        return;
    }

    private final J0 A00(JQ r3) {
        this.A09.setPackage(r3.A01().getPackageName());
        A06(r3.A02(), r3.A00());
        return this;
    }

    private void A02() {
        if (this.A01 != null) goto L5;
        this.A01 = Iw.A00();
    L5:
        boolean r3 = J6.A02(this.A09);
        C1000Iz.A00(this.A01, r3);
    }

    private void A03() {
        String r6 = C0998Ix.A00();
        if (TextUtils.isEmpty(r6) == true) goto L16;
        Intent r3 = this.A09;
        String r5 = A01(808, 27, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE);
        if (r3.hasExtra(r5) == false) goto L13;
        Bundle r4 = this.A09.getBundleExtra(r5);
    L7:
        String r7 = A01(0, 15, 96);
        if (r4.containsKey(r7) == true) goto L17;
        r4.putString(r7, r6);
        Intent r8 = this.A09;
        String[] r9 = A0C;
        String r10 = r9[3];
        String r11 = r9[5];
        if (r10.charAt(25) == r11.charAt(25)) goto L15;
        String[] r12 = A0C;
        r12[0] = "q03gYeNQUAg2DgsUhcvPcylCLTvRq0q2";
        r12[6] = "9i5QoBIBk0lES1dgsyURDRpATbjoH3dg";
        r8.putExtra(r5, r4);
        return;
    L15:
        throw new RuntimeException();
    L17:
        return;
    L13:
        r4 = new Bundle();
        goto L7
    }

    private void A04() {
        if (this.A01 != null) goto L5;
        this.A01 = Iw.A00();
    L5:
        C0999Iy.A00(this.A01, this.A08);
    }

    private void A06(IBinder r6, PendingIntent r7) {
        Bundle r3 = new Bundle();
        r3.putBinder(A01(292, 40, 33), r6);
        if (r7 == null) goto L7;
        String[] r4 = A0C;
        String r5 = r4[1];
        String r8 = r4[2];
        if (r5.length() == r8.length()) goto L10;
        String[] r9 = A0C;
        r9[0] = "raydqOYPHuNvs0RQ7NQKn2IHhBtZjjVP";
        r9[6] = "XKwfhrVbuKgB0azKhyaXANsETbOgl24K";
        r3.putParcelable(A01(MediaError.DetailedErrorCode.SMOOTH_NO_MEDIA_DATA, 43, 3), r7);
        goto L7
    L10:
        throw new RuntimeException();
    L7:
        this.A09.putExtras(r3);
    }

    public final J0 A07(int r6) {
        if (r6 <= 0) goto L10;
        Intent r3 = this.A09;
        String[] r4 = A0C;
        String r5 = r4[1];
        String r7 = r4[2];
        if (r5.length() == r7.length()) goto L8;
        String[] r8 = A0C;
        r8[3] = "R68CsIJClIVrrODf5MzHw4iqhUKdUi1i";
        r8[5] = "1qHZzufDvfkUdCrfiZiGKCJz0tt87kuO";
        r3.putExtra(A01(TypedValues.TransitionType.TYPE_AUTO_TRANSITION, 59, 84), r6);
        return this;
    L8:
        throw new RuntimeException();
    L10:
        throw new IllegalArgumentException(A01(AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 45, 101));
    }

    public final J0 A08(int r5, int r6) {
        if (r5 <= 0) goto L11;
        if (r6 < 0) goto L9;
        if (r6 > 2) goto L9;
        this.A09.putExtra(A01(644, 60, 91), r5);
        this.A09.putExtra(A01(470, 65, 41), r6);
        return this;
    L9:
        throw new IllegalArgumentException(A01(15, 59, 54));
    L11:
        throw new IllegalArgumentException(A01(74, 46, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE));
    }

    public final J0 A09(boolean r5) {
        this.A09.putExtra(A01(375, 49, 66), r5 ? 1 : 0);
        return this;
    }

    public final J6 A0A() {
        if (this.A09.hasExtra(A01(292, 40, 33)) == true) goto L10;
        if (A0C[4].charAt(21) != '7') goto L7;
        String[] r3 = A0C;
        r3[0] = "APkkJ8YAswrAMSw4WhEFQGov7iI1DF3K";
        r3[6] = "t3YOCrf65G17NT13UlXej7nrbJScgQnW";
        A06(null, null);
    L7:
        throw new RuntimeException();
    L10:
        if (this.A06 == null) goto L13;
        this.A09.putParcelableArrayListExtra(A01(249, 43, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE), this.A06);
    L13:
        if (this.A04 == null) goto L15;
        this.A09.putParcelableArrayListExtra(A01(424, 46, 10), this.A04);
    L15:
        this.A09.putExtra(A01(191, 58, 85), this.A07);
        this.A09.putExtras(this.A0A.A00().A02());
        if (this.A02 == null) goto L19;
        this.A09.putExtras(this.A02);
    L19:
        if (this.A03 == null) goto L21;
        Bundle r4 = new Bundle();
        r4.putSparseParcelableArray(A01(535, 53, 90), this.A03);
        this.A09.putExtras(r4);
    L21:
        this.A09.putExtra(A01(763, 45, 14), this.A00);
        if (this.A05 == null) goto L29;
        if (this.A05.isEmpty() == true) goto L29;
        Intent r6 = this.A09;
        if (A0C[7].length() == 23) goto L7;
        A0C[7] = "7yFXsOtip8nhaxSsHmZFHtP1Yo";
        r6.putParcelableArrayListExtra(A01(588, 56, 15), this.A05);
    L29:
        if (Build.VERSION.SDK_INT < 24) goto L31;
        A03();
    L31:
        Bundle r5 = null;
        if (Build.VERSION.SDK_INT < 34) goto L35;
        A04();
    L35:
        if (Build.VERSION.SDK_INT < 36) goto L38;
        A02();
    L38:
        if (this.A01 == null) goto L41;
        r5 = this.A01.toBundle();
    L41:
        return new J6(this.A09, r5);
    }
}
