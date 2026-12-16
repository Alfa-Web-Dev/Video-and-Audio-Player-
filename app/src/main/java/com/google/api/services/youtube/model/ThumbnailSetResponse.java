package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ThumbnailSetResponse extends GenericJson {

    @Key
    private String etag;

    @Key
    private String eventId;

    @Key
    private List<ThumbnailDetails> items;

    @Key
    private String kind;

    @Key
    private String visitorId;

    static {
        Data.i(ThumbnailDetails.class);
    }

    public ThumbnailSetResponse() {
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

    public List<ThumbnailDetails> getItems() {
        return this.items;
    }

    public String getKind() {
        return this.kind;
    }

    public String getVisitorId() {
        return this.visitorId;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public ThumbnailSetResponse setEtag(String r3) {
        this.etag = r3;
        return this;
    }

    public ThumbnailSetResponse setEventId(String r3) {
        this.eventId = r3;
        return this;
    }

    public ThumbnailSetResponse setItems(List<ThumbnailDetails> r3) {
        this.items = r3;
        return this;
    }

    public ThumbnailSetResponse setKind(String r3) {
        this.kind = r3;
        return this;
    }

    public ThumbnailSetResponse setVisitorId(String r3) {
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
    public ThumbnailSetResponse set(String r3, Object r4) {
        return (ThumbnailSetResponse) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public ThumbnailSetResponse clone() {
        return (ThumbnailSetResponse) super.clone();
    }
}
