package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonString;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class VideoFileDetailsVideoStream extends GenericJson {

    @Key
    private Double aspectRatio;

    @JsonString
    @Key
    private BigInteger bitrateBps;

    @Key
    private String codec;

    @Key
    private Double frameRateFps;

    @Key
    private Long heightPixels;

    @Key
    private String rotation;

    @Key
    private String vendor;

    @Key
    private Long widthPixels;

    public VideoFileDetailsVideoStream() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public Double getAspectRatio() {
        return this.aspectRatio;
    }

    public BigInteger getBitrateBps() {
        return this.bitrateBps;
    }

    public String getCodec() {
        return this.codec;
    }

    public Double getFrameRateFps() {
        return this.frameRateFps;
    }

    public Long getHeightPixels() {
        return this.heightPixels;
    }

    public String getRotation() {
        return this.rotation;
    }

    public String getVendor() {
        return this.vendor;
    }

    public Long getWidthPixels() {
        return this.widthPixels;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public VideoFileDetailsVideoStream setAspectRatio(Double r3) {
        this.aspectRatio = r3;
        return this;
    }

    public VideoFileDetailsVideoStream setBitrateBps(BigInteger r3) {
        this.bitrateBps = r3;
        return this;
    }

    public VideoFileDetailsVideoStream setCodec(String r3) {
        this.codec = r3;
        return this;
    }

    public VideoFileDetailsVideoStream setFrameRateFps(Double r3) {
        this.frameRateFps = r3;
        return this;
    }

    public VideoFileDetailsVideoStream setHeightPixels(Long r3) {
        this.heightPixels = r3;
        return this;
    }

    public VideoFileDetailsVideoStream setRotation(String r3) {
        this.rotation = r3;
        return this;
    }

    public VideoFileDetailsVideoStream setVendor(String r3) {
        this.vendor = r3;
        return this;
    }

    public VideoFileDetailsVideoStream setWidthPixels(Long r3) {
        this.widthPixels = r3;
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
    public VideoFileDetailsVideoStream set(String r3, Object r4) {
        return (VideoFileDetailsVideoStream) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public VideoFileDetailsVideoStream clone() {
        return (VideoFileDetailsVideoStream) super.clone();
    }
}
