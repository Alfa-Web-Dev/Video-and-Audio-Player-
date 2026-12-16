package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class InvideoPromotion extends GenericJson {

    @Key
    private InvideoTiming defaultTiming;

    @Key
    private List<PromotedItem> items;

    @Key
    private InvideoPosition position;

    @Key
    private Boolean useSmartTiming;

    public InvideoPromotion() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public InvideoTiming getDefaultTiming() {
        return this.defaultTiming;
    }

    public List<PromotedItem> getItems() {
        return this.items;
    }

    public InvideoPosition getPosition() {
        return this.position;
    }

    public Boolean getUseSmartTiming() {
        return this.useSmartTiming;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public InvideoPromotion setDefaultTiming(InvideoTiming r3) {
        this.defaultTiming = r3;
        return this;
    }

    public InvideoPromotion setItems(List<PromotedItem> r3) {
        this.items = r3;
        return this;
    }

    public InvideoPromotion setPosition(InvideoPosition r3) {
        this.position = r3;
        return this;
    }

    public InvideoPromotion setUseSmartTiming(Boolean r3) {
        this.useSmartTiming = r3;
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
    public InvideoPromotion set(String r3, Object r4) {
        return (InvideoPromotion) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public InvideoPromotion clone() {
        return (InvideoPromotion) super.clone();
    }
}
