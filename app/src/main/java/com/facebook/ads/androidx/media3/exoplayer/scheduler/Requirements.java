package com.facebook.ads.androidx.media3.exoplayer.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import com.facebook.ads.redexgen.X.AbstractC1062Ln;
import com.facebook.ads.redexgen.X.N1;
import com.facebook.ads.redexgen.X.UA;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Requirements implements Parcelable {
    public static byte[] A01;
    public static String[] A02;
    public static final Parcelable.Creator<Requirements> CREATOR = null;
    public final int A00;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 61);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{-18, -5, -15, -1, -4, -10, -15, -69, -10, -5, 1, -14, -5, 1, -69, -18, -16, 1, -10, -4, -5, -69, -49, -50, -31, -31, -46, -33, -26, -20, -48, -43, -50, -37, -44, -46, -47, -66, -53, -63, -49, -52, -58, -63, -117, -58, -53, -47, -62, -53, -47, -117, -66, -64, -47, -58, -52, -53, -117, -95, -94, -77, -90, -96, -94, -68, -80, -79, -84, -81, -98, -92, -94, -68, -87, -84, -76, -85, -73, -74, -74, -83, -85, -68, -79, -66, -79, -68, -63, 44, 43, 51, 33, 46, -75, -74, -93, -74, -73, -75};
    }

    static {
        A02 = new String[]{"4gV7vCuh0zaFd2OwwXNJgaJNWio9KHfF", "2IAIJ97slDcdy", "4S4Mj7ExqoeJ0svhvCjGYeTZB1oXboIh", "oAxvcP3BzuKZMt7ZUsd69VRWGmZ8rrTZ", "AXi9CQkInCM7Y", "bpU8vbK8oI9iAz5Hi0ieqPMoLZxqNYhL", "XXZyLuBM4fP4RC1ZmaferKg0OTWQVKRs", "PByK9OZSC5cqLtWxNEi9UgA7dqMbrIft"};
        A02();
        CREATOR = new UA();
    }

    public Requirements(int r3) {
        if ((r3 & 2) == 0) goto L5;
        r3 = r3 | 1;
    L5:
        this.A00 = r3;
    }

    private int A00(Context r5) {
        if (A0A() == true) goto L5;
        return 0;
    L5:
        ConnectivityManager r3 = (ConnectivityManager) AbstractC1062Ln.A01(r5.getSystemService(A01(77, 12, 11)));
        NetworkInfo r4 = r3.getActiveNetworkInfo();
        if (r4 == null) goto L12;
        if (r4.isConnected() == false) goto L12;
        if (A06(r3) == false) goto L12;
        if (A0C() == true) goto L16;
    L19:
        return 0;
    L16:
        if (r3.isActiveNetworkMetered() == false) goto L19;
        return 2;
    L12:
        return this.A00 & 3;
    }

    private boolean A03(Context r6) {
        Intent r4 = r6.registerReceiver(null, new IntentFilter(A01(0, 37, 80)));
        if (r4 != null) goto L5;
        return false;
    L5:
        int r3 = r4.getIntExtra(A01(94, 6, 5), -1);
        if (r3 != 2) goto L8;
    L9:
        return true;
    L8:
        if (r3 == 5) goto L9;
        return false;
    }

    private boolean A04(Context r4) {
        PowerManager r3 = (PowerManager) AbstractC1062Ln.A01(r4.getSystemService(A01(89, 5, 127)));
        if (N1.A02 < 23) goto L7;
        return r3.isDeviceIdleMode();
    L7:
        if (N1.A02 < 20) goto L12;
        if (r3.isInteractive() == true) goto L14;
    L10:
        return true;
    L14:
        return false;
    L12:
        if (r3.isScreenOn() == true) goto L14;
        goto L14
    }

    private boolean A05(Context r4) {
        if (r4.registerReceiver(null, new IntentFilter(A01(37, 40, 32))) != null) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A06(ConnectivityManager r3) {
        if (N1.A02 >= 24) goto L5;
        return true;
    L5:
        Network r4 = r3.getActiveNetwork();
        if (r4 != null) goto L16;
        return false;
    L16:
        NetworkCapabilities r5 = r3.getNetworkCapabilities(r4);     // Catch: SecurityException -> L15
        if (r5 == null) goto L13;
        if (r5.hasCapability(16) == false) goto L13;
        return true;
    L13:
        return false;
    L15:
        return true;
    }

    public final int A07(Context r6) {
        int r4 = A00(r6);
        if (A08() == false) goto L10;
        boolean r3 = A03(r6);
        if (A02[7].charAt(17) == 'x') goto L21;
        String[] r5 = A02;
        r5[2] = "wgr3q2Tt3i7wPOsSVYThpvPZdmiMlCaF";
        r5[3] = "i9wSXib3dUHk1rcuU9mlfyCWCg0N7MfG";
        if (r3 == true) goto L10;
        r4 = r4 | 8;
        goto L10
    L21:
        throw new RuntimeException();
    L10:
        if (A09() == false) goto L15;
        if (A04(r6) == true) goto L15;
        r4 = r4 | 4;
    L15:
        if (A0B() == true) goto L17;
        return r4;
    L17:
        if (A05(r6) == false) goto L19;
        return r4;
    L19:
        return r4 | 16;
    }

    public final boolean A08() {
        if ((this.A00 & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A09() {
        if ((this.A00 & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0A() {
        if ((this.A00 & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean A0B() {
        if ((this.A00 & 16) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0C() {
        if ((this.A00 & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        if (this.A00 != ((Requirements) r5).A00) goto L13;
        return true;
    L13:
        return false;
    }

    public final int hashCode() {
        return this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.A00);
    }
}
