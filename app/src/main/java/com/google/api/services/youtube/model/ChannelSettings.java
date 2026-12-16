package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ChannelSettings extends GenericJson {

    @Key
    private String country;

    @Key
    private String defaultLanguage;

    @Key
    private String defaultTab;

    @Key
    private String description;

    @Key
    private String featuredChannelsTitle;

    @Key
    private List<String> featuredChannelsUrls;

    @Key
    private String keywords;

    @Key
    private Boolean moderateComments;

    @Key
    private String profileColor;

    @Key
    private Boolean showBrowseView;

    @Key
    private Boolean showRelatedChannels;

    @Key
    private String title;

    @Key
    private String trackingAnalyticsAccountId;

    @Key
    private String unsubscribedTrailer;

    public ChannelSettings() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getCountry() {
        return this.country;
    }

    public String getDefaultLanguage() {
        return this.defaultLanguage;
    }

    public String getDefaultTab() {
        return this.defaultTab;
    }

    public String getDescription() {
        return this.description;
    }

    public String getFeaturedChannelsTitle() {
        return this.featuredChannelsTitle;
    }

    public List<String> getFeaturedChannelsUrls() {
        return this.featuredChannelsUrls;
    }

    public String getKeywords() {
        return this.keywords;
    }

    public Boolean getModerateComments() {
        return this.moderateComments;
    }

    public String getProfileColor() {
        return this.profileColor;
    }

    public Boolean getShowBrowseView() {
        return this.showBrowseView;
    }

    public Boolean getShowRelatedChannels() {
        return this.showRelatedChannels;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTrackingAnalyticsAccountId() {
        return this.trackingAnalyticsAccountId;
    }

    public String getUnsubscribedTrailer() {
        return this.unsubscribedTrailer;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public ChannelSettings setCountry(String r3) {
        this.country = r3;
        return this;
    }

    public ChannelSettings setDefaultLanguage(String r3) {
        this.defaultLanguage = r3;
        return this;
    }

    public ChannelSettings setDefaultTab(String r3) {
        this.defaultTab = r3;
        return this;
    }

    public ChannelSettings setDescription(String r3) {
        this.description = r3;
        return this;
    }

    public ChannelSettings setFeaturedChannelsTitle(String r3) {
        this.featuredChannelsTitle = r3;
        return this;
    }

    public ChannelSettings setFeaturedChannelsUrls(List<String> r3) {
        this.featuredChannelsUrls = r3;
        return this;
    }

    public ChannelSettings setKeywords(String r3) {
        this.keywords = r3;
        return this;
    }

    public ChannelSettings setModerateComments(Boolean r3) {
        this.moderateComments = r3;
        return this;
    }

    public ChannelSettings setProfileColor(String r3) {
        this.profileColor = r3;
        return this;
    }

    public ChannelSettings setShowBrowseView(Boolean r3) {
        this.showBrowseView = r3;
        return this;
    }

    public ChannelSettings setShowRelatedChannels(Boolean r3) {
        this.showRelatedChannels = r3;
        return this;
    }

    public ChannelSettings setTitle(String r3) {
        this.title = r3;
        return this;
    }

    public ChannelSettings setTrackingAnalyticsAccountId(String r3) {
        this.trackingAnalyticsAccountId = r3;
        return this;
    }

    public ChannelSettings setUnsubscribedTrailer(String r3) {
        this.unsubscribedTrailer = r3;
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
    public ChannelSettings set(String r3, Object r4) {
        return (ChannelSettings) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public ChannelSettings clone() {
        return (ChannelSettings) super.clone();
    }
}
