package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1351Xm {
    public static byte[] A02;
    public static String[] A03;
    public static final C1352Xn A04 = null;
    public final String A00;
    public final BlockingDeque<C1350Xl> A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 104);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A02 = new byte[]{123, 111, 124, 112, 120};
    }

    static {
        A03 = new String[]{"VT4fMDut957REDv81Zf67ZRXVgx5T5a8", "r", "Z8Owoyb", "FnQ4OiwpcdZoDsiJ2m5WJ2Um26YCJsc9", "WRxJAxd2kL6ougEGyIG1Du6QramXeho", "YseYEaNGGUDDQ4eQqZOUPTvdjgKCIPcf", "c4hktFWkJWdy9he8EQ0DeAgF43U5wP0s", "DRA64HFd"};
        A02();
        A04 = new C1352Xn(null);
    }

    public C1351Xm(String r3) {
        this.A00 = r3;
        this.A01 = new LinkedBlockingDeque();
    }

    @JvmStatic
    public static final String A01(List<C1350Xl> r3) {
        return A04.A0A(r3);
    }

    public final List<C1350Xl> A03() {
        List frames = new ArrayList();
        this.A01.drainTo(frames);
        return frames;
    }

    public final void A04(C1350Xl r7) {
        C1g.A09(r7, A00(0, 5, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE));
        C1350Xl r5 = this.A01.peekLast();
        if (r5 == null) goto L13;
        long r3 = r5.A03();
        if (A03[7].length() == 7) goto L12;
        A03[1] = "fQhMIvl";
        if (r3 != r7.A03()) goto L13;
        if (r5.A01() != r7.A01()) goto L13;
        return;
    L12:
        throw new RuntimeException();
    L13:
        this.A01.add(r7);
    }
}
