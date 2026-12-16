package ads_mobile_sdk;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ye4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f19004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19005b;

    public ye4() {
        int[] r3 = {1456748696, 880888404, 1260713457, 887687725, 23629883, -1775802860, 421825361, 1244453596, 196095815};
        int r4 = r3[7] % r3[8];
        this.f19004a = new ArrayList();
        this.f19005b = 0;
    }

    public final int a(long r25) {
        int[] r4 = {284327308, 69387404, 1742179104, -265271604, -161701040, 2146454466, 74253381, 2085308422, 531900034};
        int r6 = r4[0];
        int r8 = r4[1];
        int r10 = r4[2];
        int r12 = r4[3];
        int r14 = r4[4];
        int r5 = g50.a((r8 & (~r6)) | r10, (r6 & r12) | r14, r4[5], r4[6]) ^ (r4[7] % r4[8]);
        long[] r3 = {1460674641, 2060714627, 539052386, -621542783, -1591135126, 683661338, 7329370, 543906158, 339335164};
        long r7 = r3[0];
        long r9 = r3[1];
        long r11 = r3[2];
        long r13 = r3[3];
        long r15 = r3[4];
        long r16 = r3[5];
        long r17 = ((((((~r7) & r9) | r11) + ((r7 & r13) | r15)) - r16) + r3[6]) ^ (r3[7] % r3[8]);
        if (r25 < 0) goto L5;
        long r18 = ((long) (this.f19005b + r5)) - r25;
    L7:
        if (r18 < 0) goto L13;
        if (r18 >= this.f19005b) goto L13;
        return (int) r18;
    L13:
        throw new be4();
    L5:
        r18 = r17 + (-r25);
        goto L7
    }

    public final cf4 a() {
        int[] r3 = {1974571475, 1487029475, 561248348, -629135701, -1509727396, 1269354665, 10882437, 1967632854, 1245466382};
        int r4 = r3[0];
        int r5 = r3[1];
        int r6 = r3[2];
        int r7 = r3[3];
        int r8 = r3[4];
        int r9 = g50.a((r5 & (~r4)) | r6, (r4 & r7) | r8, r3[5], r3[6]) ^ (r3[7] % r3[8]);
        int r10 = this.f19005b;
        if (r10 <= 0) goto L7;
        ArrayList r11 = this.f19004a;
        cf4 r12 = (cf4) r11.get(r10 + r9);
        r11.set(this.f19005b + r9, null);
        this.f19005b += r9;
        return r12;
    L7:
        throw new be4();
    }
}
