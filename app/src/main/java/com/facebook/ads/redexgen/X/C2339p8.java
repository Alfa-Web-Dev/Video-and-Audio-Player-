package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.extractor.ts.TsExtractor;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.api.AudienceNetworkRemoteServiceApi;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.p8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2339p8 {
    public static byte[] A00;
    public static String[] A01;
    public static final Package A02 = null;
    public static final String A03 = null;
    public static final String A04 = null;
    public static final String A05 = null;
    public static final Set<C0952Hc> A06 = null;
    public static final AtomicReference<InterfaceC2346pH> A07 = null;
    public static final AtomicReference<InterfaceC2348pJ> A08 = null;
    public static final AtomicReference<AudienceNetworkRemoteServiceApi.HorizonWorldUrlLauncher> A09 = null;

    public static String A08(int r3, int r4, int r5) {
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

    public static void A09() {
        A00 = new byte[]{-111, -92, -89, -79, -70, -62, -92, -89, -62, -78, -91, -83, -62, -84, -89, -62, -82, -88, -68, -68, -49, -46, -36, -27, -19, -35, -32, -41, -43, -41, -36, -49, -38, -19, -45, -26, -30, -32, -49, -31, 102, 121, 124, -122, -113, -105, -117, 121, -114, 125, 124, -105, -117, -116, 121, -116, 125, -105, 124, 121, -116, 121, -57, -43, -22, -39, -40, -108, -25, -24, -43, -24, -39, -108, -42, -23, -30, -40, -32, -39, -108, -35, -25, -108, -39, -31, -28, -24, -19, -107, -19, -17, 0, -21, 1, 0, -11, -8, -77, -64, -79, -75, -66, -69, -73, -64, -58, -79, -58, -63, -67, -73, -64, -80, -68, -70, 123, -77, -82, -80, -78, -81, -68, -68, -72, 123, -82, -79, -64, 123, -74, -69, -63, -78, -65, -69, -82, -71, 123, -74, -67, -80, 123, -114, -62, -79, -74, -78, -69, -80, -78, -101, -78, -63, -60, -68, -65, -72, -97, -78, -70, -68, -63, -78, -114, -80, -63, -74, -61, -74, -63, -58, -30, -37, -24, -34, -26, -33, -49, -20, -29, -64, -23, -20, -52, -33, -19, -17, -26, -18, -92, -91, -110, -93, -91, 114, -108, -91, -102, -89, -102, -91, -86, -53, -52, -71, -54, -52, -103, -69, -52, -63, -50, -63, -52, -47, -98, -57, -54, -86, -67, -53, -51, -60, -52};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static boolean A0E(Intent r3, Set<String> r4) {
        Uri r5 = r3.getData();
        if (r5 != null) goto L5;
        return false;
    L5:
        String r6 = r5.toString();
        Iterator<String> r7 = r4.iterator();
    L7:
        if (r7.hasNext() == false) goto L12;
        if (r6.startsWith(r7.next()) == false) goto L7;
        return true;
    L12:
        return false;
    }

    static {
        A01 = new String[]{"R2O7PMYP6nkOeNui3I4WlXx4fu7rpRKA", "y", "n9RLgUbY6qPVyxnn4C2MCNq6tOX6tKMu", "KtI8XvYnNiAs4lVQz", "VIjGruAAxxfbDEfj8", "jnPluIPOifq7BY1vqnqKLiUetY3DHsfM", "J5aiTqmsNT2689NKU", "zCaDldCe0EtEl2h3W"};
        A09();
        A02 = C2339p8.class.getPackage();
        A04 = A02 + A08(40, 22, 38);
        A03 = A02 + A08(0, 19, 81);
        A05 = A02 + A08(19, 21, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        A06 = Collections.newSetFromMap(new WeakHashMap());
        A07 = new AtomicReference();
        A08 = new AtomicReference();
        A09 = new AtomicReference();
    }

    public C2339p8() {
    }

    public static int A00(C0952Hc r3, Intent r4) throws C2337p6 {
        Intent r5 = A01(r4);
        int usedContext = 0;
        Activity r6 = ActivityUtils.A00();     // Catch: ActivityNotFoundException -> L10
        if (r6 != null) goto L6;
        r6 = r3.A0E();     // Catch: ActivityNotFoundException -> L10
        usedContext = 1;
    L6:
        if (r6 == null) goto L8;
        r6.startActivity(r5);     // Catch: ActivityNotFoundException -> L10
        return usedContext;
    L8:
        r5.addFlags(268435456);     // Catch: ActivityNotFoundException -> L10
        r3.startActivity(r5);     // Catch: ActivityNotFoundException -> L10
        return 2;
    L10:
        e = move-exception;
        throw new C2337p6(e);
    }

    public static Intent A01(Intent r4) {
        Intent r3 = r4.cloneFilter();
        r3.setFlags(r4.getFlags());
        Parcel r5 = Parcel.obtain();
        r5.writeBundle(r4.getExtras());
        r3.putExtra(A05, r5.marshall());
        r5.recycle();
        return r3;
    }

    public static Intent A02(Intent r5, ClassLoader r6) {
        Intent r4 = r5.cloneFilter();
        r4.setFlags(r5.getFlags());
        Bundle audienceNetworkActivityBundle = new Bundle();
        Parcel r3 = Parcel.obtain();
        byte[] r7 = r5.getByteArrayExtra(A05);
        if (r7 == null) goto L5;
        r3.unmarshall(r7, 0, r7.length);
        r3.setDataPosition(0);
        audienceNetworkActivityBundle = r3.readBundle(r6);
        r3.recycle();
    L5:
        r4.putExtras(audienceNetworkActivityBundle);
        return r4;
    }

    public static Bundle A03(Bundle r5, ClassLoader r6) {
        Parcel r4 = Parcel.obtain();
        byte[] r3 = r5.getByteArray(A04);
        if (r3 == null) goto L11;
        r4.unmarshall(r3, 0, r3.length);
        r4.setDataPosition(0);
        Bundle r7 = r4.readBundle(r6);
        r4.recycle();
        String[] r8 = A01;
        String r9 = r8[6];
        String r10 = r8[7];
        if (r9.length() != r10.length()) goto L7;
        String[] r11 = A01;
        r11[4] = "08vXapB5qdF8q1e2g";
        r11[3] = "bPV7EQI3jYdBWJzP2";
        return r7;
    L7:
        throw new RuntimeException();
    L11:
        throw new IllegalStateException(A08(62, 28, 98));
    }

    public static AudienceNetworkRemoteServiceApi.HorizonWorldUrlLauncher A04() {
        return A09.get();
    }

    public static C0952Hc A05(Intent r3) {
        String r4 = r3.getStringExtra(A03);
        if (r4 == null) goto L10;
        Iterator<C0952Hc> r5 = A06.iterator();
    L6:
        if (r5.hasNext() == false) goto L15;
        C0952Hc r6 = r5.next();
        String adId = r6.A0F().getId();
        if (r4.equals(adId) == false) goto L6;
        return r6;
    L15:
        return null;
    L10:
        return null;
    }

    public static AdActivityIntent A06(C0952Hc r3) {
        AdActivityIntent r4 = new AdActivityIntent(r3.getApplicationContext(), A07());
        r4.putExtra(A03, r3.A0F().getId());
        A06.add(r3);
        return r4;
    }

    public static Class A07() {
        boolean r3 = ProcessUtils.isRemoteRenderingProcess();
        if (A01[1].length() != 1) goto L5;
        String[] r4 = A01;
        r4[4] = "4NnM5dRGBMW0KGxzs";
        r4[3] = "N6FCbEqQMIqNBYuck";
        if (r3 == true) goto L15;
        return AudienceNetworkActivity.class;
    L15:
        return Class.forName(A08(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, 59, 59));
    L10:
        e = move-exception;
        throw new RuntimeException(e);
    L5:
        throw new RuntimeException();
    }

    public static void A0A(Activity r3, Intent r4) throws C2337p6 {
        r3.startActivityForResult(r4, 0);     // Catch: ActivityNotFoundException -> L4
        return;
    L4:
        e = move-exception;
        throw new C2337p6(e);
    }

    public static void A0B(Bundle r3, Bundle r4) {
        Parcel r5 = Parcel.obtain();
        r5.writeBundle(r4);
        r3.putByteArray(A04, r5.marshall());
        r5.recycle();
    }

    public static void A0C(AudienceNetworkRemoteServiceApi.HorizonWorldUrlLauncher r3) {
        A09.set(r3);
    }

    public static void A0D(C0952Hc r3, AdActivityIntent r4) throws C2337p6 {
        Context r5 = r3.getApplicationContext();
        if (C2205mv.A2f(r3) == false) goto L19;
        Context launchContext = r3.A0E();
        if (launchContext == null) goto L19;
        r5 = launchContext;
        if ((r4.getFlags() & 268435456) != 268435456) goto L19;
        r4.setFlags(r4.getFlags() ^ 268435456);
    L19:
    L16:
        e = move-exception;
        throw new C2337p6(e);
    L10:
        if (ProcessUtils.isRemoteRenderingProcess() == true) goto L12;
        r5.startActivity(A01(r4));     // Catch: ActivityNotFoundException -> L16
        return;
    L12:
        if (A0K(r3, r4) == true) goto L20;
        r3.A0F().AJR();     // Catch: ActivityNotFoundException -> L16
        return;
    }

    public static boolean A0F(C0952Hc r3, Intent r4) throws C2337p6 {
        A07.get();
        return A0H(r3, r4, null);
    }

    public static boolean A0G(C0952Hc r5, Intent r6) throws C2337p6 {
        A07.get();
        if (0 != 0) goto L5;
    L6:
        return false;
    L5:
        if (r5.A0E() == null) goto L6;
        r5.A0C();
        r5.A0E();     // Catch: Exception -> L10 ActivityNotFoundException -> L13
        throw new NullPointerException(A08(203, 22, 70));     // Catch: Exception -> L10 ActivityNotFoundException -> L13
    L13:
        e = move-exception;
        throw new C2337p6(e);
    L10:
        e = move-exception;
        InterfaceC2127le r7 = r5.A08();
        int r4 = AbstractC2128lf.A07;
        C2129lg r3 = new C2129lg(e);
        r7.ABz(A08(90, 8, 122), r4, r3);
        return false;
    }

    public static boolean A0H(C0952Hc r7, Intent r8, InterfaceC2346pH r9) throws C2337p6 {
        if (A0E(r8, C2205mv.A0X(r7)) == false) goto L5;
        return false;
    L5:
        Context r3 = r7;
        String[] r4 = A01;
        String r5 = r4[6];
        String r6 = r4[7];
        if (r5.length() != r6.length()) goto L8;
        A01[1] = ExifInterface.LONGITUDE_WEST;
        Context startContext = r7.A0E();
        if (startContext == null) goto L16;
        r3 = startContext;
    L12:
        if (r9 != null) goto L14;
    L32:
        r3.startActivity(r8);     // Catch: ActivityNotFoundException -> L27
        return true;
    L27:
        e = move-exception;
        throw new C2337p6(e);
    L14:
        if (A0E(r8, C2205mv.A0Z(r7)) == true) goto L32;
        r7.A0C();
    L23:
        e = move-exception;
        throw new C2337p6(e);
    L20:
        e = move-exception;
        InterfaceC2127le r10 = r7.A08();
        int r11 = AbstractC2128lf.A08;
        C2129lg r12 = new C2129lg(e);
        r10.ABz(A08(90, 8, 122), r11, r12);
        return false;
    L19:
        throw new NullPointerException(A08(FacebookRequestErrorClassification.EC_INVALID_TOKEN, 13, 31));     // Catch: Exception -> L20 ActivityNotFoundException -> L23
    L16:
        r8.addFlags(268435456);
        goto L12
    L8:
        throw new RuntimeException();
    }

    public static boolean A0I(C0952Hc r3, Uri r4, String r5) throws ActivityNotFoundException {
        A08.get();
        return A0J(r3, r4, r5, null);
    }

    public static boolean A0J(C0952Hc r4, Uri r5, String r6, InterfaceC2348pJ r7) throws ActivityNotFoundException {
        if (r7 != null) goto L4;
        return false;
    L4:
        if (r4.A0E() == null) goto L9;
        new Bundle().putString(A08(98, 15, 64), r6);
        r5.toString();
        r4.A0E();
        throw new NullPointerException(A08(TsExtractor.TS_STREAM_TYPE_AC4, 18, 104));
    L9:
        return false;
    }

    public static boolean A0K(C0952Hc r5, AdActivityIntent r6) throws C2337p6 {
        Intent r3 = A01(r6);
        Activity r4 = ActivityUtils.A00();     // Catch: RuntimeException -> L10 ActivityNotFoundException -> L16
        if (r4 != null) goto L6;
        r4 = r5.A0E();     // Catch: RuntimeException -> L10 ActivityNotFoundException -> L16
    L6:
        if (r4 == null) goto L9;
        r4.startActivityForResult(r3, 0);     // Catch: RuntimeException -> L10 ActivityNotFoundException -> L16
        return true;
    L9:
        return false;
    L16:
        e = move-exception;
        throw new C2337p6(e);
    L10:
        e = move-exception;
        if (C2205mv.A0n(r5) == false) goto L15;
        InterfaceC2127le r7 = r5.A08();
        int r8 = AbstractC2128lf.A08;
        C2129lg r9 = new C2129lg(e);
        r7.ABz(A08(90, 8, 122), r8, r9);
        return false;
    L15:
        throw e;
    }
}
