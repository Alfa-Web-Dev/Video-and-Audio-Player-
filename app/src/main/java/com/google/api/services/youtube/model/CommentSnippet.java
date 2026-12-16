package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class CommentSnippet extends GenericJson {

    @Key
    private Object authorChannelId;

    @Key
    private String authorChannelUrl;

    @Key
    private String authorDisplayName;

    @Key
    private String authorProfileImageUrl;

    @Key
    private Boolean canRate;

    @Key
    private String channelId;

    @Key
    private Long likeCount;

    @Key
    private String moderationStatus;

    @Key
    private String parentId;

    @Key
    private DateTime publishedAt;

    @Key
    private String textDisplay;

    @Key
    private String textOriginal;

    @Key
    private DateTime updatedAt;

    @Key
    private String videoId;

    @Key
    private String viewerRating;

    public CommentSnippet() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public Object getAuthorChannelId() {
        return this.authorChannelId;
    }

    public String getAuthorChannelUrl() {
        return this.authorChannelUrl;
    }

    public String getAuthorDisplayName() {
        return this.authorDisplayName;
    }

    public String getAuthorProfileImageUrl() {
        return this.authorProfileImageUrl;
    }

    public Boolean getCanRate() {
        return this.canRate;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public Long getLikeCount() {
        return this.likeCount;
    }

    public String getModerationStatus() {
        return this.moderationStatus;
    }

    public String getParentId() {
        return this.parentId;
    }

    public DateTime getPublishedAt() {
        return this.publishedAt;
    }

    public String getTextDisplay() {
        return this.textDisplay;
    }

    public String getTextOriginal() {
        return this.textOriginal;
    }

    public DateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public String getViewerRating() {
        return this.viewerRating;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public CommentSnippet setAuthorChannelId(Object r3) {
        this.authorChannelId = r3;
        return this;
    }

    public CommentSnippet setAuthorChannelUrl(String r3) {
        this.authorChannelUrl = r3;
        return this;
    }

    public CommentSnippet setAuthorDisplayName(String r3) {
        this.authorDisplayName = r3;
        return this;
    }

    public CommentSnippet setAuthorProfileImageUrl(String r3) {
        this.authorProfileImageUrl = r3;
        return this;
    }

    public CommentSnippet setCanRate(Boolean r3) {
        this.canRate = r3;
        return this;
    }

    public CommentSnippet setChannelId(String r3) {
        this.channelId = r3;
        return this;
    }

    public CommentSnippet setLikeCount(Long r3) {
        this.likeCount = r3;
        return this;
    }

    public CommentSnippet setModerationStatus(String r3) {
        this.moderationStatus = r3;
        return this;
    }

    public CommentSnippet setParentId(String r3) {
        this.parentId = r3;
        return this;
    }

    public CommentSnippet setPublishedAt(DateTime r3) {
        this.publishedAt = r3;
        return this;
    }

    public CommentSnippet setTextDisplay(String r3) {
        this.textDisplay = r3;
        return this;
    }

    public CommentSnippet setTextOriginal(String r3) {
        this.textOriginal = r3;
        return this;
    }

    public CommentSnippet setUpdatedAt(DateTime r3) {
        this.updatedAt = r3;
        return this;
    }

    public CommentSnippet setVideoId(String r3) {
        this.videoId = r3;
        return this;
    }

    public CommentSnippet setViewerRating(String r3) {
        this.viewerRating = r3;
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
    public CommentSnippet set(String r3, Object r4) {
        return (CommentSnippet) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public CommentSnippet clone() {
        return (CommentSnippet) super.clone();
    }
}
