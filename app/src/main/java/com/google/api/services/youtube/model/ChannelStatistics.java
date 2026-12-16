package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonString;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class ChannelStatistics extends GenericJson {

    @JsonString
    @Key
    private BigInteger commentCount;

    @Key
    private Boolean hiddenSubscriberCount;

    @JsonString
    @Key
    private BigInteger subscriberCount;

    @JsonString
    @Key
    private BigInteger videoCount;

    @JsonString
    @Key
    private BigInteger viewCount;

    public ChannelStatistics() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public BigInteger getCommentCount() {
        return this.commentCount;
    }

    public Boolean getHiddenSubscriberCount() {
        return this.hiddenSubscriberCount;
    }

    public BigInteger getSubscriberCount() {
        return this.subscriberCount;
    }

    public BigInteger getVideoCount() {
        return this.videoCount;
    }

    public BigInteger getViewCount() {
        return this.viewCount;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public ChannelStatistics setCommentCount(BigInteger r3) {
        this.commentCount = r3;
        return this;
    }

    public ChannelStatistics setHiddenSubscriberCount(Boolean r3) {
        this.hiddenSubscriberCount = r3;
        return this;
    }

    public ChannelStatistics setSubscriberCount(BigInteger r3) {
        this.subscriberCount = r3;
        return this;
    }

    public ChannelStatistics setVideoCount(BigInteger r3) {
        this.videoCount = r3;
        return this;
    }

    public ChannelStatistics setViewCount(BigInteger r3) {
        this.viewCount = r3;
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
    public ChannelStatistics set(String r3, Object r4) {
        return (ChannelStatistics) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public ChannelStatistics clone() {
        return (ChannelStatistics) super.clone();
    }
}
