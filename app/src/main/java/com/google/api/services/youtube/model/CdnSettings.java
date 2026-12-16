package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class CdnSettings extends GenericJson {

    @Key
    private String format;

    @Key
    private String frameRate;

    @Key
    private IngestionInfo ingestionInfo;

    @Key
    private String ingestionType;

    @Key
    private String resolution;

    public CdnSettings() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getFormat() {
        return this.format;
    }

    public String getFrameRate() {
        return this.frameRate;
    }

    public IngestionInfo getIngestionInfo() {
        return this.ingestionInfo;
    }

    public String getIngestionType() {
        return this.ingestionType;
    }

    public String getResolution() {
        return this.resolution;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public CdnSettings setFormat(String r3) {
        this.format = r3;
        return this;
    }

    public CdnSettings setFrameRate(String r3) {
        this.frameRate = r3;
        return this;
    }

    public CdnSettings setIngestionInfo(IngestionInfo r3) {
        this.ingestionInfo = r3;
        return this;
    }

    public CdnSettings setIngestionType(String r3) {
        this.ingestionType = r3;
        return this;
    }

    public CdnSettings setResolution(String r3) {
        this.resolution = r3;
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
    public CdnSettings set(String r3, Object r4) {
        return (CdnSettings) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public CdnSettings clone() {
        return (CdnSettings) super.clone();
    }
}
