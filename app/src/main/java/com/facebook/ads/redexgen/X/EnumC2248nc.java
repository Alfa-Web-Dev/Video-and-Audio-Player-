package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAdBase;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2248nc extends Enum<EnumC2248nc> {
    public static byte[] A02;
    public static final /* synthetic */ EnumC2248nc[] A03 = null;
    public static final EnumC2248nc A04 = null;
    public static final EnumC2248nc A05 = null;
    public final long A00;
    public final NativeAdBase.MediaCacheFlag A01;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 111);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A02 = new byte[]{70, 75, 75, 34, 35, 34, 41};
    }

    static {
        A02();
        NativeAdBase.MediaCacheFlag r8 = NativeAdBase.MediaCacheFlag.NONE;
        A05 = new EnumC2248nc(A01(3, 4, 3), 0, 0, r8);
        NativeAdBase.MediaCacheFlag r9 = NativeAdBase.MediaCacheFlag.ALL;
        A04 = new EnumC2248nc(A01(0, 3, 104), 1, 1, r9);
        A03 = A03();
    }

    public EnumC2248nc(String r3, int r4, long r5, NativeAdBase.MediaCacheFlag r6) {
        super(r3, r4);
        this.A00 = r5;
        this.A01 = r6;
    }

    @Nullable
    public static EnumC2248nc A00(NativeAdBase.MediaCacheFlag r5) {
        EnumC2248nc[] r4 = values();
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L8;
        EnumC2248nc r7 = r4[r6];
        if (r7.A01 == r5) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L8:
        return null;
    }

    public static /* synthetic */ EnumC2248nc[] A03() {
        return new EnumC2248nc[]{A05, A04};
    }

    public static EnumC2248nc valueOf(String r3) {
        return (EnumC2248nc) Enum.valueOf(EnumC2248nc.class, r3);
    }

    public static EnumC2248nc[] values() {
        return (EnumC2248nc[]) A03.clone();
    }
}
