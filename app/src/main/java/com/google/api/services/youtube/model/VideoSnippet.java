package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class VideoSnippet extends GenericJson {

    @Key
    private String categoryId;

    @Key
    private String channelId;

    @Key
    private String channelTitle;

    @Key
    private String defaultAudioLanguage;

    @Key
    private String defaultLanguage;

    @Key
    private String description;

    @Key
    private String liveBroadcastContent;

    @Key
    private VideoLocalization localized;

    @Key
    private DateTime publishedAt;

    @Key
    private List<String> tags;

    @Key
    private ThumbnailDetails thumbnails;

    @Key
    private String title;

    public VideoSnippet() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getCategoryId() {
        return this.categoryId;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getChannelTitle() {
        return this.channelTitle;
    }

    public String getDefaultAudioLanguage() {
        return this.defaultAudioLanguage;
    }

    public String getDefaultLanguage() {
        return this.defaultLanguage;
    }

    public String getDescription() {
        return this.description;
    }

    public String getLiveBroadcastContent() {
        return this.liveBroadcastContent;
    }

    public VideoLocalization getLocalized() {
        return this.localized;
    }

    public DateTime getPublishedAt() {
        return this.publishedAt;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public ThumbnailDetails getThumbnails() {
        return this.thumbnails;
    }

    public String getTitle() {
        return this.title;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public VideoSnippet setCategoryId(String r3) {
        this.categoryId = r3;
        return this;
    }

    public VideoSnippet setChannelId(String r3) {
        this.channelId = r3;
        return this;
    }

    public VideoSnippet setChannelTitle(String r3) {
        this.channelTitle = r3;
        return this;
    }

    public VideoSnippet setDefaultAudioLanguage(String r3) {
        this.defaultAudioLanguage = r3;
        return this;
    }

    public VideoSnippet setDefaultLanguage(String r3) {
        this.defaultLanguage = r3;
        return this;
    }

    public VideoSnippet setDescription(String r3) {
        this.description = r3;
        return this;
    }

    public VideoSnippet setLiveBroadcastContent(String r3) {
        this.liveBroadcastContent = r3;
        return this;
    }

    public VideoSnippet setLocalized(VideoLocalization r3) {
        this.localized = r3;
        return this;
    }

    public VideoSnippet setPublishedAt(DateTime r3) {
        this.publishedAt = r3;
        return this;
    }

    public VideoSnippet setTags(List<String> r3) {
        this.tags = r3;
        return this;
    }

    public VideoSnippet setThumbnails(ThumbnailDetails r3) {
        this.thumbnails = r3;
        return this;
    }

    public VideoSnippet setTitle(String r3) {
        this.title = r3;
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
    public VideoSnippet set(String r3, Object r4) {
        return (VideoSnippet) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public VideoSnippet clone() {
        return (VideoSnippet) super.clone();
    }
}
