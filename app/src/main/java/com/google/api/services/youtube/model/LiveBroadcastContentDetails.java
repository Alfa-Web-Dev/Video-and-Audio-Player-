package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Base64;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class LiveBroadcastContentDetails extends GenericJson {

    @Key
    private String boundStreamId;

    @Key
    private DateTime boundStreamLastUpdateTimeMs;

    @Key
    private String closedCaptionsType;

    @Key
    private Boolean enableAutoStart;

    @Key
    private Boolean enableClosedCaptions;

    @Key
    private Boolean enableContentEncryption;

    @Key
    private Boolean enableDvr;

    @Key
    private Boolean enableEmbed;

    @Key
    private Boolean enableLowLatency;

    @Key
    private String latencyPreference;

    @Key
    private String mesh;

    @Key
    private MonitorStreamInfo monitorStream;

    @Key
    private String projection;

    @Key
    private Boolean recordFromStart;

    @Key
    private Boolean startWithSlate;

    @Key
    private String stereoLayout;

    public LiveBroadcastContentDetails() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public byte[] decodeMesh() {
        return Base64.a(this.mesh);
    }

    public LiveBroadcastContentDetails encodeMesh(byte[] r3) {
        this.mesh = Base64.c(r3);
        return this;
    }

    public String getBoundStreamId() {
        return this.boundStreamId;
    }

    public DateTime getBoundStreamLastUpdateTimeMs() {
        return this.boundStreamLastUpdateTimeMs;
    }

    public String getClosedCaptionsType() {
        return this.closedCaptionsType;
    }

    public Boolean getEnableAutoStart() {
        return this.enableAutoStart;
    }

    public Boolean getEnableClosedCaptions() {
        return this.enableClosedCaptions;
    }

    public Boolean getEnableContentEncryption() {
        return this.enableContentEncryption;
    }

    public Boolean getEnableDvr() {
        return this.enableDvr;
    }

    public Boolean getEnableEmbed() {
        return this.enableEmbed;
    }

    public Boolean getEnableLowLatency() {
        return this.enableLowLatency;
    }

    public String getLatencyPreference() {
        return this.latencyPreference;
    }

    public String getMesh() {
        return this.mesh;
    }

    public MonitorStreamInfo getMonitorStream() {
        return this.monitorStream;
    }

    public String getProjection() {
        return this.projection;
    }

    public Boolean getRecordFromStart() {
        return this.recordFromStart;
    }

    public Boolean getStartWithSlate() {
        return this.startWithSlate;
    }

    public String getStereoLayout() {
        return this.stereoLayout;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public LiveBroadcastContentDetails setBoundStreamId(String r3) {
        this.boundStreamId = r3;
        return this;
    }

    public LiveBroadcastContentDetails setBoundStreamLastUpdateTimeMs(DateTime r3) {
        this.boundStreamLastUpdateTimeMs = r3;
        return this;
    }

    public LiveBroadcastContentDetails setClosedCaptionsType(String r3) {
        this.closedCaptionsType = r3;
        return this;
    }

    public LiveBroadcastContentDetails setEnableAutoStart(Boolean r3) {
        this.enableAutoStart = r3;
        return this;
    }

    public LiveBroadcastContentDetails setEnableClosedCaptions(Boolean r3) {
        this.enableClosedCaptions = r3;
        return this;
    }

    public LiveBroadcastContentDetails setEnableContentEncryption(Boolean r3) {
        this.enableContentEncryption = r3;
        return this;
    }

    public LiveBroadcastContentDetails setEnableDvr(Boolean r3) {
        this.enableDvr = r3;
        return this;
    }

    public LiveBroadcastContentDetails setEnableEmbed(Boolean r3) {
        this.enableEmbed = r3;
        return this;
    }

    public LiveBroadcastContentDetails setEnableLowLatency(Boolean r3) {
        this.enableLowLatency = r3;
        return this;
    }

    public LiveBroadcastContentDetails setLatencyPreference(String r3) {
        this.latencyPreference = r3;
        return this;
    }

    public LiveBroadcastContentDetails setMesh(String r3) {
        this.mesh = r3;
        return this;
    }

    public LiveBroadcastContentDetails setMonitorStream(MonitorStreamInfo r3) {
        this.monitorStream = r3;
        return this;
    }

    public LiveBroadcastContentDetails setProjection(String r3) {
        this.projection = r3;
        return this;
    }

    public LiveBroadcastContentDetails setRecordFromStart(Boolean r3) {
        this.recordFromStart = r3;
        return this;
    }

    public LiveBroadcastContentDetails setStartWithSlate(Boolean r3) {
        this.startWithSlate = r3;
        return this;
    }

    public LiveBroadcastContentDetails setStereoLayout(String r3) {
        this.stereoLayout = r3;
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
    public LiveBroadcastContentDetails set(String r3, Object r4) {
        return (LiveBroadcastContentDetails) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public LiveBroadcastContentDetails clone() {
        return (LiveBroadcastContentDetails) super.clone();
    }
}
