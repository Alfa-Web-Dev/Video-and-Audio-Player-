package ads_mobile_sdk;

import java.util.ArrayDeque;
import java.util.Optional;

/* JADX INFO: loaded from: classes.dex */
public final class we4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f17574a;

    public we4() {
        int[] r3 = {1670372305, 26954878, 319262865, 1251495150, 1600204944, 1800332017, 311966212, 896925393, 455843485};
        int r4 = r3[7] % r3[8];
        this.f17574a = new ArrayDeque();
    }

    public final void a(long r11, long r13, long r15, long r17) {
        int[] r3 = {76065818, 1629325661, 912768099, 1092092188, 784816864, -1349976277, 434065736, 1884661237, 1605908235};
        int r4 = r3[0];
        int r5 = r3[1];
        int r6 = r3[2];
        int r7 = r3[3];
        int r8 = r3[4];
        int r9 = r3[5];
        int r10 = r3[6];
        int r12 = r3[7];
        int r14 = r3[8];
        int r16 = g50.a((r5 & (~r4)) | r6, (r4 & r7) | r8, r9, r10) ^ (r12 % r14);
        ue4 r18 = new ue4(r11, r13, r15, r17);
        ArrayDeque r19 = this.f17574a;
        if (r19.size() >= r16) goto L7;
        r19.push(r18);
        return;
    L7:
        throw new nf4();
    }

    public final ue4 a() {
        return (ue4) Optional.ofNullable((ue4) this.f17574a.peek()).orElseThrow(ve4.f16647a);
    }
}
