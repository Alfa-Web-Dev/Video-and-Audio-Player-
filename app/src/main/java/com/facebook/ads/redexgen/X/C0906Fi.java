package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.RelativeLayout;
import androidx.media3.muxer.WebmConstants;
import com.facebook.ads.AudienceNetworkActivity;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C0906Fi extends RelativeLayout implements InterfaceC2462rA {
    public static byte[] A0I;
    public static String[] A0J;
    public int A00;
    public long A01;
    public long A02;
    public AbstractC0990Io A03;
    public JF A04;
    public JQ A05;
    public EnumC2307oc A06;
    public String A07;
    public String A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final Handler A0C;
    public final C2000jY A0D;
    public final C0952Hc A0E;
    public final InterfaceC2226nG A0F;
    public final C0908Fk A0G;
    public final Runnable A0H;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0I, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 29);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A0I = new byte[]{-50, -50, -33, -60, -42, -44, -43, -48, -50, -32, -60, -55, -45, -48, -50, -58, -32, -43, -62, -61, -59, -57, -40, -51, -38, -51, -40, -35, -83, -47, -44, -48, -15, -12, -45, -1, -2, 4, -11, 8, 4, -25, 2, -15, 0, 0, -11, 2, -29, -26, -57, -8, -25, -16, -10, -49, -29, -16, -29, -23, -25, -12, -72, -56, -59, -51, -55, -69, -56, -85, -88, -94, -73, -57, -60, -52, -56, -70, -57, -76, -55, -50, -59, -70, -93, -74, -86, -83, -91, 105, 111, 111, 111, 106, -1, -1, 16, -5, 16, 21, 12, 1, -34, -25, -28, -34, -26, -38, -18, -22, -16, -19, -34, -32, -60, -51, -54, -58, -49, -43, -75, -48, -52, -58, -49, -97, -94, -91, -83, -98, -85, -98, -99, -104, -100, -91, -94, -100, -92, -104, -99, -98, -91, -102, -78, -104, -90, -84, -77, -72, -66, -81, -72, -66, -89, -92, -82, -81, -96, -87, -96, -83, -27, -42, -25, -24, -38, -70, -29, -40, -28, -39, -38, -39, -57, -69, -72, -89, -88, -82, -85, -99, -93, -93, -93, -98, -52, -70, -49, -66, -67, -94, -57, -52, -51, -70, -57, -68, -66, -84, -51, -70, -51, -66, -27, -41, -27, -27, -37, -31, -32, -47, -42, -25, -28, -45, -26, -37, -31, -32, -47, -33, -27, -63, -65, -79, -66, -81, -72, -75, -81, -73, -85, -78, -75, -72, -64, -79, -66, -79, -80};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final /* synthetic */ void onStart() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final /* synthetic */ void onStop() {
    }

    static {
        A0J = new String[]{"jdLsEBPN4m13TBmuhmKdZ7uyfLXRVnuB", "60QdwQaHb2lPRSKwir3oed2vosbt5Ykg", "py51RT3OWHOcIqqKX30TE13M2", "UOHp7mfnJuQATv2s03AHCn", "E3pSmIwWfVFn1SAa6DNZILUc7MSAZ90O", "sdft4pP5YzHXBffREjqfqReYumFDbpa3", "a", "sYqcHRjjqqn6EvUv4DvTrXcJmQuDIPVa"};
        A04();
    }

    public C0906Fi(C2000jY r4, C0952Hc r5, InterfaceC2226nG r6) {
        C1g.A09(r4, A03(20, 12, 71));
        C1g.A09(r5, A03(32, 16, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE));
        C1g.A09(r6, A03(48, 14, 101));
        super(r5);
        this.A0D = r4;
        this.A0E = r5;
        this.A0F = r6;
        this.A02 = -1;
        this.A06 = EnumC2307oc.A05;
        this.A01 = -1;
        this.A0C = new Handler(Looper.getMainLooper());
        this.A0H = new RunnableC2469rH(this);
        this.A0G = new C0908Fk(this);
    }

    private final int A00() {
        int r3 = Resources.getSystem().getDisplayMetrics().heightPixels;
        int orientation = getResources().getConfiguration().orientation;
        if (orientation != 2) goto L7;
        int topPaddingDp = AnonymousClass77.A0C;
    L5:
        int screenHeight = (int) (topPaddingDp * Resources.getSystem().getDisplayMetrics().density);
        return r3 - screenHeight;
    L7:
        topPaddingDp = AnonymousClass77.A0D;
        goto L5
    }

    public static final /* synthetic */ int A01(C0906Fi r3) {
        return r3.A00;
    }

    public static final /* synthetic */ C0908Fk A02(C0906Fi r3) {
        return r3.A0G;
    }

    private final void A05() {
        A08();
        this.A0D.A09();
    }

    private final void A06() {
        String r4 = this.A07;
        if (r4 != null) goto L6;
        return;
    L6:
        if (this.A09 == true) goto L8;
        return;
    L8:
        if (this.A0A == true) goto L12;
        String r3 = A03(102, 12, 94);
        String token = A03(Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 18, 47);
        String r5 = A03(72, 12, 56);
        String token2 = A03(0, 3, 110);
        HashMap data = C0X.A01(new AnonymousClass26[]{AnonymousClass24.A00(r3, token), AnonymousClass24.A00(r5, token2)});
        this.A0F.ABr(r4, data);
        return;
    }

    private final void A07() {
        String r4 = this.A07;
        if (r4 != null) goto L6;
        return;
    L6:
        if (this.A02 > 0) goto L8;
        return;
    L8:
        long r6 = System.currentTimeMillis() - this.A02;
        String r3 = A03(204, 19, 85);
        String token = String.valueOf(r6);
        String r5 = A03(72, 12, 56);
        String token2 = A03(0, 3, 110);
        this.A0F.ABq(r4, C0X.A01(new AnonymousClass26[]{AnonymousClass24.A00(r3, token), AnonymousClass24.A00(r5, token2)}));
    }

    private final void A08() {
        JF r3 = this.A04;
        if (r3 != null) goto L8;
    L5:
        this.A04 = null;
        this.A03 = null;
        this.A05 = null;
        return;
    L8:
        this.A0E.unbindService(r3);     // Catch: Exception -> L7
        goto L5
    }

    public static final /* synthetic */ void A09(C0906Fi r3, int r4) {
        r3.A00 = r4;
    }

    public static final /* synthetic */ void A0A(C0906Fi r3, AbstractC0990Io r4) {
        r3.A03 = r4;
    }

    public static final /* synthetic */ void A0B(C0906Fi r3, JQ r4) {
        r3.A05 = r4;
    }

    public static final /* synthetic */ void A0C(C0906Fi r3, String r4) {
        r3.A0E(r4);
    }

    public static final /* synthetic */ void A0D(C0906Fi r3, String r4) {
        r3.A0F(r4);
    }

    private final void A0E(String r6) {
        J0 r3 = new J0(this.A05);
        r3.A09(true);
        if (this.A0B == false) goto L10;
        r3.A08(A00(), 1);
    L5:
        this.A02 = System.currentTimeMillis();
        J6 r4 = r3.A0A();
        C1g.A08(r4, A03(84, 10, 36));
        Uri r5 = AbstractC2354pP.A00(r6);
        C1g.A08(r5, A03(162, 24, 88));
        if (r4.A03(this.A0D.A05(), r5) == true) goto L12;
        A05();
        return;
    L12:
        this.A0E.A0F().A5R();
        this.A0E.A0F().A5F(A03(3, 17, 100));
        if (this.A09 == true) goto L15;
        return;
    L15:
        if (this.A01 <= 0) goto L19;
        this.A0C.postDelayed(this.A0H, this.A01);
        return;
    L19:
        return;
    L10:
        if (this.A06 != EnumC2307oc.A06) goto L5;
        int heightPx = Resources.getSystem().getDisplayMetrics().heightPixels;
        r3.A08(heightPx, 2);
        goto L5
    }

    private final void A0F(String r8) {
        if (this.A0A == false) goto L5;
        return;
    L5:
        if (this.A09 == false) goto L11;
        this.A0A = true;
        this.A0C.removeCallbacks(this.A0H);
        String r4 = this.A07;
        if (r4 == null) goto L12;
        HashMap data = C0X.A01(new AnonymousClass26[]{AnonymousClass24.A00(A03(102, 12, 94), r8), AnonymousClass24.A00(A03(72, 12, 56), A03(0, 3, 110))});
        new C2620ti(data).A03(this.A0E, this.A08);
        this.A0F.ACA(r4, data);
        return;
    L12:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void ABc(Intent r7, Bundle r8, C2000jY r9) {
        C1g.A09(r7, A03(148, 6, 45));
        C1g.A09(r9, A03(20, 12, 71));
        String launchUrl = r7.getStringExtra(A03(62, 10, 57));
        this.A08 = launchUrl;
        String url = A03(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 11, 68);
        this.A07 = r7.getStringExtra(url);
        this.A0B = C2205mv.A2z(this.A0E);
        C2306ob r4 = EnumC2307oc.A02;
        String url2 = A03(94, 8, 127);
        this.A06 = r4.A00(r7.getStringExtra(url2));
        String url3 = A03(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 23, 28);
        String url4 = r7.getStringExtra(url3);
        if (url4 == null) goto L13;
        long r3 = Long.parseLong(url4);
    L5:
        this.A01 = r3;
        if (this.A01 <= 0) goto L12;
        boolean r5 = true;
    L8:
        this.A09 = r5;
        if (launchUrl != null) goto L14;
        r9.finish(18);
        return;
    L14:
        String cctPackage = AbstractC0990Io.A03(this.A0E.getApplicationContext(), null);
        if (cctPackage != null) goto L18;
        A05();
        return;
    L18:
        this.A04 = new C0907Fj(this, launchUrl);
        C0952Hc r6 = this.A0E;
        JF r10 = this.A04;
        C1g.A06(r10);
        if (AbstractC0990Io.A06(r6, cctPackage, r10) == true) goto L22;
        A0E(launchUrl);
        return;
    L22:
        return;
    L12:
        r5 = false;
        goto L8
    L13:
        r3 = -1;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void AGG(boolean r3) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void AGq(boolean r3) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void AKE(Bundle r4) {
        C1g.A09(r4, A03(WebmConstants.MkvEbmlElement.PIXEL_HEIGHT, 18, 60));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public String getCurrentClientToken() {
        String r3 = this.A07;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return A03(0, 0, 31);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final boolean onActivityResult(int r6, int r7, Intent r8) {
        if (r6 != 94532) goto L13;
        boolean r3 = this.A0A;
        if (A0J[6].length() == 9) goto L12;
        A0J[6] = "IZ";
        if (r3 == true) goto L9;
        A06();
    L9:
        A07();
        this.A0E.A0F().A5E(A03(3, 17, 100));
        this.A0D.finish(0);
        return true;
    L12:
        throw new RuntimeException();
    L13:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2462rA
    public final void onDestroy() {
        this.A0C.removeCallbacks(this.A0H);
        AudienceNetworkActivity r3 = this.A0D.A05();
        if (r3 == null) goto L5;
        r3.finishActivity(94532);
    L5:
        A08();
    }

    public void setListener(InterfaceC2461r9 r4) {
        C1g.A09(r4, A03(WebmConstants.MkvEbmlElement.FLAG_INTERLACED, 8, 30));
    }
}
