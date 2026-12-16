package ads_mobile_sdk;

import com.google.common.collect.Comparators;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class af4 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f385a;

    public af4(boolean r3) {
        this.f385a = r3;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r13, Object r14) {
        int[] r3 = {1659373349, 340592019, 309848458, -317187055, -382657716, 136897823, 32285014, 1773595097, 554602408};
        int r4 = r3[0];
        int r5 = r3[1];
        int r6 = r3[2];
        int r7 = r3[3];
        int r8 = r3[4];
        int r9 = r3[5];
        int r10 = r3[6];
        int r11 = r3[7];
        int r12 = r3[8];
        int r15 = g50.a((r5 & (~r4)) | r6, (r4 & r7) | r8, r9, r10) ^ (r11 % r12);
        cf4 r16 = (cf4) r13;
        cf4 r17 = (cf4) r14;
        int r18 = r16.f1979g;
        if (r18 != r17.f1979g) goto L40;
        int r19 = r15 + r18;
        if (r18 == 0) goto L36;
        switch(r19) {
            case 0: goto L34;
            case 1: goto L27;
            case 2: goto L25;
            case 3: goto L23;
            case 4: goto L20;
            case 5: goto L13;
            case 6: goto L9;
            default: goto L7;
        };
    L7:
        return 0;
    L20:
        List r110 = r16.e();     // Catch: zd4 -> L10
        List r111 = r17.e();     // Catch: zd4 -> L10
        return Comparators.a(this).compare(r110, r111);
    L34:
        return 0;
    L9:
        return Double.compare(r16.g(), r17.g());
    L13:
        if (this.f385a == false) goto L19;
        if (r16.f() != r17.f()) goto L30;
        return 0;
    L30:
        return 1;
    L19:
        throw new IllegalArgumentException();     // Catch: zd4 -> L10
    L23:
        return se4.f14437c.compare(r16.d(), r17.d());
    L25:
        return Long.compare(r16.c(), r17.c());
    L27:
        if (this.f385a == false) goto L33;
        if (r16.b() != r17.b()) goto L30;
        return 0;
    L33:
        throw new IllegalArgumentException();     // Catch: zd4 -> L10
    L36:
        throw null;     // Catch: zd4 -> L10
    L10:
        e = move-exception;
        throw new AssertionError(pe4.a("CEiv6BFfPnitUE+D"), e);
    L40:
        throw new IllegalArgumentException();
    }
}
