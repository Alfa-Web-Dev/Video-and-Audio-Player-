package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class GuideCategoryListResponse extends GenericJson {

    @Key
    private String etag;

    @Key
    private String eventId;

    @Key
    private List<GuideCategory> items;

    @Key
    private String kind;

    @Key
    private String nextPageToken;

    @Key
    private PageInfo pageInfo;

    @Key
    private String prevPageToken;

    @Key
    private TokenPagination tokenPagination;

    @Key
    private String visitorId;

    static {
        Data.i(GuideCategory.class);
    }

    public GuideCategoryListResponse() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getEtag() {
        return this.etag;
    }

    public String getEventId() {
        return this.eventId;
    }

    public List<GuideCategory> getItems() {
        return this.items;
    }

    public String getKind() {
        return this.kind;
    }

    public String getNextPageToken() {
        return this.nextPageToken;
    }

    public PageInfo getPageInfo() {
        return this.pageInfo;
    }

    public String getPrevPageToken() {
        return this.prevPageToken;
    }

    public TokenPagination getTokenPagination() {
        return this.tokenPagination;
    }

    public String getVisitorId() {
        return this.visitorId;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public GuideCategoryListResponse setEtag(String r3) {
        this.etag = r3;
        return this;
    }

    public GuideCategoryListResponse setEventId(String r3) {
        this.eventId = r3;
        return this;
    }

    public GuideCategoryListResponse setItems(List<GuideCategory> r3) {
        this.items = r3;
        return this;
    }

    public GuideCategoryListResponse setKind(String r3) {
        this.kind = r3;
        return this;
    }

    public GuideCategoryListResponse setNextPageToken(String r3) {
        this.nextPageToken = r3;
        return this;
    }

    public GuideCategoryListResponse setPageInfo(PageInfo r3) {
        this.pageInfo = r3;
        return this;
    }

    public GuideCategoryListResponse setPrevPageToken(String r3) {
        this.prevPageToken = r3;
        return this;
    }

    public GuideCategoryListResponse setTokenPagination(TokenPagination r3) {
        this.tokenPagination = r3;
        return this;
    }

    public GuideCategoryListResponse setVisitorId(String r3) {
        this.visitorId = r3;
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
    public GuideCategoryListResponse set(String r3, Object r4) {
        return (GuideCategoryListResponse) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public GuideCategoryListResponse clone() {
        return (GuideCategoryListResponse) super.clone();
    }
}
