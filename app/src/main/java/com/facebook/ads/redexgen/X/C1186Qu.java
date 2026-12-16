package com.facebook.ads.redexgen.X;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.muxer.MuxerUtil;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1186Qu {
    public static byte[] A0X;
    public static String[] A0Y;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public long A0M;
    public AudioTrack A0N;
    public C1183Qr A0O;
    public Method A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public final InterfaceC1184Qs A0V;
    public final long[] A0W;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0X, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 62);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A0X = new byte[]{-88, -90, -75, -115, -94, -75, -90, -81, -92, -70};
    }

    static {
        A0Y = new String[]{"szrYTU0DS01XOv1t9rymuWvtHBzl9P36", "s7NaBqmAEHzFdiTFEJctKJZXErXLf66", "N2mrN2qAo9DY", "hoqZCfmYqy5nkA1tXBfpgkqYNSmjUTg6", "5xNJsSwnVbuYJKRd9AZ904GtC6jlbxv6", "fMEqBhIQX0E59kzTmDYun2REUlm12hF", "FOLMhvRYFOEelsj1LA7dnoiDqvOklTJg", "8FpEnMonefyKQskyao4ISAxL9Nu6yKBg"};
        A06();
    }

    public C1186Qu(InterfaceC1184Qs r5) {
        this.A0V = (InterfaceC1184Qs) AbstractC1062Ln.A01(r5);
        if (N1.A02 >= 18) goto L8;
    L5:
        this.A0W = new long[10];
        return;
    L8:
        this.A0P = AudioTrack.class.getMethod(A03(0, 10, 3), null);     // Catch: NoSuchMethodException -> L7
        goto L5
    }

    private long A00() {
        long r5 = SystemClock.elapsedRealtime();
        if (this.A0M == (-9223372036854775807L)) goto L6;
        long currentTimeMs = this.A0M;
        long elapsedTimeSinceStopUs = (1000 * r5) - currentTimeMs;
        long r3 = N1.A0Q(elapsedTimeSinceStopUs, this.A00);
        long mediaTimeSinceStopUs = this.A04;
        long elapsedTimeSinceStopUs2 = this.A07;
        long currentTimeMs2 = this.A0L;
        return Math.min(elapsedTimeSinceStopUs2, currentTimeMs2 + ((mediaTimeSinceStopUs * r3) / 1000000));
    L6:
        long currentTimeMs3 = this.A0C;
        if ((r5 - currentTimeMs3) < 5) goto L10;
        A09(r5);
        this.A0C = r5;
    L10:
        return this.A0I + (this.A0J << 32);
    }

    private long A01() {
        return A02(A00());
    }

    private long A02(long r5) {
        return (1000000 * r5) / ((long) this.A04);
    }

    private void A04() {
        long r3 = System.nanoTime() / 1000;
        long systemTimeUs = this.A0A;
        if ((r3 - systemTimeUs) < 30000) goto L15;
        long r5 = A01();
        if (r5 != 0) goto L7;
        return;
    L7:
        this.A0W[this.A02] = N1.A0R(r5, this.A00) - r3;
        this.A02 = (this.A02 + 1) % 10;
        if (this.A05 >= 10) goto L10;
        this.A05++;
    L10:
        this.A0A = r3;
        this.A0K = 0;
        int r4 = 0;
    L12:
        if (r4 >= this.A05) goto L15;
        long r7 = this.A0K;
        long r6 = this.A0W[r4];
        long systemTimeUs2 = this.A05;
        this.A0K = r7 + (r6 / systemTimeUs2);
        r4 = r4 + 1;
    L15:
        if (this.A0T == false) goto L17;
        return;
    L17:
        A07(r3);
        if (A0Y[3].charAt(28) != 'U') goto L20;
        A0Y[3] = "DvSCD4NKDEWcwB7K3eMl26qicMJQUKXN";
        A08(r3);
        return;
    L20:
        throw new RuntimeException();
    }

    private void A05() {
        this.A0K = 0;
        this.A05 = 0;
        this.A02 = 0;
        this.A0A = 0;
        this.A0D = 0;
        this.A0H = 0;
        this.A0U = false;
    }

    private void A07(long r16) {
        C1183Qr r3 = (C1183Qr) AbstractC1062Ln.A01(this.A0O);
        if (r3.A07(r16) == true) goto L5;
        return;
    L5:
        long r9 = r3.A02();
        long r7 = r3.A01();
        long audioTimestampSystemTimeUs = A01();
        if (Math.abs(r9 - r16) <= DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) goto L10;
        this.A0V.AHH(r7, r9, r16, audioTimestampSystemTimeUs);
        r3.A04();
        return;
    L10:
        if (Math.abs(A02(r7) - audioTimestampSystemTimeUs) <= DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) goto L12;
        this.A0V.AGV(r7, r9, r16, audioTimestampSystemTimeUs);
        r3.A04();
        return;
    L12:
        r3.A03();
    }

    private void A08(long r8) {
        if (this.A0R == false) goto L20;
        Method r3 = this.A0P;
        if (A0Y[2].length() == 13) goto L14;
        A0Y[3] = "LwDJ2adXsvmapAbFxE6aw0c9OronULJK";
        if (r3 != null) goto L9;
        return;
    L9:
        if ((r8 - this.A09) < 500000) goto L22;
        this.A0E = (((long) ((Integer) N1.A0f((Integer) this.A0P.invoke(AbstractC1062Ln.A01(this.A0N), new Object[0]))).intValue()) * 1000) - this.A06;     // Catch: Exception -> L15
        this.A0E = Math.max(this.A0E, 0);     // Catch: Exception -> L15
        if (this.A0E <= DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) goto L16;
        this.A0V.AFP(this.A0E);     // Catch: Exception -> L15
        this.A0E = 0;     // Catch: Exception -> L15
    L16:
        this.A09 = r8;
        return;
    L15:
        this.A0P = null;
        goto L16
    L22:
        return;
    L14:
        throw new RuntimeException();
    }

    private void A09(long r13) {
        AudioTrack r3 = (AudioTrack) AbstractC1062Ln.A01(this.A0N);
        int r7 = r3.getPlayState();
        if (r7 != 1) goto L5;
        return;
    L5:
        long r4 = ((long) r3.getPlaybackHeadPosition()) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        if (this.A0T == true) goto L8;
    L19:
        int state = N1.A02;
        if (state > 29) goto L33;
        if (r4 == 0) goto L24;
    L31:
        this.A08 = -9223372036854775807L;
        goto L33
    L24:
        if (this.A0I <= 0) goto L31;
        if (r7 != 3) goto L31;
        if (this.A08 != (-9223372036854775807L)) goto L37;
        this.A08 = r13;
        return;
    L37:
        return;
    L33:
        if (this.A0I <= r4) goto L35;
        long rawPlaybackHeadPosition = this.A0J;
        this.A0J = rawPlaybackHeadPosition + 1;
    L35:
        this.A0I = r4;
        return;
    L8:
        if (r7 == 2) goto L10;
    L16:
        long rawPlaybackHeadPosition2 = this.A0F;
        int state2 = A0Y[2].length();
        if (state2 == 13) goto L14;
        A0Y[3] = "80YL1s95COzXxFzHty8TdzJYnUYIUjxc";
        r4 = r4 + rawPlaybackHeadPosition2;
    L14:
        throw new RuntimeException();
    L10:
        if (r4 != 0) goto L16;
        long rawPlaybackHeadPosition3 = this.A0I;
        String[] r6 = A0Y;
        String r5 = r6[5];
        String r8 = r6[1];
        int state3 = r5.length();
        if (state3 != r8.length()) goto L14;
        String[] r9 = A0Y;
        r9[4] = "NFpO21JovjOYB3sWlcx9YYztHikGNmG2";
        r9[0] = "fMOZdlEOnc2DE7tPUHnxGyRttJbYpWs8";
        this.A0F = rawPlaybackHeadPosition3;
        goto L16
    }

    private boolean A0A() {
        if (this.A0T == true) goto L5;
    L10:
        return false;
    L5:
        if (((AudioTrack) AbstractC1062Ln.A01(this.A0N)).getPlayState() != 2) goto L10;
        if (A00() != 0) goto L10;
        return true;
    }

    public static boolean A0B(int r4) {
        if (N1.A02 < 23) goto L5;
    L8:
        return false;
    L5:
        if (A0Y[3].charAt(28) != 'U') goto L7;
        A0Y[2] = "QimAKg1A2LR55QKN11U1CLfkq7IW";
        if (r4 == 5) goto L15;
        String[] r3 = A0Y;
        String r5 = r3[6];
        String r6 = r3[7];
        if (r5.charAt(1) == r6.charAt(1)) goto L7;
        A0Y[3] = "L2En9myi31F5L6fXc4mZT0nWzJPEUu7U";
        if (r4 != 6) goto L8;
    L15:
        return true;
    L7:
        throw new RuntimeException();
    }

    public final int A0C(long r5) {
        int bytesPending = (int) (r5 - (A00() * ((long) this.A03)));
        return this.A01 - bytesPending;
    }

    public final long A0D(boolean r18) {
        if (((AudioTrack) AbstractC1062Ln.A01(this.A0N)).getPlayState() != 3) goto L5;
        A04();
    L5:
        long r4 = System.nanoTime() / 1000;
        C1183Qr r6 = (C1183Qr) AbstractC1062Ln.A01(this.A0O);
        boolean r7 = r6.A06();
        if (r7 == false) goto L24;
        long r3 = A02(r6.A01());
        long timestampPositionUs = r6.A02();
        long r5 = r3 + N1.A0Q(r4 - timestampPositionUs, this.A00);
    L9:
        if (this.A0S == r7) goto L11;
        this.A0H = this.A0D;
        this.A0G = this.A0B;
    L11:
        long positionUs = this.A0H;
        long r8 = r4 - positionUs;
        if (r8 >= 1000000) goto L15;
        long positionUs2 = this.A0G;
        long positionUs3 = positionUs2 + N1.A0Q(r8, this.A00);
        long r9 = (r8 * 1000) / 1000000;
        r5 = ((r5 * r9) + ((1000 - r9) * positionUs3)) / 1000;
    L15:
        if (this.A0U == true) goto L19;
        long positionUs4 = this.A0B;
        if (r5 <= positionUs4) goto L19;
        this.A0U = true;
        long positionUs5 = this.A0B;
        long positionUs6 = N1.A0R(N1.A0P(r5 - positionUs5), this.A00);
        long r10 = System.currentTimeMillis() - N1.A0P(positionUs6);
        this.A0V.AGT(r10);
    L19:
        this.A0D = r4;
        if (A0Y[3].charAt(28) != 'U') goto L22;
        String[] r11 = A0Y;
        r11[5] = "K3IxgzHxuEJER65EhA3mjFQAs2l3WeJ";
        r11[1] = "Z33m0uFRo3mrV94OhR47SyLzttNMDNS";
        this.A0B = r5;
        this.A0S = r7;
        return r5;
    L22:
        throw new RuntimeException();
    L24:
        if (this.A05 != 0) goto L30;
        r5 = A01();
        String[] r12 = A0Y;
        String r13 = r12[6];
        String r14 = r12[7];
        if (r13.charAt(1) == r14.charAt(1)) goto L28;
        String[] r15 = A0Y;
        r15[6] = "xUEgxFtPACJPZIb13bP3hMWMIhEG7xMC";
        r15[7] = "0FjmHQJcBH4LdF9PJy8ro8FAnByCJd6O";
    L28:
        if (r18 == true) goto L9;
        r5 = Math.max(0, r5 - this.A0E);
        goto L9
    L30:
        r5 = N1.A0Q(this.A0K + r4, this.A00);
        goto L28
    }

    public final void A0E() {
        A05();
        this.A0N = null;
        this.A0O = null;
    }

    public final void A0F() {
        ((C1183Qr) AbstractC1062Ln.A01(this.A0O)).A05();
    }

    public final void A0G(float r3) {
        this.A00 = r3;
        if (this.A0O == null) goto L5;
        this.A0O.A05();
    L5:
        A05();
    }

    public final void A0H(long r5) {
        this.A0L = A00();
        this.A0M = SystemClock.elapsedRealtime() * 1000;
        this.A07 = r5;
    }

    public final void A0I(AudioTrack r6, boolean r7, int r8, int r9, int r10) {
        this.A0N = r6;
        this.A03 = r9;
        this.A01 = r10;
        this.A0O = new C1183Qr(r6);
        this.A04 = r6.getSampleRate();
        if (r7 == false) goto L15;
        boolean r3 = A0B(r8);
        String[] r4 = A0Y;
        if (r4[6].charAt(1) == r4[7].charAt(1)) goto L17;
        String[] r5 = A0Y;
        r5[5] = "dIBetfCUgBCqw8ZTIS6TfgpOfPDFDgf";
        r5[1] = "8ghRGmMlPAoZuHZqxN9JEhdUZeZBQam";
        if (r3 == false) goto L15;
        boolean r11 = true;
    L9:
        this.A0T = r11;
        this.A0R = N1.A15(r8);
        if (this.A0R == false) goto L14;
        long r12 = A02(r10 / r9);
    L12:
        this.A06 = r12;
        this.A0I = 0;
        this.A0J = 0;
        this.A0F = 0;
        this.A0Q = false;
        this.A0M = -9223372036854775807L;
        this.A08 = -9223372036854775807L;
        this.A09 = 0;
        this.A0E = 0;
        this.A00 = 1.0f;
        return;
    L14:
        r12 = -9223372036854775807L;
        goto L12
    L17:
        throw new RuntimeException();
    L15:
        r11 = false;
        goto L9
    }

    public final boolean A0J() {
        if (((AudioTrack) AbstractC1062Ln.A01(this.A0N)).getPlayState() != 3) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0K() {
        A05();
        if (this.A0M != (-9223372036854775807L)) goto L6;
        ((C1183Qr) AbstractC1062Ln.A01(this.A0O)).A05();
        return true;
    L6:
        return false;
    }

    public final boolean A0L(long r5) {
        if (r5 > A00()) goto L10;
        boolean r3 = A0A();
        if (A0Y[3].charAt(28) != 'U') goto L7;
        A0Y[2] = "3pZSLe1LS9RDIWdAAYgLn7usG";
        if (r3 == true) goto L10;
        return false;
    L7:
        throw new RuntimeException();
    L10:
        return true;
    }

    public final boolean A0M(long r6) {
        if (this.A08 != (-9223372036854775807L)) goto L5;
    L10:
        return false;
    L5:
        if (r6 <= 0) goto L10;
        if ((SystemClock.elapsedRealtime() - this.A08) < 200) goto L10;
        return true;
    }

    public final boolean A0N(long r9) {
        int r5 = ((AudioTrack) AbstractC1062Ln.A01(this.A0N)).getPlayState();
        if (this.A0T == true) goto L5;
    L12:
        boolean hadData = this.A0Q;
        this.A0Q = A0L(r9);
        if (hadData == false) goto L22;
        boolean r3 = this.A0Q;
        if (A0Y[3].charAt(28) != 'U') goto L17;
        A0Y[2] = "xzY9CvHn6cSZfbG";
        if (r3 == true) goto L22;
        if (r5 == 1) goto L22;
        this.A0V.AHS(this.A01, N1.A0P(this.A06));
        goto L22
    L17:
        throw new RuntimeException();
    L22:
        return true;
    L5:
        if (r5 != 2) goto L8;
        this.A0Q = false;
        return false;
    L8:
        if (r5 != 1) goto L12;
        if (A00() != 0) goto L12;
        return false;
    }
}
