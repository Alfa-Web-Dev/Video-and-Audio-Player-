package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class LiveChatMessageAuthorDetails extends GenericJson {

    @Key
    private String channelId;

    @Key
    private String channelUrl;

    @Key
    private String displayName;

    @Key
    private Boolean isChatModerator;

    @Key
    private Boolean isChatOwner;

    @Key
    private Boolean isChatSponsor;

    @Key
    private Boolean isVerified;

    @Key
    private String profileImageUrl;

    public LiveChatMessageAuthorDetails() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getChannelUrl() {
        return this.channelUrl;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public Boolean getIsChatModerator() {
        return this.isChatModerator;
    }

    public Boolean getIsChatOwner() {
        return this.isChatOwner;
    }

    public Boolean getIsChatSponsor() {
        return this.isChatSponsor;
    }

    public Boolean getIsVerified() {
        return this.isVerified;
    }

    public String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public LiveChatMessageAuthorDetails setChannelId(String r3) {
        this.channelId = r3;
        return this;
    }

    public LiveChatMessageAuthorDetails setChannelUrl(String r3) {
        this.channelUrl = r3;
        return this;
    }

    public LiveChatMessageAuthorDetails setDisplayName(String r3) {
        this.displayName = r3;
        return this;
    }

    public LiveChatMessageAuthorDetails setIsChatModerator(Boolean r3) {
        this.isChatModerator = r3;
        return this;
    }

    public LiveChatMessageAuthorDetails setIsChatOwner(Boolean r3) {
        this.isChatOwner = r3;
        return this;
    }

    public LiveChatMessageAuthorDetails setIsChatSponsor(Boolean r3) {
        this.isChatSponsor = r3;
        return this;
    }

    public LiveChatMessageAuthorDetails setIsVerified(Boolean r3) {
        this.isVerified = r3;
        return this;
    }

    public LiveChatMessageAuthorDetails setProfileImageUrl(String r3) {
        this.profileImageUrl = r3;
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
    public LiveChatMessageAuthorDetails set(String r3, Object r4) {
        return (LiveChatMessageAuthorDetails) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public LiveChatMessageAuthorDetails clone() {
        return (LiveChatMessageAuthorDetails) super.clone();
    }
}
