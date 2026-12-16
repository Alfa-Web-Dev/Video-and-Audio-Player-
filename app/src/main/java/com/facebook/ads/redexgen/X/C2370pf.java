package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.TextView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2370pf {
    public static byte[] A09;
    public static String[] A0A;
    public static final C2368pd A0B = null;
    public int A00;
    public long A01;
    public long A02;
    public TextView A03;
    public Runnable A04;
    public boolean A05;
    public final int A06;
    public final long A07;
    public final Handler A08;

    public C2370pf() {
        long r3 = 0;
        int r4 = 0;
        this(r3, r4, 3, null);
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A09, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 14);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A09 = new byte[]{-25, -6, -7, -7, -12, -13};
    }

    static {
        A0A = new String[]{"NRVR2d2LpeLOjToDY8AG0kCdNPb702R7", "oh3wA", "YqPYnbdEh3atSqwU7ODRKKUPmaTaTJsD", "d8RqErmGZDv7VJFifyr1VYP7qbK0F3lx", "XkJFKlRx79uCzVVrdAVcVV", "LavleMUU4tpkIvvCWKTKoPePAIZA", "bbWxac6OK6uiLLkd6i3O4a", "gfVmq9ilWyWWTvGXGsHd2uTlAM"};
        A01();
        A0B = new C2368pd(null);
    }

    public C2370pf(long r3, int r5) {
        this.A07 = r3;
        this.A06 = r5;
        this.A08 = new Handler(Looper.getMainLooper());
    }

    public /* synthetic */ C2370pf(long r3, int r4, int r5, AbstractC05801h r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = 2000;
    L6:
        if ((r5 & 2) == 0) goto L8;
        r4 = 30;
    L8:
        this(r3, r4);
    }

    private final void A02(TextView r4, int r5, long r6) {
        RunnableC2369pe r3 = new RunnableC2369pe(this, r4, r5);
        this.A04 = r3;
        this.A01 = r6;
        this.A02 = SystemClock.elapsedRealtime();
        this.A08.postDelayed(r3, r6);
    }

    public static final /* synthetic */ void A03(C2370pf r3, TextView r4) {
        r3.A03 = r4;
    }

    public static final /* synthetic */ void A04(C2370pf r3, Runnable r4) {
        r3.A04 = r4;
    }

    public final void A05() {
        Runnable r4 = this.A04;
        if (r4 == null) goto L9;
        Handler r3 = this.A08;
        if (A0A[5].length() != 28) goto L7;
        String[] r5 = A0A;
        r5[2] = "0aW3BGjQ3u8dOAEdcToTU9WZUGElaOKN";
        r5[0] = "phw3harMUliwvMVrDSHXeH32S5kwsdBA";
        r3.removeCallbacks(r4);
        goto L9
    L7:
        throw new RuntimeException();
    L9:
        this.A04 = null;
        this.A03 = null;
        this.A05 = false;
        this.A01 = 0;
    }

    public final void A06() {
        if (this.A05 == true) goto L8;
        Runnable r3 = this.A04;
        if (A0A[3].charAt(11) == '8') goto L15;
        A0A[5] = "1o9zzaOpPUDS4bfEE2UTbZMIeOgL";
        if (r3 == null) goto L16;
        long r4 = SystemClock.elapsedRealtime() - this.A02;
        long elapsed = Math.max(0, this.A01 - r4);
        this.A01 = elapsed;
        Runnable r5 = this.A04;
        if (r5 == null) goto L12;
        this.A08.removeCallbacks(r5);
    L12:
        this.A04 = null;
        this.A05 = true;
        return;
    L16:
        return;
    L15:
        throw new RuntimeException();
    }

    public final void A07() {
        if (this.A05 == true) goto L5;
        return;
    L5:
        this.A05 = false;
        TextView r3 = this.A03;
        if (r3 != null) goto L8;
        return;
    L8:
        A02(r3, this.A00, this.A01);
    }

    public final void A08(TextView r4, int r5) {
        C1g.A09(r4, A00(0, 6, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
        r4.setTextColor(A0B.A00(r5));
        AbstractC2428qc.A0W(r4, AbstractC2428qc.A06(r5, this.A06));
    }

    public final void A09(TextView r4, int r5) {
        C1g.A09(r4, A00(0, 6, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
        A05();
        this.A03 = r4;
        this.A00 = r5;
        this.A05 = false;
        A02(r4, r5, this.A07);
    }
}
