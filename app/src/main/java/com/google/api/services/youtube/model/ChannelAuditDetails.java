package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public final class ChannelAuditDetails extends GenericJson {

    @Key
    private Boolean communityGuidelinesGoodStanding;

    @Key
    private Boolean contentIdClaimsGoodStanding;

    @Key
    private Boolean copyrightStrikesGoodStanding;

    @Key
    private Boolean overallGoodStanding;

    public ChannelAuditDetails() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public Boolean getCommunityGuidelinesGoodStanding() {
        return this.communityGuidelinesGoodStanding;
    }

    public Boolean getContentIdClaimsGoodStanding() {
        return this.contentIdClaimsGoodStanding;
    }

    public Boolean getCopyrightStrikesGoodStanding() {
        return this.copyrightStrikesGoodStanding;
    }

    public Boolean getOverallGoodStanding() {
        return this.overallGoodStanding;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public ChannelAuditDetails setCommunityGuidelinesGoodStanding(Boolean r3) {
        this.communityGuidelinesGoodStanding = r3;
        return this;
    }

    public ChannelAuditDetails setContentIdClaimsGoodStanding(Boolean r3) {
        this.contentIdClaimsGoodStanding = r3;
        return this;
    }

    public ChannelAuditDetails setCopyrightStrikesGoodStanding(Boolean r3) {
        this.copyrightStrikesGoodStanding = r3;
        return this;
    }

    public ChannelAuditDetails setOverallGoodStanding(Boolean r3) {
        this.overallGoodStanding = r3;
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
    public ChannelAuditDetails set(String r3, Object r4) {
        return (ChannelAuditDetails) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public ChannelAuditDetails clone() {
        return (ChannelAuditDetails) super.clone();
    }
}
