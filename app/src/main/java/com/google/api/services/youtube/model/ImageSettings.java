package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class ImageSettings extends GenericJson {

    @Key
    private LocalizedProperty backgroundImageUrl;

    @Key
    private String bannerExternalUrl;

    @Key
    private String bannerImageUrl;

    @Key
    private String bannerMobileExtraHdImageUrl;

    @Key
    private String bannerMobileHdImageUrl;

    @Key
    private String bannerMobileImageUrl;

    @Key
    private String bannerMobileLowImageUrl;

    @Key
    private String bannerMobileMediumHdImageUrl;

    @Key
    private String bannerTabletExtraHdImageUrl;

    @Key
    private String bannerTabletHdImageUrl;

    @Key
    private String bannerTabletImageUrl;

    @Key
    private String bannerTabletLowImageUrl;

    @Key
    private String bannerTvHighImageUrl;

    @Key
    private String bannerTvImageUrl;

    @Key
    private String bannerTvLowImageUrl;

    @Key
    private String bannerTvMediumImageUrl;

    @Key
    private LocalizedProperty largeBrandedBannerImageImapScript;

    @Key
    private LocalizedProperty largeBrandedBannerImageUrl;

    @Key
    private LocalizedProperty smallBrandedBannerImageImapScript;

    @Key
    private LocalizedProperty smallBrandedBannerImageUrl;

    @Key
    private String trackingImageUrl;

    @Key
    private String watchIconImageUrl;

    public ImageSettings() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public LocalizedProperty getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    public String getBannerExternalUrl() {
        return this.bannerExternalUrl;
    }

    public String getBannerImageUrl() {
        return this.bannerImageUrl;
    }

    public String getBannerMobileExtraHdImageUrl() {
        return this.bannerMobileExtraHdImageUrl;
    }

    public String getBannerMobileHdImageUrl() {
        return this.bannerMobileHdImageUrl;
    }

    public String getBannerMobileImageUrl() {
        return this.bannerMobileImageUrl;
    }

    public String getBannerMobileLowImageUrl() {
        return this.bannerMobileLowImageUrl;
    }

    public String getBannerMobileMediumHdImageUrl() {
        return this.bannerMobileMediumHdImageUrl;
    }

    public String getBannerTabletExtraHdImageUrl() {
        return this.bannerTabletExtraHdImageUrl;
    }

    public String getBannerTabletHdImageUrl() {
        return this.bannerTabletHdImageUrl;
    }

    public String getBannerTabletImageUrl() {
        return this.bannerTabletImageUrl;
    }

    public String getBannerTabletLowImageUrl() {
        return this.bannerTabletLowImageUrl;
    }

    public String getBannerTvHighImageUrl() {
        return this.bannerTvHighImageUrl;
    }

    public String getBannerTvImageUrl() {
        return this.bannerTvImageUrl;
    }

    public String getBannerTvLowImageUrl() {
        return this.bannerTvLowImageUrl;
    }

    public String getBannerTvMediumImageUrl() {
        return this.bannerTvMediumImageUrl;
    }

    public LocalizedProperty getLargeBrandedBannerImageImapScript() {
        return this.largeBrandedBannerImageImapScript;
    }

    public LocalizedProperty getLargeBrandedBannerImageUrl() {
        return this.largeBrandedBannerImageUrl;
    }

    public LocalizedProperty getSmallBrandedBannerImageImapScript() {
        return this.smallBrandedBannerImageImapScript;
    }

    public LocalizedProperty getSmallBrandedBannerImageUrl() {
        return this.smallBrandedBannerImageUrl;
    }

    public String getTrackingImageUrl() {
        return this.trackingImageUrl;
    }

    public String getWatchIconImageUrl() {
        return this.watchIconImageUrl;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public ImageSettings setBackgroundImageUrl(LocalizedProperty r3) {
        this.backgroundImageUrl = r3;
        return this;
    }

    public ImageSettings setBannerExternalUrl(String r3) {
        this.bannerExternalUrl = r3;
        return this;
    }

    public ImageSettings setBannerImageUrl(String r3) {
        this.bannerImageUrl = r3;
        return this;
    }

    public ImageSettings setBannerMobileExtraHdImageUrl(String r3) {
        this.bannerMobileExtraHdImageUrl = r3;
        return this;
    }

    public ImageSettings setBannerMobileHdImageUrl(String r3) {
        this.bannerMobileHdImageUrl = r3;
        return this;
    }

    public ImageSettings setBannerMobileImageUrl(String r3) {
        this.bannerMobileImageUrl = r3;
        return this;
    }

    public ImageSettings setBannerMobileLowImageUrl(String r3) {
        this.bannerMobileLowImageUrl = r3;
        return this;
    }

    public ImageSettings setBannerMobileMediumHdImageUrl(String r3) {
        this.bannerMobileMediumHdImageUrl = r3;
        return this;
    }

    public ImageSettings setBannerTabletExtraHdImageUrl(String r3) {
        this.bannerTabletExtraHdImageUrl = r3;
        return this;
    }

    public ImageSettings setBannerTabletHdImageUrl(String r3) {
        this.bannerTabletHdImageUrl = r3;
        return this;
    }

    public ImageSettings setBannerTabletImageUrl(String r3) {
        this.bannerTabletImageUrl = r3;
        return this;
    }

    public ImageSettings setBannerTabletLowImageUrl(String r3) {
        this.bannerTabletLowImageUrl = r3;
        return this;
    }

    public ImageSettings setBannerTvHighImageUrl(String r3) {
        this.bannerTvHighImageUrl = r3;
        return this;
    }

    public ImageSettings setBannerTvImageUrl(String r3) {
        this.bannerTvImageUrl = r3;
        return this;
    }

    public ImageSettings setBannerTvLowImageUrl(String r3) {
        this.bannerTvLowImageUrl = r3;
        return this;
    }

    public ImageSettings setBannerTvMediumImageUrl(String r3) {
        this.bannerTvMediumImageUrl = r3;
        return this;
    }

    public ImageSettings setLargeBrandedBannerImageImapScript(LocalizedProperty r3) {
        this.largeBrandedBannerImageImapScript = r3;
        return this;
    }

    public ImageSettings setLargeBrandedBannerImageUrl(LocalizedProperty r3) {
        this.largeBrandedBannerImageUrl = r3;
        return this;
    }

    public ImageSettings setSmallBrandedBannerImageImapScript(LocalizedProperty r3) {
        this.smallBrandedBannerImageImapScript = r3;
        return this;
    }

    public ImageSettings setSmallBrandedBannerImageUrl(LocalizedProperty r3) {
        this.smallBrandedBannerImageUrl = r3;
        return this;
    }

    public ImageSettings setTrackingImageUrl(String r3) {
        this.trackingImageUrl = r3;
        return this;
    }

    public ImageSettings setWatchIconImageUrl(String r3) {
        this.watchIconImageUrl = r3;
        return this;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericData clone() {
        return clone();
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
        return set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return clone();
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public ImageSettings set(String r3, Object r4) {
        return (ImageSettings) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public ImageSettings clone() {
        return (ImageSettings) super.clone();
    }
}
