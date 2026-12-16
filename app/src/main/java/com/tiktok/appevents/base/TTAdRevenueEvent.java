package com.tiktok.appevents.base;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TTAdRevenueEvent extends TTBaseEvent {
    public TTAdRevenueEvent(String r3, JSONObject r4, String r5) {
        super(r3, r4, r5);
    }

    public static TTBaseEvent.Builder newBuilder(JSONObject r3) {
        TTBaseEvent.Builder r4 = new TTBaseEvent.Builder(EventName.IMPRESSION_LEVEL_AD_REVENUE.toString());
        r4.addProperty("ad_revenue", r3);
        return r4;
    }

    public static TTBaseEvent.Builder newBuilder(JSONObject r3, String r4) {
        TTBaseEvent.Builder r5 = new TTBaseEvent.Builder(EventName.IMPRESSION_LEVEL_AD_REVENUE.toString(), r4);
        r5.addProperty("ad_revenue", r3);
        return r5;
    }
}
