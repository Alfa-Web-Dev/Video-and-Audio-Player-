package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class WatchSettings extends GenericJson {

    @Key
    private String backgroundColor;

    @Key
    private String featuredPlaylistId;

    @Key
    private String textColor;

    public WatchSettings() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public String getFeaturedPlaylistId() {
        return this.featuredPlaylistId;
    }

    public String getTextColor() {
        return this.textColor;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public WatchSettings setBackgroundColor(String r3) {
        this.backgroundColor = r3;
        return this;
    }

    public WatchSettings setFeaturedPlaylistId(String r3) {
        this.featuredPlaylistId = r3;
        return this;
    }

    public WatchSettings setTextColor(String r3) {
        this.textColor = r3;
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
    public WatchSettings set(String r3, Object r4) {
        return (WatchSettings) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public WatchSettings clone() {
        return (WatchSettings) super.clone();
    }
}
