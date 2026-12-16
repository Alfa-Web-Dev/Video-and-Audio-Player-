package com.google.android.play.core.hsdp.service;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public final enum HsdpFeature extends Enum<HsdpFeature> {
    private static final /* synthetic */ HsdpFeature[] $VALUES = null;

    @NonNull
    public static final HsdpFeature HSDP_PERSISTENT_OPEN_AFFORDANCE = null;

    @NonNull
    public static final HsdpFeature SERVICE_BASED_HSDP = null;

    @NonNull
    public static final HsdpFeature SERVICE_BASED_HSDP_PERSISTENT_OPEN_AFFORDANCE = null;

    @NonNull
    public static final HsdpFeature SERVICE_BASED_HSDP_PREWARM = null;
    private final String key;

    private static /* synthetic */ HsdpFeature[] $values() {
        return new HsdpFeature[]{SERVICE_BASED_HSDP, SERVICE_BASED_HSDP_PREWARM, HSDP_PERSISTENT_OPEN_AFFORDANCE, SERVICE_BASED_HSDP_PERSISTENT_OPEN_AFFORDANCE};
    }

    static {
        SERVICE_BASED_HSDP = new HsdpFeature("SERVICE_BASED_HSDP", 0, "flag_enable_hsdp_service");
        SERVICE_BASED_HSDP_PREWARM = new HsdpFeature("SERVICE_BASED_HSDP_PREWARM", 1, "flag_enable_hsdp_service_prewarm");
        HSDP_PERSISTENT_OPEN_AFFORDANCE = new HsdpFeature("HSDP_PERSISTENT_OPEN_AFFORDANCE", 2, "flag_enable_hpoa");
        SERVICE_BASED_HSDP_PERSISTENT_OPEN_AFFORDANCE = new HsdpFeature("SERVICE_BASED_HSDP_PERSISTENT_OPEN_AFFORDANCE", 3, "flag_enable_hpoa_in_hsdp_service");
        $VALUES = $values();
    }

    private HsdpFeature(String r3, int r4, String r5) {
        super(r3, r4);
        this.key = r5;
    }

    @NonNull
    public static HsdpFeature valueOf(@NonNull String r3) {
        return (HsdpFeature) Enum.valueOf(HsdpFeature.class, r3);
    }

    @NonNull
    public static HsdpFeature[] values() {
        return (HsdpFeature[]) $VALUES.clone();
    }

    @NonNull
    public String getKey() {
        return this.key;
    }
}
