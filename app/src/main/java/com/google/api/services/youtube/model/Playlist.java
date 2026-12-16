package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class Playlist extends GenericJson {

    @Key
    private PlaylistContentDetails contentDetails;

    @Key
    private String etag;

    @Key
    private String id;

    @Key
    private String kind;

    @Key
    private Map<String, PlaylistLocalization> localizations;

    @Key
    private PlaylistPlayer player;

    @Key
    private PlaylistSnippet snippet;

    @Key
    private PlaylistStatus status;

    public Playlist() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public PlaylistContentDetails getContentDetails() {
        return this.contentDetails;
    }

    public String getEtag() {
        return this.etag;
    }

    public String getId() {
        return this.id;
    }

    public String getKind() {
        return this.kind;
    }

    public Map<String, PlaylistLocalization> getLocalizations() {
        return this.localizations;
    }

    public PlaylistPlayer getPlayer() {
        return this.player;
    }

    public PlaylistSnippet getSnippet() {
        return this.snippet;
    }

    public PlaylistStatus getStatus() {
        return this.status;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public Playlist setContentDetails(PlaylistContentDetails r3) {
        this.contentDetails = r3;
        return this;
    }

    public Playlist setEtag(String r3) {
        this.etag = r3;
        return this;
    }

    public Playlist setId(String r3) {
        this.id = r3;
        return this;
    }

    public Playlist setKind(String r3) {
        this.kind = r3;
        return this;
    }

    public Playlist setLocalizations(Map<String, PlaylistLocalization> r3) {
        this.localizations = r3;
        return this;
    }

    public Playlist setPlayer(PlaylistPlayer r3) {
        this.player = r3;
        return this;
    }

    public Playlist setSnippet(PlaylistSnippet r3) {
        this.snippet = r3;
        return this;
    }

    public Playlist setStatus(PlaylistStatus r3) {
        this.status = r3;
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
    public Playlist set(String r3, Object r4) {
        return (Playlist) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public Playlist clone() {
        return (Playlist) super.clone();
    }
}
