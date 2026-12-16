package com.mbridge.msdk.out;

import com.google.android.gms.ads.AdError;

/* JADX INFO: loaded from: classes5.dex */
public final enum MBMultiStateEnum extends Enum<MBMultiStateEnum> {
    private static final /* synthetic */ MBMultiStateEnum[] $VALUES = null;
    public static final MBMultiStateEnum negative = null;
    public static final MBMultiStateEnum positive = null;
    public static final MBMultiStateEnum undefined = null;

    private static /* synthetic */ MBMultiStateEnum[] $values() {
        return new MBMultiStateEnum[]{undefined, positive, negative};
    }

    static {
        undefined = new MBMultiStateEnum(AdError.UNDEFINED_DOMAIN, 0);
        positive = new MBMultiStateEnum("positive", 1);
        negative = new MBMultiStateEnum("negative", 2);
        $VALUES = $values();
    }

    private MBMultiStateEnum(String r3, int r4) {
        super(r3, r4);
    }

    public static MBMultiStateEnum valueOf(String r3) {
        return (MBMultiStateEnum) Enum.valueOf(MBMultiStateEnum.class, r3);
    }

    public static MBMultiStateEnum[] values() {
        return (MBMultiStateEnum[]) $VALUES.clone();
    }
}
