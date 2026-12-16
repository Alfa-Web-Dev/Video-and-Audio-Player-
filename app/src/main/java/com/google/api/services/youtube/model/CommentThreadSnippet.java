package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class CommentThreadSnippet extends GenericJson {

    @Key
    private Boolean canReply;

    @Key
    private String channelId;

    @Key
    private Boolean isPublic;

    @Key
    private Comment topLevelComment;

    @Key
    private Long totalReplyCount;

    @Key
    private String videoId;

    public CommentThreadSnippet() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public Boolean getCanReply() {
        return this.canReply;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public Boolean getIsPublic() {
        return this.isPublic;
    }

    public Comment getTopLevelComment() {
        return this.topLevelComment;
    }

    public Long getTotalReplyCount() {
        return this.totalReplyCount;
    }

    public String getVideoId() {
        return this.videoId;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public CommentThreadSnippet setCanReply(Boolean r3) {
        this.canReply = r3;
        return this;
    }

    public CommentThreadSnippet setChannelId(String r3) {
        this.channelId = r3;
        return this;
    }

    public CommentThreadSnippet setIsPublic(Boolean r3) {
        this.isPublic = r3;
        return this;
    }

    public CommentThreadSnippet setTopLevelComment(Comment r3) {
        this.topLevelComment = r3;
        return this;
    }

    public CommentThreadSnippet setTotalReplyCount(Long r3) {
        this.totalReplyCount = r3;
        return this;
    }

    public CommentThreadSnippet setVideoId(String r3) {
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
    public CommentThreadSnippet set(String r3, Object r4) {
        return (CommentThreadSnippet) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public CommentThreadSnippet clone() {
        return (CommentThreadSnippet) super.clone();
    }
}
