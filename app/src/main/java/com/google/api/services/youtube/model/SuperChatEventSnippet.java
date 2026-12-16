package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonString;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class SuperChatEventSnippet extends GenericJson {

    @JsonString
    @Key
    private BigInteger amountMicros;

    @Key
    private String channelId;

    @Key
    private String commentText;

    @Key
    private DateTime createdAt;

    @Key
    private String currency;

    @Key
    private String displayString;

    @Key
    private Boolean isSuperChatForGood;

    @Key
    private Long messageType;

    @Key
    private Nonprofit nonprofit;

    @Key
    private ChannelProfileDetails supporterDetails;

    public SuperChatEventSnippet() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public BigInteger getAmountMicros() {
        return this.amountMicros;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getCommentText() {
        return this.commentText;
    }

    public DateTime getCreatedAt() {
        return this.createdAt;
    }

    public String getCurrency() {
        return this.currency;
    }

    public String getDisplayString() {
        return this.displayString;
    }

    public Boolean getIsSuperChatForGood() {
        return this.isSuperChatForGood;
    }

    public Long getMessageType() {
        return this.messageType;
    }

    public Nonprofit getNonprofit() {
        return this.nonprofit;
    }

    public ChannelProfileDetails getSupporterDetails() {
        return this.supporterDetails;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public SuperChatEventSnippet setAmountMicros(BigInteger r3) {
        this.amountMicros = r3;
        return this;
    }

    public SuperChatEventSnippet setChannelId(String r3) {
        this.channelId = r3;
        return this;
    }

    public SuperChatEventSnippet setCommentText(String r3) {
        this.commentText = r3;
        return this;
    }

    public SuperChatEventSnippet setCreatedAt(DateTime r3) {
        this.createdAt = r3;
        return this;
    }

    public SuperChatEventSnippet setCurrency(String r3) {
        this.currency = r3;
        return this;
    }

    public SuperChatEventSnippet setDisplayString(String r3) {
        this.displayString = r3;
        return this;
    }

    public SuperChatEventSnippet setIsSuperChatForGood(Boolean r3) {
        this.isSuperChatForGood = r3;
        return this;
    }

    public SuperChatEventSnippet setMessageType(Long r3) {
        this.messageType = r3;
        return this;
    }

    public SuperChatEventSnippet setNonprofit(Nonprofit r3) {
        this.nonprofit = r3;
        return this;
    }

    public SuperChatEventSnippet setSupporterDetails(ChannelProfileDetails r3) {
        this.supporterDetails = r3;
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
    public SuperChatEventSnippet set(String r3, Object r4) {
        return (SuperChatEventSnippet) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public SuperChatEventSnippet clone() {
        return (SuperChatEventSnippet) super.clone();
    }
}
