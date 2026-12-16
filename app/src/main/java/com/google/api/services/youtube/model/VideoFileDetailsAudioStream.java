package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonString;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class VideoFileDetailsAudioStream extends GenericJson {

    @JsonString
    @Key
    private BigInteger bitrateBps;

    @Key
    private Long channelCount;

    @Key
    private String codec;

    @Key
    private String vendor;

    public VideoFileDetailsAudioStream() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public BigInteger getBitrateBps() {
        return this.bitrateBps;
    }

    public Long getChannelCount() {
        return this.channelCount;
    }

    public String getCodec() {
        return this.codec;
    }

    public String getVendor() {
        return this.vendor;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public VideoFileDetailsAudioStream setBitrateBps(BigInteger r3) {
        this.bitrateBps = r3;
        return this;
    }

    public VideoFileDetailsAudioStream setChannelCount(Long r3) {
        this.channelCount = r3;
        return this;
    }

    public VideoFileDetailsAudioStream setCodec(String r3) {
        this.codec = r3;
        return this;
    }

    public VideoFileDetailsAudioStream setVendor(String r3) {
        this.vendor = r3;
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
    public VideoFileDetailsAudioStream set(String r3, Object r4) {
        return (VideoFileDetailsAudioStream) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public VideoFileDetailsAudioStream clone() {
        return (VideoFileDetailsAudioStream) super.clone();
    }
}
