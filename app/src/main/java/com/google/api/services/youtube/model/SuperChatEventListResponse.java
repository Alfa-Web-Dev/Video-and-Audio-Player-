package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class SuperChatEventListResponse extends GenericJson {

    @Key
    private String etag;

    @Key
    private String eventId;

    @Key
    private List<SuperChatEvent> items;

    @Key
    private String kind;

    @Key
    private String nextPageToken;

    @Key
    private PageInfo pageInfo;

    @Key
    private TokenPagination tokenPagination;

    @Key
    private String visitorId;

    static {
        Data.i(SuperChatEvent.class);
    }

    public SuperChatEventListResponse() {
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

    public List<SuperChatEvent> getItems() {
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

    public SuperChatEventListResponse setEtag(String r3) {
        this.etag = r3;
        return this;
    }

    public SuperChatEventListResponse setEventId(String r3) {
        this.eventId = r3;
        return this;
    }

    public SuperChatEventListResponse setItems(List<SuperChatEvent> r3) {
        this.items = r3;
        return this;
    }

    public SuperChatEventListResponse setKind(String r3) {
        this.kind = r3;
        return this;
    }

    public SuperChatEventListResponse setNextPageToken(String r3) {
        this.nextPageToken = r3;
        return this;
    }

    public SuperChatEventListResponse setPageInfo(PageInfo r3) {
        this.pageInfo = r3;
        return this;
    }

    public SuperChatEventListResponse setTokenPagination(TokenPagination r3) {
        this.tokenPagination = r3;
        return this;
    }

    public SuperChatEventListResponse setVisitorId(String r3) {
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
    public SuperChatEventListResponse set(String r3, Object r4) {
        return (SuperChatEventListResponse) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public SuperChatEventListResponse clone() {
        return (SuperChatEventListResponse) super.clone();
    }
}
