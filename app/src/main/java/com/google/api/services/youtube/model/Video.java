package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class Video extends GenericJson {

    @Key
    private VideoAgeGating ageGating;

    @Key
    private VideoContentDetails contentDetails;

    @Key
    private String etag;

    @Key
    private VideoFileDetails fileDetails;

    @Key
    private String id;

    @Key
    private String kind;

    @Key
    private VideoLiveStreamingDetails liveStreamingDetails;

    @Key
    private Map<String, VideoLocalization> localizations;

    @Key
    private VideoMonetizationDetails monetizationDetails;

    @Key
    private VideoPlayer player;

    @Key
    private VideoProcessingDetails processingDetails;

    @Key
    private VideoProjectDetails projectDetails;

    @Key
    private VideoRecordingDetails recordingDetails;

    @Key
    private VideoSnippet snippet;

    @Key
    private VideoStatistics statistics;

    @Key
    private VideoStatus status;

    @Key
    private VideoSuggestions suggestions;

    @Key
    private VideoTopicDetails topicDetails;

    public Video() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public VideoAgeGating getAgeGating() {
        return this.ageGating;
    }

    public VideoContentDetails getContentDetails() {
        return this.contentDetails;
    }

    public String getEtag() {
        return this.etag;
    }

    public VideoFileDetails getFileDetails() {
        return this.fileDetails;
    }

    public String getId() {
        return this.id;
    }

    public String getKind() {
        return this.kind;
    }

    public VideoLiveStreamingDetails getLiveStreamingDetails() {
        return this.liveStreamingDetails;
    }

    public Map<String, VideoLocalization> getLocalizations() {
        return this.localizations;
    }

    public VideoMonetizationDetails getMonetizationDetails() {
        return this.monetizationDetails;
    }

    public VideoPlayer getPlayer() {
        return this.player;
    }

    public VideoProcessingDetails getProcessingDetails() {
        return this.processingDetails;
    }

    public VideoProjectDetails getProjectDetails() {
        return this.projectDetails;
    }

    public VideoRecordingDetails getRecordingDetails() {
        return this.recordingDetails;
    }

    public VideoSnippet getSnippet() {
        return this.snippet;
    }

    public VideoStatistics getStatistics() {
        return this.statistics;
    }

    public VideoStatus getStatus() {
        return this.status;
    }

    public VideoSuggestions getSuggestions() {
        return this.suggestions;
    }

    public VideoTopicDetails getTopicDetails() {
        return this.topicDetails;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public Video setAgeGating(VideoAgeGating r3) {
        this.ageGating = r3;
        return this;
    }

    public Video setContentDetails(VideoContentDetails r3) {
        this.contentDetails = r3;
        return this;
    }

    public Video setEtag(String r3) {
        this.etag = r3;
        return this;
    }

    public Video setFileDetails(VideoFileDetails r3) {
        this.fileDetails = r3;
        return this;
    }

    public Video setId(String r3) {
        this.id = r3;
        return this;
    }

    public Video setKind(String r3) {
        this.kind = r3;
        return this;
    }

    public Video setLiveStreamingDetails(VideoLiveStreamingDetails r3) {
        this.liveStreamingDetails = r3;
        return this;
    }

    public Video setLocalizations(Map<String, VideoLocalization> r3) {
        this.localizations = r3;
        return this;
    }

    public Video setMonetizationDetails(VideoMonetizationDetails r3) {
        this.monetizationDetails = r3;
        return this;
    }

    public Video setPlayer(VideoPlayer r3) {
        this.player = r3;
        return this;
    }

    public Video setProcessingDetails(VideoProcessingDetails r3) {
        this.processingDetails = r3;
        return this;
    }

    public Video setProjectDetails(VideoProjectDetails r3) {
        this.projectDetails = r3;
        return this;
    }

    public Video setRecordingDetails(VideoRecordingDetails r3) {
        this.recordingDetails = r3;
        return this;
    }

    public Video setSnippet(VideoSnippet r3) {
        this.snippet = r3;
        return this;
    }

    public Video setStatistics(VideoStatistics r3) {
        this.statistics = r3;
        return this;
    }

    public Video setStatus(VideoStatus r3) {
        this.status = r3;
        return this;
    }

    public Video setSuggestions(VideoSuggestions r3) {
        this.suggestions = r3;
        return this;
    }

    public Video setTopicDetails(VideoTopicDetails r3) {
        this.topicDetails = r3;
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
    public Video set(String r3, Object r4) {
        return (Video) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public Video clone() {
        return (Video) super.clone();
    }
}
