package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class PromotedItemId extends GenericJson {

    @Key
    private String recentlyUploadedBy;

    @Key
    private String type;

    @Key
    private String videoId;

    @Key
    private String websiteUrl;

    public PromotedItemId() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getRecentlyUploadedBy() {
        return this.recentlyUploadedBy;
    }

    public String getType() {
        return this.type;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public String getWebsiteUrl() {
        return this.websiteUrl;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public PromotedItemId setRecentlyUploadedBy(String r3) {
        this.recentlyUploadedBy = r3;
        return this;
    }

    public PromotedItemId setType(String r3) {
        this.type = r3;
        return this;
    }

    public PromotedItemId setVideoId(String r3) {
        this.videoId = r3;
        return this;
    }

    public PromotedItemId setWebsiteUrl(String r3) {
        this.websiteUrl = r3;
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
    public PromotedItemId set(String r3, Object r4) {
        return (PromotedItemId) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public PromotedItemId clone() {
        return (PromotedItemId) super.clone();
    }
}
