package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class VideoProcessingDetails extends GenericJson {

    @Key
    private String editorSuggestionsAvailability;

    @Key
    private String fileDetailsAvailability;

    @Key
    private String processingFailureReason;

    @Key
    private String processingIssuesAvailability;

    @Key
    private VideoProcessingDetailsProcessingProgress processingProgress;

    @Key
    private String processingStatus;

    @Key
    private String tagSuggestionsAvailability;

    @Key
    private String thumbnailsAvailability;

    public VideoProcessingDetails() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getEditorSuggestionsAvailability() {
        return this.editorSuggestionsAvailability;
    }

    public String getFileDetailsAvailability() {
        return this.fileDetailsAvailability;
    }

    public String getProcessingFailureReason() {
        return this.processingFailureReason;
    }

    public String getProcessingIssuesAvailability() {
        return this.processingIssuesAvailability;
    }

    public VideoProcessingDetailsProcessingProgress getProcessingProgress() {
        return this.processingProgress;
    }

    public String getProcessingStatus() {
        return this.processingStatus;
    }

    public String getTagSuggestionsAvailability() {
        return this.tagSuggestionsAvailability;
    }

    public String getThumbnailsAvailability() {
        return this.thumbnailsAvailability;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public VideoProcessingDetails setEditorSuggestionsAvailability(String r3) {
        this.editorSuggestionsAvailability = r3;
        return this;
    }

    public VideoProcessingDetails setFileDetailsAvailability(String r3) {
        this.fileDetailsAvailability = r3;
        return this;
    }

    public VideoProcessingDetails setProcessingFailureReason(String r3) {
        this.processingFailureReason = r3;
        return this;
    }

    public VideoProcessingDetails setProcessingIssuesAvailability(String r3) {
        this.processingIssuesAvailability = r3;
        return this;
    }

    public VideoProcessingDetails setProcessingProgress(VideoProcessingDetailsProcessingProgress r3) {
        this.processingProgress = r3;
        return this;
    }

    public VideoProcessingDetails setProcessingStatus(String r3) {
        this.processingStatus = r3;
        return this;
    }

    public VideoProcessingDetails setTagSuggestionsAvailability(String r3) {
        this.tagSuggestionsAvailability = r3;
        return this;
    }

    public VideoProcessingDetails setThumbnailsAvailability(String r3) {
        this.thumbnailsAvailability = r3;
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
    public VideoProcessingDetails set(String r3, Object r4) {
        return (VideoProcessingDetails) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public VideoProcessingDetails clone() {
        return (VideoProcessingDetails) super.clone();
    }
}
