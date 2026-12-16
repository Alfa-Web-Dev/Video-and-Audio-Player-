package com.facebook.ads.redexgen.X;

import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2k, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C05902k<ModelType, StateType> {
    public static byte[] A0A;
    public static String[] A0B;
    public static final C05902k<?, ?> A0C = null;
    public static volatile boolean A0D;
    public static volatile boolean A0E;
    public EnumC05912l A00;
    public C2Z A01;
    public String A02;
    public boolean A03;
    public final boolean A04;
    public final C05902k<?, ?> A05;
    public final ModelType A06;
    public final StateType A07;
    public final String A08;
    public final List<InterfaceC05982s<ModelType, StateType>> A09;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0A, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A0A = new byte[]{66, 85, 81, 99, 92, 91, 85, 90, 96, 48, 77, 96, 77, 12, 95, 84, 91, 97, 88, 80, 12, 90, 91, 96, 12, 79, 91, 90, 96, 77, 85, 90, 12, 77, 12, 98, 85, 81, 99, 12, 77, 95, 12, 89, 91, 80, 81, 88, 0, 8, 11, 15, 20};
    }

    static {
        A0B = new String[]{"K3IBH5IY5D9A1s0otTNJJ1EDvo1qLs", "HR7iyfZ1MOS5huP42RSdRpCkeBunQMOf", "", "bEqFTGguyIKgMYqaAFudqvCpFKGvMgpm", "3wGEEC73gwsSkVWXWqLxZk", "wIAJ3aMEmj6qTKsV0aDgjtipvoJzkW0C", "SCvpsyQDnQo4JnEbtI83SB", "GSqpB1BwT3x"};
        A02();
        A0E = false;
        A0D = false;
        A0C = new C05902k(null, null, A01(48, 5, 42), A01(48, 5, 42), Collections.emptyList(), A0C, false);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2k != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2m != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    public C05902k(C05922m<ModelType, StateType> r9) {
        Object r3 = C05922m.A01(r9);
        Object r4 = C05922m.A02(r9);
        String r5 = C05922m.A03(r9);
        String r6 = C05922m.A03(r9);
        if (C05922m.A04(r9) != null) goto L7;
        List r7 = Collections.emptyList();
    L5:
        this(r3, r4, r5, r6, r7, C05922m.A00(r9), C05922m.A05(r9));
        return;
    L7:
        r7 = C05922m.A04(r9);
        goto L5
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2k != com.instagram.common.viewpoint.core.ViewpointData<?, ?> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2k != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    public C05902k(ModelType r4, StateType r5, String r6, String r7, List<InterfaceC05982s<ModelType, StateType>> r8, C05902k<?, ?> r9, boolean r10) {
        this.A00 = EnumC05912l.A02;
        if ((r4 instanceof View) == true) goto L7;
        this.A06 = r4;
        this.A07 = r5;
        this.A08 = r6;
        this.A02 = r7;
        this.A05 = r9;
        this.A03 = false;
        this.A09 = r8;
        this.A04 = r10;
        return;
    L7:
        throw new IllegalArgumentException(A01(0, 48, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));
    }

    public static <ModelType, StateType> C05922m<ModelType, StateType> A00(ModelType model, StateType state, String r3) {
        return new C05922m(model, state, r3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2k != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2s != com.instagram.common.viewpoint.core.ViewpointAction<ModelType, StateType> */
    public final void A03(C2Y r8) {
        C2Z r3 = r8.AA7(this);
        Iterator<InterfaceC05982s<ModelType, StateType>> r6 = this.A09.iterator();
    L4:
        if (r6.hasNext() == false) goto L17;
        InterfaceC05982s<ModelType, StateType> r4 = r6.next();
        if (A0E == false) goto L14;
        Set<C2Z> r5 = r4.A4a();
        String[] r7 = A0B;
        String r9 = r7[1];
        String r10 = r7[3];
        if (r9.charAt(23) == r10.charAt(23)) goto L16;
        String[] r11 = A0B;
        r11[7] = "xMDdEaQw2xH";
        r11[2] = "";
        if (r5 == null) goto L14;
        if (r5.contains(r3) == true) goto L14;
    L16:
        throw new RuntimeException();
    L14:
        C05952p.A00().A04(r4.getClass(), this, r8);
        r4.A70(this, r8);
        goto L4
    L17:
        this.A01 = r3;
        C2Z viewState = C2Z.A03;
        if (r3 == viewState) goto L20;
        return;
    L20:
        if (A0B[5].charAt(21) == 'v') goto L23;
        String[] r12 = A0B;
        r12[1] = "LJtwB8cI3EbfkOtiIJFKIi9o1I2rBJgG";
        r12[3] = "0tFf97eAwPB8MQLOAR2OKfdDt5kB7ks6";
        this.A03 = true;
        return;
    L23:
        String[] r13 = A0B;
        r13[1] = "QoCj9orT0xNcauAtwsi6fYCGqcPExTzl";
        r13[3] = "4ecJvtfrFAWJRsesvTI6QOWRO0XB2mWp";
        this.A03 = true;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2k != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    public final boolean A04() {
        return this.A03;
    }
}
