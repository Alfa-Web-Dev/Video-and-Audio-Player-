package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.app.AlertDialog;
import android.widget.EditText;
import androidx.media3.muxer.WebmConstants;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ft, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0917Ft implements InterfaceC2446qu {
    public static byte[] A04;
    public C0951Hb A00;
    public C2147ly A01;
    public InterfaceC1503bQ A02;
    public final Executor A03;

    static {
        A06();
    }

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 127);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A04 = new byte[]{107, 110, 110, 104, 109, 96, 104, 106, 111, 107, 106, 105, 110, 104, 107, 64, 75, 69, 66, 65, 71, 70, 64, 66, 74, 74, 71, 70, 65, 70, 64, 79, 69, 79, 67, 69, 79, 66, 70, 79, 79, 65, 79, 70, 71, 10, 79, 20, 16, 68, 79, 23, 71, 16, 68, 65, 66, 67, 65, 66, 64, 23, 64, 21, 64, 70, 18, 65, 70, 65, 16, 67, 20, 21, 68, 69, 21, 68, 116, 86, 89, 84, 82, 91, 30, 50, 42, 115, 60, 39, 59, 54, 33, 32, 115, 63, 60, 52, 58, 61, 115, 50, 32, 115, 42, 60, 38, 115, 39, 60, 115, 55, 54, 49, 38, 52, 108, 115, 27, 60, 36, 115, 55, 60, 115, 42, 60, 38, 115, 33, 54, 35, 33, 60, 55, 38, 48, 54, 115, 39, 59, 54, 115, 58, 32, 32, 38, 54, 108, 83, 101, 110, 100, 32, 82, 101, 112, 111, 114, 116, 52, 11, 2, 23, 67, 43, 2, 19, 19, 6, 13, 6, 7, 92, 27, 25, 25, 31, 9, 9, 37, 14, 21, 17, 31, 20, 14, 12, 25, 8, 10, 2, 31, 20, 50, 4, 9, 42, 37, 32, 44, 39, 61, 22, 61, 32, 36, 44, 90, 85, 80, 92, 87, 77, 102, 77, 86, 82, 92, 87, 108, 96, 97, 105, 102, 104, 80, 102, 107, 32, 33, 55, 39, 54, 45, 52, 48, 45, 43, 42, 61, 53, 36, 49, 52, 49, 36, 49, 116, 112, 106, 122, 70, 112, 119, 127, 118, 106, 108, 122, 109, 64, 118, 123, 122, 113, 107, 118, 121, 118, 122, 109};
    }

    public C0917Ft(Executor r3, C2147ly r4, C0952Hc r5) {
        this.A00 = r5.A02();
        this.A02 = C1431aG.A01(this.A00);
        this.A03 = r3;
        this.A01 = r4;
    }

    public static /* synthetic */ C0951Hb A00(C0917Ft r3) {
        return r3.A00;
    }

    public static /* synthetic */ InterfaceC1503bQ A01(C0917Ft r3) {
        return r3.A02;
    }

    private Map<String, String> A02(String r9) {
        C1446aV r3 = new C1446aV();
        C1446aV r4 = new C1446aV();
        C1446aV r5 = new C1446aV();
        r3.A07(A03(257, 15, 96), AbstractC2065kb.A00().A03());
        r3.A07(A03(Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 9, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE), A03(15, 15, 13));
        r3.A07(A03(WebmConstants.MkvEbmlElement.PIXEL_HEIGHT, 11, 18), A03(0, 15, 38));
        r3.A07(A03(WebmConstants.MkvEbmlElement.TRACK_ENTRY, 12, 5), A03(30, 48, 9));
        r3.A07(A03(197, 11, 54), (System.currentTimeMillis() / 1000) + A03(0, 0, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE));
        String r6 = this.A01.A09();
        if (r6 == null) goto L5;
        r5.A07(A03(Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 12, 70), r6);
    L5:
        r4.A07(A03(229, 11, 59), r9);
        r4.A07(A03(248, 9, 102), AbstractC2395q4.A01(r5));
        r3.A04(A03(240, 8, 47), AbstractC2395q4.A01(r4));
        return r3;
    }

    public static /* synthetic */ Map A04(C0917Ft r3, String r4) {
        return r3.A02(r4);
    }

    public static /* synthetic */ Executor A05(C0917Ft r3) {
        return r3.A03;
    }

    private void A07(C2147ly r3) {
        this.A01 = r3;
    }

    public static /* synthetic */ void A08(C0917Ft r3, C2147ly r4) {
        r3.A07(r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2446qu
    public final void AH3() {
        Activity r3 = ActivityUtils.A00();
        if (r3 != null) goto L5;
        return;
    L5:
        AlertDialog.Builder r4 = new AlertDialog.Builder(r3);
        r4.setTitle(A03(160, 14, 28));
        EditText r5 = new EditText(r3);
        r5.setSingleLine(false);
        r5.setImeOptions(1073741824);
        r5.setHint(A03(84, 65, 44));
        r5.setMaxLines(2);
        r5.setMinLines(2);
        r4.setView(r5);
        DialogInterfaceOnClickListenerC2443qr r6 = new DialogInterfaceOnClickListenerC2443qr(this);
        r4.setNegativeButton(A03(78, 6, 72), r6);
        DialogInterfaceOnClickListenerC2444qs r7 = new DialogInterfaceOnClickListenerC2444qs(this, r5);
        r4.setPositiveButton(A03(149, 11, 127), r7);
        r4.create().show();
    }
}
