package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class PlaylistItemContentDetails extends GenericJson {

    @Key
    private String endAt;

    @Key
    private String note;

    @Key
    private String startAt;

    @Key
    private String videoId;

    @Key
    private DateTime videoPublishedAt;

    public PlaylistItemContentDetails() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getEndAt() {
        return this.endAt;
    }

    public String getNote() {
        return this.note;
    }

    public String getStartAt() {
        return this.startAt;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public DateTime getVideoPublishedAt() {
        return this.videoPublishedAt;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public PlaylistItemContentDetails setEndAt(String r3) {
        this.endAt = r3;
        return this;
    }

    public PlaylistItemContentDetails setNote(String r3) {
        this.note = r3;
        return this;
    }

    public PlaylistItemContentDetails setStartAt(String r3) {
        this.startAt = r3;
        return this;
    }

    public PlaylistItemContentDetails setVideoId(String r3) {
        this.videoId = r3;
        return this;
    }

    public PlaylistItemContentDetails setVideoPublishedAt(DateTime r3) {
        this.videoPublishedAt = r3;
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
    public PlaylistItemContentDetails set(String r3, Object r4) {
        return (PlaylistItemContentDetails) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public PlaylistItemContentDetails clone() {
        return (PlaylistItemContentDetails) super.clone();
    }
}
