package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class VideoContentDetails extends GenericJson {

    @Key
    private String caption;

    @Key
    private ContentRating contentRating;

    @Key
    private AccessPolicy countryRestriction;

    @Key
    private String definition;

    @Key
    private String dimension;

    @Key
    private String duration;

    @Key
    private Boolean hasCustomThumbnail;

    @Key
    private Boolean licensedContent;

    @Key
    private String projection;

    @Key
    private VideoContentDetailsRegionRestriction regionRestriction;

    public VideoContentDetails() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getCaption() {
        return this.caption;
    }

    public ContentRating getContentRating() {
        return this.contentRating;
    }

    public AccessPolicy getCountryRestriction() {
        return this.countryRestriction;
    }

    public String getDefinition() {
        return this.definition;
    }

    public String getDimension() {
        return this.dimension;
    }

    public String getDuration() {
        return this.duration;
    }

    public Boolean getHasCustomThumbnail() {
        return this.hasCustomThumbnail;
    }

    public Boolean getLicensedContent() {
        return this.licensedContent;
    }

    public String getProjection() {
        return this.projection;
    }

    public VideoContentDetailsRegionRestriction getRegionRestriction() {
        return this.regionRestriction;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public VideoContentDetails setCaption(String r3) {
        this.caption = r3;
        return this;
    }

    public VideoContentDetails setContentRating(ContentRating r3) {
        this.contentRating = r3;
        return this;
    }

    public VideoContentDetails setCountryRestriction(AccessPolicy r3) {
        this.countryRestriction = r3;
        return this;
    }

    public VideoContentDetails setDefinition(String r3) {
        this.definition = r3;
        return this;
    }

    public VideoContentDetails setDimension(String r3) {
        this.dimension = r3;
        return this;
    }

    public VideoContentDetails setDuration(String r3) {
        this.duration = r3;
        return this;
    }

    public VideoContentDetails setHasCustomThumbnail(Boolean r3) {
        this.hasCustomThumbnail = r3;
        return this;
    }

    public VideoContentDetails setLicensedContent(Boolean r3) {
        this.licensedContent = r3;
        return this;
    }

    public VideoContentDetails setProjection(String r3) {
        this.projection = r3;
        return this;
    }

    public VideoContentDetails setRegionRestriction(VideoContentDetailsRegionRestriction r3) {
        this.regionRestriction = r3;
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
    public VideoContentDetails set(String r3, Object r4) {
        return (VideoContentDetails) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public VideoContentDetails clone() {
        return (VideoContentDetails) super.clone();
    }
}
