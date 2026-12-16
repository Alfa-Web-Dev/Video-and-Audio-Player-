package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Base64;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class InvideoBranding extends GenericJson {

    @Key
    private String imageBytes;

    @Key
    private String imageUrl;

    @Key
    private InvideoPosition position;

    @Key
    private String targetChannelId;

    @Key
    private InvideoTiming timing;

    public InvideoBranding() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public byte[] decodeImageBytes() {
        return Base64.a(this.imageBytes);
    }

    public InvideoBranding encodeImageBytes(byte[] r3) {
        this.imageBytes = Base64.c(r3);
        return this;
    }

    public String getImageBytes() {
        return this.imageBytes;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public InvideoPosition getPosition() {
        return this.position;
    }

    public String getTargetChannelId() {
        return this.targetChannelId;
    }

    public InvideoTiming getTiming() {
        return this.timing;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public InvideoBranding setImageBytes(String r3) {
        this.imageBytes = r3;
        return this;
    }

    public InvideoBranding setImageUrl(String r3) {
        this.imageUrl = r3;
        return this;
    }

    public InvideoBranding setPosition(InvideoPosition r3) {
        this.position = r3;
        return this;
    }

    public InvideoBranding setTargetChannelId(String r3) {
        this.targetChannelId = r3;
        return this;
    }

    public InvideoBranding setTiming(InvideoTiming r3) {
        this.timing = r3;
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
    public InvideoBranding set(String r3, Object r4) {
        return (InvideoBranding) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public InvideoBranding clone() {
        return (InvideoBranding) super.clone();
    }
}
