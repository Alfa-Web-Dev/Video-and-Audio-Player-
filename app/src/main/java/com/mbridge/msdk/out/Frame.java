package com.mbridge.msdk.out;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Frame {
    private List<CampaignEx> campaigns;
    private String parentSessionId;
    private String sessionId;
    private int template;

    public Frame() {
    }

    public List<CampaignEx> getCampaigns() {
        return this.campaigns;
    }

    public String getParentSessionId() {
        return this.parentSessionId;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public int getTemplate() {
        return this.template;
    }

    public void setCampaigns(List<CampaignEx> r3) {
        this.campaigns = r3;
    }

    public void setParentSessionId(String r3) {
        this.parentSessionId = r3;
    }

    public void setSessionId(String r3) {
        this.sessionId = r3;
    }

    public void setTemplate(int r3) {
        this.template = r3;
    }
}
