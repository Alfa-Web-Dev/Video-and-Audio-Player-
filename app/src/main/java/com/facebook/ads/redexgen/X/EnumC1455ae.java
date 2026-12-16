package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ae, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1455ae extends Enum<EnumC1455ae> {
    public static byte[] A02;
    public static String[] A03;
    public static final /* synthetic */ EnumC1455ae[] A04 = null;
    public static final EnumC1455ae A05 = null;
    public static final EnumC1455ae A06 = null;
    public boolean A00;
    public boolean A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] - r5) - 69);
        if (A03[6].length() != 31) goto L8;
        A03[1] = "x5tPmx47tzICoGkmwmxxU8TFYjneGYu3";
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{4, 2, 17, -56, -57, -53, -52};
    }

    static {
        A03 = new String[]{"O", "EV50HHvcjD7YLIyebT4WEIV5yebebm0n", "F", "5eKOX", "rITyk", "abzOrFl3CNxf2rC8XtUXLAElYVzjlriN", "oaymDZ7pAEcbNFhv7Y0pKv8En2RbSAw", "1P4e8Svw6pgZkfS1AU7Ku11MIWhAZ0aY"};
        A01();
        A05 = new EnumC1455ae(A00(0, 3, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL), 0, true, false);
        A06 = new EnumC1455ae(A00(3, 4, 51), 1, true, true);
        A04 = A02();
    }

    public EnumC1455ae(String r3, int r4, boolean r5, boolean r6) {
        super(r3, r4);
        this.A00 = r5;
        this.A01 = r6;
    }

    public static /* synthetic */ EnumC1455ae[] A02() {
        return new EnumC1455ae[]{A05, A06};
    }

    public final String A03() {
        return toString();
    }

    public final boolean A04() {
        return this.A00;
    }

    public final boolean A05() {
        return this.A01;
    }

    public static EnumC1455ae valueOf(String r3) {
        return (EnumC1455ae) Enum.valueOf(EnumC1455ae.class, r3);
    }

    public static EnumC1455ae[] values() {
        return (EnumC1455ae[]) A04.clone();
    }
}
