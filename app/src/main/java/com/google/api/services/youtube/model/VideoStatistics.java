package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonString;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class VideoStatistics extends GenericJson {

    @JsonString
    @Key
    private BigInteger commentCount;

    @JsonString
    @Key
    private BigInteger dislikeCount;

    @JsonString
    @Key
    private BigInteger favoriteCount;

    @JsonString
    @Key
    private BigInteger likeCount;

    @JsonString
    @Key
    private BigInteger viewCount;

    public VideoStatistics() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public BigInteger getCommentCount() {
        return this.commentCount;
    }

    public BigInteger getDislikeCount() {
        return this.dislikeCount;
    }

    public BigInteger getFavoriteCount() {
        return this.favoriteCount;
    }

    public BigInteger getLikeCount() {
        return this.likeCount;
    }

    public BigInteger getViewCount() {
        return this.viewCount;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public VideoStatistics setCommentCount(BigInteger r3) {
        this.commentCount = r3;
        return this;
    }

    public VideoStatistics setDislikeCount(BigInteger r3) {
        this.dislikeCount = r3;
        return this;
    }

    public VideoStatistics setFavoriteCount(BigInteger r3) {
        this.favoriteCount = r3;
        return this;
    }

    public VideoStatistics setLikeCount(BigInteger r3) {
        this.likeCount = r3;
        return this;
    }

    public VideoStatistics setViewCount(BigInteger r3) {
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
    public VideoStatistics set(String r3, Object r4) {
        return (VideoStatistics) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public VideoStatistics clone() {
        return (VideoStatistics) super.clone();
    }
}
