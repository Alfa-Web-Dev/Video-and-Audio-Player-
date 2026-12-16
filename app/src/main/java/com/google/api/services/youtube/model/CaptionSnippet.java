package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class CaptionSnippet extends GenericJson {

    @Key
    private String audioTrackType;

    @Key
    private String failureReason;

    @Key
    private Boolean isAutoSynced;

    @Key
    private Boolean isCC;

    @Key
    private Boolean isDraft;

    @Key
    private Boolean isEasyReader;

    @Key
    private Boolean isLarge;

    @Key
    private String language;

    @Key
    private DateTime lastUpdated;

    @Key
    private String name;

    @Key
    private String status;

    @Key
    private String trackKind;

    @Key
    private String videoId;

    public CaptionSnippet() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getAudioTrackType() {
        return this.audioTrackType;
    }

    public String getFailureReason() {
        return this.failureReason;
    }

    public Boolean getIsAutoSynced() {
        return this.isAutoSynced;
    }

    public Boolean getIsCC() {
        return this.isCC;
    }

    public Boolean getIsDraft() {
        return this.isDraft;
    }

    public Boolean getIsEasyReader() {
        return this.isEasyReader;
    }

    public Boolean getIsLarge() {
        return this.isLarge;
    }

    public String getLanguage() {
        return this.language;
    }

    public DateTime getLastUpdated() {
        return this.lastUpdated;
    }

    public String getName() {
        return this.name;
    }

    public String getStatus() {
        return this.status;
    }

    public String getTrackKind() {
        return this.trackKind;
    }

    public String getVideoId() {
        return this.videoId;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public CaptionSnippet setAudioTrackType(String r3) {
        this.audioTrackType = r3;
        return this;
    }

    public CaptionSnippet setFailureReason(String r3) {
        this.failureReason = r3;
        return this;
    }

    public CaptionSnippet setIsAutoSynced(Boolean r3) {
        this.isAutoSynced = r3;
        return this;
    }

    public CaptionSnippet setIsCC(Boolean r3) {
        this.isCC = r3;
        return this;
    }

    public CaptionSnippet setIsDraft(Boolean r3) {
        this.isDraft = r3;
        return this;
    }

    public CaptionSnippet setIsEasyReader(Boolean r3) {
        this.isEasyReader = r3;
        return this;
    }

    public CaptionSnippet setIsLarge(Boolean r3) {
        this.isLarge = r3;
        return this;
    }

    public CaptionSnippet setLanguage(String r3) {
        this.language = r3;
        return this;
    }

    public CaptionSnippet setLastUpdated(DateTime r3) {
        this.lastUpdated = r3;
        return this;
    }

    public CaptionSnippet setName(String r3) {
        this.name = r3;
        return this;
    }

    public CaptionSnippet setStatus(String r3) {
        this.status = r3;
        return this;
    }

    public CaptionSnippet setTrackKind(String r3) {
        this.trackKind = r3;
        return this;
    }

    public CaptionSnippet setVideoId(String r3) {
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
    public CaptionSnippet set(String r3, Object r4) {
        return (CaptionSnippet) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public CaptionSnippet clone() {
        return (CaptionSnippet) super.clone();
    }
}
