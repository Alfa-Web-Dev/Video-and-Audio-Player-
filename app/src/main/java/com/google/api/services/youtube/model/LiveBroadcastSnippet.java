package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class LiveBroadcastSnippet extends GenericJson {

    @Key
    private DateTime actualEndTime;

    @Key
    private DateTime actualStartTime;

    @Key
    private String channelId;

    @Key
    private String description;

    @Key
    private Boolean isDefaultBroadcast;

    @Key
    private String liveChatId;

    @Key
    private DateTime publishedAt;

    @Key
    private DateTime scheduledEndTime;

    @Key
    private DateTime scheduledStartTime;

    @Key
    private ThumbnailDetails thumbnails;

    @Key
    private String title;

    public LiveBroadcastSnippet() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public DateTime getActualEndTime() {
        return this.actualEndTime;
    }

    public DateTime getActualStartTime() {
        return this.actualStartTime;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getDescription() {
        return this.description;
    }

    public Boolean getIsDefaultBroadcast() {
        return this.isDefaultBroadcast;
    }

    public String getLiveChatId() {
        return this.liveChatId;
    }

    public DateTime getPublishedAt() {
        return this.publishedAt;
    }

    public DateTime getScheduledEndTime() {
        return this.scheduledEndTime;
    }

    public DateTime getScheduledStartTime() {
        return this.scheduledStartTime;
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

    public LiveBroadcastSnippet setActualEndTime(DateTime r3) {
        this.actualEndTime = r3;
        return this;
    }

    public LiveBroadcastSnippet setActualStartTime(DateTime r3) {
        this.actualStartTime = r3;
        return this;
    }

    public LiveBroadcastSnippet setChannelId(String r3) {
        this.channelId = r3;
        return this;
    }

    public LiveBroadcastSnippet setDescription(String r3) {
        this.description = r3;
        return this;
    }

    public LiveBroadcastSnippet setIsDefaultBroadcast(Boolean r3) {
        this.isDefaultBroadcast = r3;
        return this;
    }

    public LiveBroadcastSnippet setLiveChatId(String r3) {
        this.liveChatId = r3;
        return this;
    }

    public LiveBroadcastSnippet setPublishedAt(DateTime r3) {
        this.publishedAt = r3;
        return this;
    }

    public LiveBroadcastSnippet setScheduledEndTime(DateTime r3) {
        this.scheduledEndTime = r3;
        return this;
    }

    public LiveBroadcastSnippet setScheduledStartTime(DateTime r3) {
        this.scheduledStartTime = r3;
        return this;
    }

    public LiveBroadcastSnippet setThumbnails(ThumbnailDetails r3) {
        this.thumbnails = r3;
        return this;
    }

    public LiveBroadcastSnippet setTitle(String r3) {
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
    public LiveBroadcastSnippet set(String r3, Object r4) {
        return (LiveBroadcastSnippet) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public LiveBroadcastSnippet clone() {
        return (LiveBroadcastSnippet) super.clone();
    }
}
