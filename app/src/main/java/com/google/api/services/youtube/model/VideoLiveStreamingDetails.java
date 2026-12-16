package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonString;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class VideoLiveStreamingDetails extends GenericJson {

    @Key
    private String activeLiveChatId;

    @Key
    private DateTime actualEndTime;

    @Key
    private DateTime actualStartTime;

    @JsonString
    @Key
    private BigInteger concurrentViewers;

    @Key
    private DateTime scheduledEndTime;

    @Key
    private DateTime scheduledStartTime;

    public VideoLiveStreamingDetails() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getActiveLiveChatId() {
        return this.activeLiveChatId;
    }

    public DateTime getActualEndTime() {
        return this.actualEndTime;
    }

    public DateTime getActualStartTime() {
        return this.actualStartTime;
    }

    public BigInteger getConcurrentViewers() {
        return this.concurrentViewers;
    }

    public DateTime getScheduledEndTime() {
        return this.scheduledEndTime;
    }

    public DateTime getScheduledStartTime() {
        return this.scheduledStartTime;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public VideoLiveStreamingDetails setActiveLiveChatId(String r3) {
        this.activeLiveChatId = r3;
        return this;
    }

    public VideoLiveStreamingDetails setActualEndTime(DateTime r3) {
        this.actualEndTime = r3;
        return this;
    }

    public VideoLiveStreamingDetails setActualStartTime(DateTime r3) {
        this.actualStartTime = r3;
        return this;
    }

    public VideoLiveStreamingDetails setConcurrentViewers(BigInteger r3) {
        this.concurrentViewers = r3;
        return this;
    }

    public VideoLiveStreamingDetails setScheduledEndTime(DateTime r3) {
        this.scheduledEndTime = r3;
        return this;
    }

    public VideoLiveStreamingDetails setScheduledStartTime(DateTime r3) {
        this.scheduledStartTime = r3;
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
    public VideoLiveStreamingDetails set(String r3, Object r4) {
        return (VideoLiveStreamingDetails) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public VideoLiveStreamingDetails clone() {
        return (VideoLiveStreamingDetails) super.clone();
    }
}
