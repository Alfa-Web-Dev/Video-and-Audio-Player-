package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityContentDetailsPlaylistItem extends GenericJson {

    @Key
    private String playlistId;

    @Key
    private String playlistItemId;

    @Key
    private ResourceId resourceId;

    public ActivityContentDetailsPlaylistItem() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getPlaylistId() {
        return this.playlistId;
    }

    public String getPlaylistItemId() {
        return this.playlistItemId;
    }

    public ResourceId getResourceId() {
        return this.resourceId;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public ActivityContentDetailsPlaylistItem setPlaylistId(String r3) {
        this.playlistId = r3;
        return this;
    }

    public ActivityContentDetailsPlaylistItem setPlaylistItemId(String r3) {
        this.playlistItemId = r3;
        return this;
    }

    public ActivityContentDetailsPlaylistItem setResourceId(ResourceId r3) {
        this.resourceId = r3;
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
    public ActivityContentDetailsPlaylistItem set(String r3, Object r4) {
        return (ActivityContentDetailsPlaylistItem) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public ActivityContentDetailsPlaylistItem clone() {
        return (ActivityContentDetailsPlaylistItem) super.clone();
    }
}
