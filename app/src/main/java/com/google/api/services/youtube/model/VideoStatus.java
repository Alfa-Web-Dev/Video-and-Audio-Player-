package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class VideoStatus extends GenericJson {

    @Key
    private Boolean embeddable;

    @Key
    private String failureReason;

    @Key
    private String license;

    @Key
    private String privacyStatus;

    @Key
    private Boolean publicStatsViewable;

    @Key
    private DateTime publishAt;

    @Key
    private String rejectionReason;

    @Key
    private String uploadStatus;

    public VideoStatus() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public Boolean getEmbeddable() {
        return this.embeddable;
    }

    public String getFailureReason() {
        return this.failureReason;
    }

    public String getLicense() {
        return this.license;
    }

    public String getPrivacyStatus() {
        return this.privacyStatus;
    }

    public Boolean getPublicStatsViewable() {
        return this.publicStatsViewable;
    }

    public DateTime getPublishAt() {
        return this.publishAt;
    }

    public String getRejectionReason() {
        return this.rejectionReason;
    }

    public String getUploadStatus() {
        return this.uploadStatus;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public VideoStatus setEmbeddable(Boolean r3) {
        this.embeddable = r3;
        return this;
    }

    public VideoStatus setFailureReason(String r3) {
        this.failureReason = r3;
        return this;
    }

    public VideoStatus setLicense(String r3) {
        this.license = r3;
        return this;
    }

    public VideoStatus setPrivacyStatus(String r3) {
        this.privacyStatus = r3;
        return this;
    }

    public VideoStatus setPublicStatsViewable(Boolean r3) {
        this.publicStatsViewable = r3;
        return this;
    }

    public VideoStatus setPublishAt(DateTime r3) {
        this.publishAt = r3;
        return this;
    }

    public VideoStatus setRejectionReason(String r3) {
        this.rejectionReason = r3;
        return this;
    }

    public VideoStatus setUploadStatus(String r3) {
        this.uploadStatus = r3;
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
    public VideoStatus set(String r3, Object r4) {
        return (VideoStatus) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public VideoStatus clone() {
        return (VideoStatus) super.clone();
    }
}
