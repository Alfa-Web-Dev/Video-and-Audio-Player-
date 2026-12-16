package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityContentDetailsSocial extends GenericJson {

    @Key
    private String author;

    @Key
    private String imageUrl;

    @Key
    private String referenceUrl;

    @Key
    private ResourceId resourceId;

    @Key
    private String type;

    public ActivityContentDetailsSocial() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public String getAuthor() {
        return this.author;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getReferenceUrl() {
        return this.referenceUrl;
    }

    public ResourceId getResourceId() {
        return this.resourceId;
    }

    public String getType() {
        return this.type;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public ActivityContentDetailsSocial setAuthor(String r3) {
        this.author = r3;
        return this;
    }

    public ActivityContentDetailsSocial setImageUrl(String r3) {
        this.imageUrl = r3;
        return this;
    }

    public ActivityContentDetailsSocial setReferenceUrl(String r3) {
        this.referenceUrl = r3;
        return this;
    }

    public ActivityContentDetailsSocial setResourceId(ResourceId r3) {
        this.resourceId = r3;
        return this;
    }

    public ActivityContentDetailsSocial setType(String r3) {
        this.type = r3;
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
    public ActivityContentDetailsSocial set(String r3, Object r4) {
        return (ActivityContentDetailsSocial) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public ActivityContentDetailsSocial clone() {
        return (ActivityContentDetailsSocial) super.clone();
    }
}
