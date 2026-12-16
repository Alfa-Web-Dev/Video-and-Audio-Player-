package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class SearchResultSnippet extends GenericJson {

    @Key
    private String channelId;

    @Key
    private String channelTitle;

    @Key
    private String description;

    @Key
    private String liveBroadcastContent;

    @Key
    private DateTime publishedAt;

    @Key
    private ThumbnailDetails thumbnails;

    @Key
    private String title;

    public SearchResultSnippet() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getChannelTitle() {
        return this.channelTitle;
    }

    public String getDescription() {
        return this.description;
    }

    public String getLiveBroadcastContent() {
        return this.liveBroadcastContent;
    }

    public DateTime getPublishedAt() {
        return this.publishedAt;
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

    public SearchResultSnippet setChannelId(String r3) {
        this.channelId = r3;
        return this;
    }

    public SearchResultSnippet setChannelTitle(String r3) {
        this.channelTitle = r3;
        return this;
    }

    public SearchResultSnippet setDescription(String r3) {
        this.description = r3;
        return this;
    }

    public SearchResultSnippet setLiveBroadcastContent(String r3) {
        this.liveBroadcastContent = r3;
        return this;
    }

    public SearchResultSnippet setPublishedAt(DateTime r3) {
        this.publishedAt = r3;
        return this;
    }

    public SearchResultSnippet setThumbnails(ThumbnailDetails r3) {
        this.thumbnails = r3;
        return this;
    }

    public SearchResultSnippet setTitle(String r3) {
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
    public SearchResultSnippet set(String r3, Object r4) {
        return (SearchResultSnippet) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public SearchResultSnippet clone() {
        return (SearchResultSnippet) super.clone();
    }
}
