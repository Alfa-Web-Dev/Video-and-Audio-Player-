package com.facebook.ads;

import androidx.annotation.Keep;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public final enum AdExperienceType extends Enum<AdExperienceType> {
    private static final /* synthetic */ AdExperienceType[] $VALUES = null;
    public static final AdExperienceType AD_EXPERIENCE_TYPE_INTERSTITIAL = null;
    public static final AdExperienceType AD_EXPERIENCE_TYPE_REWARDED = null;
    public static final AdExperienceType AD_EXPERIENCE_TYPE_REWARDED_INTERSTITIAL = null;
    private String adExperienceType;

    private static /* synthetic */ AdExperienceType[] $values() {
        return new AdExperienceType[]{AD_EXPERIENCE_TYPE_REWARDED, AD_EXPERIENCE_TYPE_REWARDED_INTERSTITIAL, AD_EXPERIENCE_TYPE_INTERSTITIAL};
    }

    static {
        AD_EXPERIENCE_TYPE_REWARDED = new AdExperienceType("AD_EXPERIENCE_TYPE_REWARDED", 0, "ad_experience_config_rewarded");
        AD_EXPERIENCE_TYPE_REWARDED_INTERSTITIAL = new AdExperienceType("AD_EXPERIENCE_TYPE_REWARDED_INTERSTITIAL", 1, "ad_experience_config_rewarded_interstitial");
        AD_EXPERIENCE_TYPE_INTERSTITIAL = new AdExperienceType("AD_EXPERIENCE_TYPE_INTERSTITIAL", 2, "ad_experience_config_interstitial");
        $VALUES = $values();
    }

    private AdExperienceType(String r3, int r4, String r5) {
        super(r3, r4);
        this.adExperienceType = r5;
    }

    public static AdExperienceType valueOf(String r3) {
        return (AdExperienceType) Enum.valueOf(AdExperienceType.class, r3);
    }

    public static AdExperienceType[] values() {
        return (AdExperienceType[]) $VALUES.clone();
    }

    public String getAdExperienceType() {
        return this.adExperienceType;
    }
}
