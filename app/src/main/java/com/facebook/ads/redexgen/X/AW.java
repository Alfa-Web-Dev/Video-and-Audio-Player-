package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Executor;
import org.chromium.net.NetError;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class AW extends AsyncTask<AbstractC1454ad, Void, InterfaceC1504bR> implements InterfaceC1475ay {
    public static byte[] A04;
    public InterfaceC1502bP A00;
    public AS A01;
    public Exception A02;
    public Executor A03;

    static {
        A02();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final InterfaceC1504bR A00(AbstractC1454ad... r13) {
        if (AbstractC2313oi.A02(this) == false) goto L28;
        return null;
    L28:
        if (r13 == null) goto L18;
    L19:
        e = move-exception;
        this.A02 = e;     // Catch: Throwable -> L25
        if (this.A01.A0K().A04() == false) goto L23;
        String.format(Locale.US, A01(64, 23, 98), new Object[]{e.getMessage()});     // Catch: Throwable -> L25
    L23:
        cancel(true);     // Catch: Throwable -> L25
        return null;
    L8:
        if (r13.length <= 0) goto L18;
        InterfaceC1504bR r9 = this.A01.A0J(r13[0]);     // Catch: Exception -> L19 Throwable -> L25
        if (this.A01.A0K().A04() == false) goto L12;
        if (r9 == null) goto L12;
        String.format(Locale.US, A01(108, 21, 6), new Object[]{Integer.valueOf(r9.A9p()), r9.getUrl(), r9.A7d()});     // Catch: Exception -> L19 Throwable -> L25
    L12:
        if (r9 == null) goto L16;
        return r9;
    L16:
        throw new IllegalStateException(A01(87, 21, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));     // Catch: Exception -> L19 Throwable -> L25
    L18:
        throw new IllegalArgumentException(A01(0, 64, 69));     // Catch: Exception -> L19 Throwable -> L25
    L25:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return null;
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_CONNECTION_RESET);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A04 = new byte[]{-18, 25, -14, 30, 30, 26, -4, 15, 27, 31, 15, 29, 30, -2, 11, 29, 21, -54, 30, 11, 21, 15, 29, -54, 15, 34, 11, 13, 30, 22, 35, -54, 25, 24, 15, -54, 11, 28, 17, 31, 23, 15, 24, 30, -54, 25, 16, -54, 30, 35, 26, 15, -54, -14, 30, 30, 26, -4, 15, 27, 31, 15, 29, 30, 15, 27, 27, 23, -25, 57, 44, 56, 60, 44, 58, 59, -25, 45, 40, 48, 51, 44, 43, 1, -25, -20, 58, 36, 80, 80, 76, -4, 78, 65, 79, 76, 75, 74, 79, 65, -4, 69, 79, -4, 74, 81, 72, 72, -67, -48, -34, -37, -38, -39, -34, -48, -91, -117, -112, -49, -117, -109, -112, -34, -108, -91, 117, -112, -34};
    }

    public AW(AS r3, InterfaceC1502bP r4, Executor r5) {
        this.A01 = r3;
        this.A00 = r4;
        this.A03 = r5;
    }

    private final void A03(InterfaceC1504bR result) {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        this.A00.AES(result);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }

    public final void A04(AbstractC1454ad r4) {
        super.executeOnExecutor(this.A03, new AbstractC1454ad[]{r4});
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ InterfaceC1504bR doInBackground(AbstractC1454ad[] r4) {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return null;
    L11:
        return A00(r4);
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        this.A00.AEs(this.A02);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(InterfaceC1504bR r3) {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        A03(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
