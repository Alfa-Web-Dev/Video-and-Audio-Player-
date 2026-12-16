package com.facebook.ads.redexgen.X;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0931Gh extends AbstractRunnableC2321oq {
    public static byte[] A07;
    public static String[] A08;
    public final /* synthetic */ long A00;
    public final /* synthetic */ C0930Gg A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A07, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_SOCKS_CONNECTION_HOST_UNREACHABLE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        byte[] r3 = {32, 44, 42, -21, 35, 30, 32, 34, 31, 44, 44, 40, -21, 40, 30, 49, 30, 43, 30, -21, 45, 47, 44, 51, 38, 33, 34, 47, -21, 6, 43, 48, 49, 30, 41, 41, 15, 34, 35, 34, 47, 47, 34, 47, 13, 47, 44, 51, 38, 33, 34, 47, 63, 75, 73, 10, 69, 74, 79, 80, 61, 67, 78, 61, 73, 10, 63, 75, 74, 80, 65, 74, 80, 76, 78, 75, 82, 69, 64, 65, 78, 10, 37, 74, 79, 80, 61, 72, 72, 46, 65, 66, 65, 78, 78, 65, 78, 44, 78, 75, 82, 69, 64, 65, 78};
        String[] r4 = A08;
        String r5 = r4[3];
        String r6 = r4[2];
        if (r5.charAt(3) == r6.charAt(3)) goto L7;
        String[] r7 = A08;
        r7[3] = "job85majakbps8FhelyinU82maIeQz0H";
        r7[2] = "0P3hhYaEnra7OBRV2NrCSNwBS2Mryfib";
        A07 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A08 = new String[]{"ht2nqOphSkGWhcwEDJi", "8e", "VxeFEfzR5TcwmAdrX4F41ND1Y53QMf69", "I5e6pVtTI36knP1S0AklK89IwpeF3gSj", "5FC5pgnei71RKYYZI1kA418znceUrhge", CmcdConfiguration.KEY_DEADLINE, "F6vYuzA0zSJD8ZvCMyLH6KoHAiWxL7nL", "PkmJbNAHESzTXEgw33lH9qLKsuvyCSGl"};
        A01();
    }

    public C0931Gh(C0930Gg r3, boolean r4, String r5, String r6, String r7, long r8, boolean r9) {
        this.A01 = r3;
        this.A06 = r4;
        this.A02 = r5;
        this.A04 = r6;
        this.A03 = r7;
        this.A00 = r8;
        this.A05 = r9;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        C0930Gg r3 = this.A01;
        boolean r5 = this.A06;
        String r6 = this.A02;
        String r7 = this.A04;
        String r8 = this.A03;
        long r9 = this.A00;
        boolean fb4aResult = C0930Gg.A02(r3, A00(0, 52, 68), r5, r6, r7, r8, r9);
        if (fb4aResult == true) goto L12;
        boolean r4 = this.A05;
        if (A08[6].charAt(24) != 'A') goto L7;
        String[] r10 = A08;
        r10[7] = "GmAnNaRAfSv06BrkDtZAG9sQeFqlxU8t";
        r10[4] = "5Bqyb5CroUXq2Cw8MdPdD4b1bkEXmmNN";
        if (r4 == false) goto L13;
        C0930Gg r11 = this.A01;
        boolean r12 = this.A06;
        String r13 = this.A02;
        String r14 = this.A04;
        String r15 = this.A03;
        long r16 = this.A00;
        C0930Gg.A02(r11, A00(52, 53, 99), r12, r13, r14, r15, r16);
        return;
    L13:
        return;
    L7:
        throw new RuntimeException();
    }
}
