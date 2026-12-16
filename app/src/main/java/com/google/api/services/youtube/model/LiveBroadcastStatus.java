package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class LiveBroadcastStatus extends GenericJson {

    @Key
    private String lifeCycleStatus;

    @Key
    private String liveBroadcastPriority;

    @Key
    private String privacyStatus;

    @Key
    private String recordingStatus;

    public LiveBroadcastStatus() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getLifeCycleStatus() {
        return this.lifeCycleStatus;
    }

    public String getLiveBroadcastPriority() {
        return this.liveBroadcastPriority;
    }

    public String getPrivacyStatus() {
        return this.privacyStatus;
    }

    public String getRecordingStatus() {
        return this.recordingStatus;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public LiveBroadcastStatus setLifeCycleStatus(String r3) {
        this.lifeCycleStatus = r3;
        return this;
    }

    public LiveBroadcastStatus setLiveBroadcastPriority(String r3) {
        this.liveBroadcastPriority = r3;
        return this;
    }

    public LiveBroadcastStatus setPrivacyStatus(String r3) {
        this.privacyStatus = r3;
        return this;
    }

    public LiveBroadcastStatus setRecordingStatus(String r3) {
        this.recordingStatus = r3;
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
    public LiveBroadcastStatus set(String r3, Object r4) {
        return (LiveBroadcastStatus) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public LiveBroadcastStatus clone() {
        return (LiveBroadcastStatus) super.clone();
    }
}
