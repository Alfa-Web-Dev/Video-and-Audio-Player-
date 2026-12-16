package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityContentDetailsPromotedItem extends GenericJson {

    @Key
    private String adTag;

    @Key
    private String clickTrackingUrl;

    @Key
    private String creativeViewUrl;

    @Key
    private String ctaType;

    @Key
    private String customCtaButtonText;

    @Key
    private String descriptionText;

    @Key
    private String destinationUrl;

    @Key
    private List<String> forecastingUrl;

    @Key
    private List<String> impressionUrl;

    @Key
    private String videoId;

    public ActivityContentDetailsPromotedItem() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getAdTag() {
        return this.adTag;
    }

    public String getClickTrackingUrl() {
        return this.clickTrackingUrl;
    }

    public String getCreativeViewUrl() {
        return this.creativeViewUrl;
    }

    public String getCtaType() {
        return this.ctaType;
    }

    public String getCustomCtaButtonText() {
        return this.customCtaButtonText;
    }

    public String getDescriptionText() {
        return this.descriptionText;
    }

    public String getDestinationUrl() {
        return this.destinationUrl;
    }

    public List<String> getForecastingUrl() {
        return this.forecastingUrl;
    }

    public List<String> getImpressionUrl() {
        return this.impressionUrl;
    }

    public String getVideoId() {
        return this.videoId;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public ActivityContentDetailsPromotedItem setAdTag(String r3) {
        this.adTag = r3;
        return this;
    }

    public ActivityContentDetailsPromotedItem setClickTrackingUrl(String r3) {
        this.clickTrackingUrl = r3;
        return this;
    }

    public ActivityContentDetailsPromotedItem setCreativeViewUrl(String r3) {
        this.creativeViewUrl = r3;
        return this;
    }

    public ActivityContentDetailsPromotedItem setCtaType(String r3) {
        this.ctaType = r3;
        return this;
    }

    public ActivityContentDetailsPromotedItem setCustomCtaButtonText(String r3) {
        this.customCtaButtonText = r3;
        return this;
    }

    public ActivityContentDetailsPromotedItem setDescriptionText(String r3) {
        this.descriptionText = r3;
        return this;
    }

    public ActivityContentDetailsPromotedItem setDestinationUrl(String r3) {
        this.destinationUrl = r3;
        return this;
    }

    public ActivityContentDetailsPromotedItem setForecastingUrl(List<String> r3) {
        this.forecastingUrl = r3;
        return this;
    }

    public ActivityContentDetailsPromotedItem setImpressionUrl(List<String> r3) {
        this.impressionUrl = r3;
        return this;
    }

    public ActivityContentDetailsPromotedItem setVideoId(String r3) {
        this.videoId = r3;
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
    public ActivityContentDetailsPromotedItem set(String r3, Object r4) {
        return (ActivityContentDetailsPromotedItem) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public ActivityContentDetailsPromotedItem clone() {
        return (ActivityContentDetailsPromotedItem) super.clone();
    }
}
